package cl.ipss.gestionpracticas.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Datos que envía el cliente para registrar una práctica.
 * Recibe ids (empresaId, estudianteId) en vez de entidades completas.
 * estudianteId solo lo usa el profesor, que registra en nombre de un estudiante.
 * jefeDirectoNombre y jefeDirectoContacto identifican al supervisor dentro de la empresa.
 */
public record PracticaRequest(
    Long estudianteId,
    @NotNull(message = "La empresa es obligatoria.") Long empresaId,
    @NotNull(message = "La fecha de inicio es obligatoria.") LocalDate fechaInicio,
    @NotNull(message = "La fecha de término es obligatoria.") LocalDate fechaTermino,
    @NotNull(message = "Las horas son obligatorias.")
    @Min(value = 1 , message = "Las horas deben ser mayores a 0.") Integer horas,
    @Size(max = 500, message = "La descripción no puede superar 500 caracteres.") String descripcion,
    @Size(max = 100, message = "El nombre del jefe directo no puede superar 100 caracteres.") String jefeDirectoNombre,
    @Size(max = 100, message = "El contacto del jefe directo no puede superar 100 caracteres.") String jefeDirectoContacto
){
    
}
