package cl.ipss.gestionpracticas.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import cl.ipss.gestionpracticas.model.EstadoPractica;
import cl.ipss.gestionpracticas.model.Practica;

/**
 * Respuesta que ve el cliente al consultar una práctica.
 * Es un record (Java 16+): una clase solo para transportar datos, con constructor,
 * accesores (id(), estudiante(), ...), equals, hashCode y toString generados automáticamente.
 * No tiene setters, porque una respuesta no se modifica una vez armada.
 * Muestra nombres en vez de entidades completas para no exponer datos sensibles
 * (RUT, email) ni relaciones LAZY.
 */
public record PracticaResponse(
        Long id,
        String estudiante,
        String profesor,
        String empresa,
        LocalDate fechaInicio,
        LocalDate fechaTermino,
        Integer horas,
        EstadoPractica estado,
        String descripcion,
        String jefeDirectoNombre,
        String jefeDirectoContacto,
        LocalDateTime creadoEn,
        LocalDateTime modificadoEn) {
                
    /**
     * Convierte una Practica (entidad) en su respuesta.
     * Debe llamarse dentro de una transacción del Service, porque lee las
     * relaciones LAZY (estudiante, profesor y empresa).
     */        
    public static PracticaResponse desde(Practica p) {
        // El profesor es opcional: si aún no se asigna, se devuelve null en vez de fallar.
        String profesor = (p.getProfesor() == null)
                ? null
                : p.getProfesor().getNombre() + " " + p.getProfesor().getApellido();
        return new PracticaResponse(p.getId(),
                p.getEstudiante().getNombre() + " " + p.getEstudiante().getApellido(),
                profesor,
                p.getEmpresa().getNombre(),
                p.getFechaInicio(),
                p.getFechaTermino(),
                p.getHoras(),
                p.getEstado(),
                p.getDescripcion(),
                p.getJefeDirectoNombre(),
                p.getJefeDirectoContacto(),
                p.getCreadoEn(),
                p.getModificadoEn());
    }
}
