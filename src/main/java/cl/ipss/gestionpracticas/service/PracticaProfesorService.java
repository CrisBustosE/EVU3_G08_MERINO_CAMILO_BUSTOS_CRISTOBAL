package cl.ipss.gestionpracticas.service;

import java.time.LocalDate;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.ipss.gestionpracticas.dto.PracticaActualizarRequest;
import cl.ipss.gestionpracticas.dto.PracticaResponse;
import cl.ipss.gestionpracticas.exception.ConflictoException;
import cl.ipss.gestionpracticas.exception.DatosInvalidosException;
import cl.ipss.gestionpracticas.exception.RecursoNoEncontradoException;
import cl.ipss.gestionpracticas.model.EstadoPractica;
import cl.ipss.gestionpracticas.model.Practica;
import cl.ipss.gestionpracticas.model.Profesor;
import cl.ipss.gestionpracticas.repository.PracticaRepository;

/**
 * Lógica de negocio de las prácticas para el perfil profesor:
 * listar todas, actualizar y eliminar.
 * Todos los métodos validan primero el perfil (403 si no es profesor).
 */
@Service
public class PracticaProfesorService {

    // Una práctica en estos estados ya está cerrada y no se puede modificar
    private static final Set<EstadoPractica> ESTADOS_CERRADOS =
            EnumSet.of(EstadoPractica.FINALIZADA, EstadoPractica.RECHAZADA);

    // Estados que ocupan fechas del estudiante (se usan para revisar solapamiento)
    private static final List<EstadoPractica> ESTADOS_ACTIVOS =
            List.of(EstadoPractica.PENDIENTE, EstadoPractica.EN_CURSO);

    private final PracticaRepository practicaRepository;
    private final PermisoService permisoService;

    public PracticaProfesorService(PracticaRepository practicaRepository, PermisoService permisoService) {
        this.practicaRepository = practicaRepository;
        this.permisoService = permisoService;
    }

    /**
     * Lista todas las prácticas, o solo las de un estado si se indica.
     * readOnly: la transacción solo lee, así Hibernate no revisa cambios para guardar.
     */
    @Transactional(readOnly = true)
    public List<PracticaResponse> listar(Long personaId, EstadoPractica estado) {
        permisoService.exigirProfesor(personaId);

        List<Practica> practicas = (estado == null)
                ? practicaRepository.findAll()
                : practicaRepository.findByEstado(estado);

        return practicas.stream().map(PracticaResponse::desde).toList();
    }

    /**
     * Actualiza fechas, horas, descripción y estado de una práctica,
     * y asigna como supervisor al profesor que hace la petición.
     * Si cualquier validación falla, se lanza una excepción y la transacción
     * hace rollback: no queda ningún cambio guardado a medias.
     */
    @Transactional
    public PracticaResponse actualizar(Long personaId, Long practicaId, PracticaActualizarRequest datos) {
        Profesor profesor = permisoService.exigirProfesor(personaId);
        Practica practica = buscarPractica(practicaId);

        if (ESTADOS_CERRADOS.contains(practica.getEstado())) {
            throw new ConflictoException("No se puede modificar una práctica en estado " + practica.getEstado());
        }
        validarFechas(datos.fechaInicio(), datos.fechaTermino());
        if (ESTADOS_ACTIVOS.contains(datos.estado())) {
            validarSolapamiento(practica, datos.fechaInicio(), datos.fechaTermino());
        }

        practica.setFechaInicio(datos.fechaInicio());
        practica.setFechaTermino(datos.fechaTermino());
        practica.setHoras(datos.horas());
        practica.setDescripcion(datos.descripcion());
        practica.setEstado(datos.estado());
        practica.setProfesor(profesor);

        // saveAndFlush ejecuta el UPDATE en este momento, así la auditoría actualiza
        // modificadoEn antes de armar la respuesta (creadoEn no cambia)
        return PracticaResponse.desde(practicaRepository.saveAndFlush(practica));
    }

    /**
     * Elimina una práctica. No se permite si está EN_CURSO:
     * primero hay que dejarla FINALIZADA (o RECHAZADA) con un PUT.
     */
    @Transactional
    public void eliminar(Long personaId, Long practicaId) {
        permisoService.exigirProfesor(personaId);
        Practica practica = buscarPractica(practicaId);

        if (practica.getEstado() == EstadoPractica.EN_CURSO) {
            throw new ConflictoException("Debe finalizar la práctica antes de eliminarla");
        }
        practicaRepository.delete(practica);
    }

    // ---------- Métodos auxiliares ----------

    /** Busca la práctica por id o lanza 404. */
    private Practica buscarPractica(Long practicaId) {
        return practicaRepository.findById(practicaId)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe una práctica con id " + practicaId));
    }

    /** La fecha de término debe ser posterior a la de inicio (400). */
    private void validarFechas(LocalDate inicio, LocalDate termino) {
        if (!termino.isAfter(inicio)) {
            throw new DatosInvalidosException("La fecha de término debe ser posterior a la fecha de inicio");
        }
    }

    /**
     * El estudiante no puede tener otra práctica activa con fechas que se crucen (409).
     * Se excluye la misma práctica que se está editando.
     */
    private void validarSolapamiento(Practica practica, LocalDate inicio, LocalDate termino) {
        boolean seSolapa = practicaRepository
                .findByEstudianteIdAndEstadoIn(practica.getEstudiante().getId(), ESTADOS_ACTIVOS)
                .stream()
                .filter(otra -> !otra.getId().equals(practica.getId()))
                // Dos rangos se cruzan si cada uno empieza antes de que termine el otro
                .anyMatch(otra -> !inicio.isAfter(otra.getFechaTermino())
                        && !otra.getFechaInicio().isAfter(termino));

        if (seSolapa) {
            throw new ConflictoException("El estudiante ya tiene otra práctica activa en esas fechas");
        }
    }
}
