package cl.ipss.gestionpracticas.dto;

import java.time.LocalDate;

import cl.ipss.gestionpracticas.model.EstadoPractica;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Datos que envía el profesor para actualizar una práctica (PUT /api/practicas/{id}).
 * No incluye estudiante ni empresa: esos datos no se cambian al actualizar.
 * El profesor supervisor no se envía: se asigna el profesor del header X-Persona-Id.
 */
public record PracticaActualizarRequest(

        @NotNull(message = "La fecha de inicio es obligatoria")
        LocalDate fechaInicio,

        @NotNull(message = "La fecha de término es obligatoria")
        LocalDate fechaTermino,

        @NotNull(message = "Las horas son obligatorias")
        @Min(value = 1, message = "Las horas deben ser mayores a 0")
        Integer horas,

        // Si llega un valor que no existe en EstadoPractica, la API responde 400
        @NotNull(message = "El estado es obligatorio")
        EstadoPractica estado,

        @Size(max = 500, message = "La descripción no puede superar los 500 caracteres")
        String descripcion) {
}
