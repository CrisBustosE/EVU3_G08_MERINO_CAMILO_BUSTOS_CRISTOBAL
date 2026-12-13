package cl.ipss.gestionpracticas.config;

import java.time.LocalDate;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import cl.ipss.gestionpracticas.model.Empresa;
import cl.ipss.gestionpracticas.model.EstadoPractica;
import cl.ipss.gestionpracticas.model.Estudiante;
import cl.ipss.gestionpracticas.model.Practica;
import cl.ipss.gestionpracticas.model.Profesor;
import cl.ipss.gestionpracticas.repository.EmpresaRepository;
import cl.ipss.gestionpracticas.repository.PersonaRepository;
import cl.ipss.gestionpracticas.repository.PracticaRepository;

/**
 * Carga datos iniciales de prueba al levantar la aplicación.
 * Solo inserta si las tablas están vacías, así no se duplican datos en cada reinicio.
 * En una base nueva los ids quedan fijos (ver README) y se usan en Postman
 * como valor del header X-Persona-Id.
 */
@Component
public class DataLoader implements CommandLineRunner {

    // Muestra en consola qué datos se cargaron
    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final PersonaRepository personaRepository;
    private final EmpresaRepository empresaRepository;
    private final PracticaRepository practicaRepository;

    public DataLoader(PersonaRepository personaRepository,
                      EmpresaRepository empresaRepository,
                      PracticaRepository practicaRepository) {
        this.personaRepository = personaRepository;
        this.empresaRepository = empresaRepository;
        this.practicaRepository = practicaRepository;
    }

    /**
     * Se ejecuta una vez al iniciar la aplicación.
     * Todo corre en una sola transacción: si falla un insert, no queda nada a medias.
     */
    @Override
    @Transactional
    public void run(String... args) {
        if (personaRepository.count() > 0 || empresaRepository.count() > 0) {
            log.info("DataLoader: la base ya tiene datos, no se cargan datos de prueba.");
            return;
        }

        // El orden de guardado define los ids: 1 y 2 estudiantes, 3 y 4 profesores
        Estudiante ana = estudiante("11111111-1", "Ana", "Rojas", "ana.rojas@colegio.cl",
                "Técnico en Programación", 2022);
        Estudiante benjamin = estudiante("22222222-2", "Benjamín", "Soto", "benjamin.soto@colegio.cl",
                "Técnico en Electricidad", 2022);
        Profesor carla = profesor("12345678-5", "Carla", "Muñoz", "carla.munoz@colegio.cl", "Informática");
        Profesor diego = profesor("9876543-3", "Diego", "Pérez", "diego.perez@colegio.cl", "Electricidad");
        personaRepository.saveAll(List.of(ana, benjamin, carla, diego));

        // Ids 1 y 2
        Empresa tecno = empresa("76123456-0", "Tecno Norte SpA", "Tecnología",
                "Av. del Mar 1250, La Serena", "+56512345678");
        Empresa electro = empresa("77654321-7", "Electro Coquimbo Ltda.", "Electricidad",
                "Calle Aldunate 845, Coquimbo", "+56518765432");
        empresaRepository.saveAll(List.of(tecno, electro));

        // Prácticas de ejemplo para probar los endpoints del profesor (ids 1, 2 y 3)
        practicaRepository.saveAll(List.of(
                practica(ana, tecno, carla, LocalDate.of(2026, 11, 2), LocalDate.of(2027, 1, 29), 360,
                        EstadoPractica.EN_CURSO, "Soporte y desarrollo de aplicaciones internas",
                        "Marcela Díaz", "marcela.diaz@tecnonorte.cl"),
                practica(benjamin, electro, diego, LocalDate.of(2026, 3, 2), LocalDate.of(2026, 6, 26), 360,
                        EstadoPractica.FINALIZADA, "Mantención de tableros eléctricos",
                        "Jorge Vega", "+56987654321"),
                practica(benjamin, tecno, null, LocalDate.of(2027, 1, 4), LocalDate.of(2027, 3, 31), 360,
                        EstadoPractica.PENDIENTE, "Instalación de redes y cableado estructurado",
                        "Marcela Díaz", "marcela.diaz@tecnonorte.cl")));

        log.info("DataLoader: se cargaron 2 estudiantes, 2 profesores, 2 empresas y 3 prácticas de prueba.");
    }

    // ---------- Métodos auxiliares (evitan repetir los setters) ----------

    private Estudiante estudiante(String rut, String nombre, String apellido, String email,
                                  String carrera, int anioIngreso) {
        Estudiante e = new Estudiante();
        e.setRut(rut);
        e.setNombre(nombre);
        e.setApellido(apellido);
        e.setEmail(email);
        e.setCarrera(carrera);
        e.setAnioIngreso(anioIngreso);
        return e;
    }

    private Profesor profesor(String rut, String nombre, String apellido, String email, String departamento) {
        Profesor p = new Profesor();
        p.setRut(rut);
        p.setNombre(nombre);
        p.setApellido(apellido);
        p.setEmail(email);
        p.setDepartamento(departamento);
        return p;
    }

    private Empresa empresa(String rut, String nombre, String rubro, String direccion, String telefono) {
        Empresa e = new Empresa();
        e.setRut(rut);
        e.setNombre(nombre);
        e.setRubro(rubro);
        e.setDireccion(direccion);
        e.setTelefono(telefono);
        return e;
    }

    private Practica practica(Estudiante estudiante, Empresa empresa, Profesor profesor,
                              LocalDate inicio, LocalDate termino, int horas,
                              EstadoPractica estado, String descripcion,
                              String jefeNombre, String jefeContacto) {
        Practica p = new Practica();
        p.setEstudiante(estudiante);
        p.setEmpresa(empresa);
        p.setProfesor(profesor);
        p.setFechaInicio(inicio);
        p.setFechaTermino(termino);
        p.setHoras(horas);
        p.setEstado(estado);
        p.setDescripcion(descripcion);
        p.setJefeDirectoNombre(jefeNombre);
        p.setJefeDirectoContacto(jefeContacto);
        return p;
    }
}
