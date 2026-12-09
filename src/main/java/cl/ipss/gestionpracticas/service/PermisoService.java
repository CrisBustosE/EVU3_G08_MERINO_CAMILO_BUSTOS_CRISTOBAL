package cl.ipss.gestionpracticas.service;

import org.springframework.stereotype.Service;

import cl.ipss.gestionpracticas.exception.AccesoDenegadoException;
import cl.ipss.gestionpracticas.exception.DatosInvalidosException;
import cl.ipss.gestionpracticas.exception.RecursoNoEncontradoException;
import cl.ipss.gestionpracticas.model.Estudiante;
import cl.ipss.gestionpracticas.model.Persona;
import cl.ipss.gestionpracticas.model.Profesor;
import cl.ipss.gestionpracticas.repository.PersonaRepository;

@Service
public class PermisoService {
    private final PersonaRepository personaRepository;

    public PermisoService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    /* Busca a la persona indicada en el header X-Persona-Id. */
    public Persona obtenerPersona(Long personaId) {

        if (personaId == null) {
            throw new DatosInvalidosException("Debe indicar el header X-Persona-Id");
        }
        return personaRepository.findById(personaId)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe una persona con Id: " + personaId));
    }

    /* Exige que la persona sea estudiante, sino lanza un 403. */
    public Estudiante exigirEstudiante(Long personaId) {
        // Gracias a JOINED (@PrimaryKeyJoinColumn) podemos hacer uso de instanceof ya que Hibernate une las tablas y devuelve el objeto de la subclase real. 
        if (obtenerPersona(personaId) instanceof Estudiante estudiante) {
            return estudiante;
        }
        throw new AccesoDenegadoException("Esta acción es exclusiva del perfil estudiante.");
    }

    /* Exige que la persona sea un profesor, sino lanza un 403. */
    public Profesor exigirProfesor(Long personaId) {
        if (obtenerPersona(personaId) instanceof Profesor profesor) {
            return profesor;
        }
        throw new AccesoDenegadoException("Esta acción es exclusiva del perfil profesor.");
    }

}
