package cl.ipss.gestionpracticas.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

import cl.ipss.gestionpracticas.dto.PracticaRequest;
import cl.ipss.gestionpracticas.dto.PracticaResponse;
import cl.ipss.gestionpracticas.exception.AccesoDenegadoException;
import cl.ipss.gestionpracticas.exception.ConflictoException;
import cl.ipss.gestionpracticas.exception.DatosInvalidosException;
import cl.ipss.gestionpracticas.exception.RecursoNoEncontradoException;
import cl.ipss.gestionpracticas.model.Empresa;
import cl.ipss.gestionpracticas.model.EstadoPractica;
import cl.ipss.gestionpracticas.model.Estudiante;
import cl.ipss.gestionpracticas.model.Persona;
import cl.ipss.gestionpracticas.model.Practica;
import cl.ipss.gestionpracticas.repository.EmpresaRepository;
import cl.ipss.gestionpracticas.repository.PracticaRepository;
import org.springframework.transaction.annotation.Transactional;


/**
 * Lógica de negocio de las prácticas: registrar (estudiante, o profesor a nombre de un estudiante), listar las propias
 * y consultar una por id. Los permisos se validan con PermisoService y los errores se
 * informan con las excepciones del paquete exception.
 */
@Service
public class PracticaService {

    private final EmpresaRepository empresaRepository;
    private final PermisoService permisoService;
    private final PracticaRepository practicaRepository;
    private static final List<EstadoPractica> ESTADOS_ACTIVOS = List.of(EstadoPractica.PENDIENTE,
            EstadoPractica.EN_CURSO);

    public PracticaService(PracticaRepository practicaRepository, PermisoService permisoService,
            EmpresaRepository empresaRepository) {
        this.practicaRepository = practicaRepository;
        this.permisoService = permisoService;
        this.empresaRepository = empresaRepository;

    }

    /**
     * Registra una práctica en estado PENDIENTE. Valida empresa, fechas y que no se cruce
     * con otra práctica activa del estudiante. Si falla alguna regla no se guarda nada
     * (rollback automático por @Transactional).
     */
    @Transactional
    public PracticaResponse crear(Long personaId, PracticaRequest request) {
        Persona solicitante = permisoService.obtenerPersona(personaId);
        Estudiante estudiante = resolverEstudiante(solicitante, request);

        Empresa empresa = empresaRepository.findById(request.empresaId())
                .orElseThrow(
                        () -> new RecursoNoEncontradoException("No existe una empresa con id: " + request.empresaId()));

        validarFechas(request.fechaInicio(), request.fechaTermino());
        validarSolapamiento(estudiante.getId(), request.fechaInicio(), request.fechaTermino());

        Practica practica = new Practica();
        practica.setEstudiante(estudiante);
        practica.setEmpresa(empresa);
        practica.setFechaInicio(request.fechaInicio());
        practica.setFechaTermino(request.fechaTermino());
        practica.setHoras(request.horas());
        practica.setDescripcion(request.descripcion());
        practica.setJefeDirectoNombre(request.jefeDirectoNombre());
        practica.setJefeDirectoContacto(request.jefeDirectoContacto());

        // El estado queda en PENDIENTE por el valor por defecto de la entidad

        return PracticaResponse.desde(practicaRepository.save(practica));
    }

    /** Define a qué estudiante pertenece la práctica según quién la registra (estudiante o profesor). */
    private Estudiante resolverEstudiante(Persona solicitante, PracticaRequest request) {

        // Si el solicitante es un estudiante la práctica queda a su nombre
        if (solicitante instanceof Estudiante estudiante) {

            if (request.estudianteId() != null &&
                    !Objects.equals(request.estudianteId(), estudiante.getId())) {
                throw new AccesoDenegadoException("Un estudiante solo puede registrar sus propias prácticas.");
            }
            return estudiante;

        }
        // Si el solicitante es un profesor, debe indicar a qué estudiante pertenece la práctica
        if (request.estudianteId() == null) {
            throw new DatosInvalidosException("El id del estudiante es obligatorio.");
        }

        Persona destino = permisoService.obtenerPersona(request.estudianteId());
        if (destino instanceof Estudiante estudiante) {
            return estudiante;
        }
        throw new DatosInvalidosException("La persona con id: " + request.estudianteId() + " no es un estudiante.");
    }

    /** La fecha de término debe ser posterior a la de inicio (misma regla que la actualización del profesor). */
    private void validarFechas(LocalDate inicio, LocalDate termino) {
        if (!termino.isAfter(inicio))
            throw new DatosInvalidosException(
                    "La fecha de término debe ser posterior a la fecha de inicio.");
    }

    /** Rechaza la práctica si sus fechas se cruzan con otra PENDIENTE o EN_CURSO del mismo estudiante. */
    private void validarSolapamiento(Long estudianteId, LocalDate inicioNuevaPractica, LocalDate terminoNuevaPractica) {
        List<Practica> practicas = practicaRepository.findByEstudianteIdAndEstadoIn(estudianteId, ESTADOS_ACTIVOS);

        for (Practica p : practicas) {
            boolean seCruzan = !inicioNuevaPractica.isAfter(p.getFechaTermino())
                    && !terminoNuevaPractica.isBefore(p.getFechaInicio());
            if (seCruzan) {
                throw new ConflictoException("La práctica a ingresar genera tope con una práctica activa.");
            }
        }
    }

    /** Lista solo las prácticas del estudiante que hace la petición. */
    @Transactional(readOnly = true)
    public List<PracticaResponse> listarPorEstudiante(Long personaId) {
        permisoService.exigirEstudiante(personaId);

        return practicaRepository.findByEstudianteId(personaId)
                .stream()
                .map(PracticaResponse::desde)
                .toList();
    }

    /** Devuelve una práctica por id; solo si pertenece al estudiante que la consulta (403 si es de otro). */
    @Transactional(readOnly = true)
    public PracticaResponse obtenerPorIdEstudiante(Long personaId, Long practicaId) {
        permisoService.exigirEstudiante(personaId);

        Practica practica = practicaRepository.findById(practicaId)
                .orElseThrow(()-> new RecursoNoEncontradoException(
                    "No existe una práctica con id: " + practicaId));

        if (!Objects.equals(practica.getEstudiante().getId(), personaId)) {
            throw new AccesoDenegadoException("No puede ver prácticas de otro estudiante.");
        }
        return PracticaResponse.desde(practica);
    }

}
