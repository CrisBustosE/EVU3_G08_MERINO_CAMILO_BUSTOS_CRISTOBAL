package cl.ipss.gestionpracticas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * Representa a un estudiante egresado que registra sus prácticas profesionales.
 * Hereda de Persona (rut, nombre, apellido, email) y agrega sus datos académicos.
 */
@Entity
@Table(name = "estudiante")
@PrimaryKeyJoinColumn(name = "id", foreignKey = @ForeignKey(name = "fk_estudiante_persona"))
@Getter
@Setter
public class Estudiante extends Persona {

    // Carrera técnica que cursó el estudiante
    @NotBlank(message = "La carrera es obligatoria")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String carrera;

    // Año en que ingresó al colegio (no puede ser anterior a 2000)
    @NotNull(message = "El año de ingreso es obligatorio")
    @Min(value = 2000, message = "El año de ingreso no es válido")
    @Column(name = "anio_ingreso", nullable = false)
    private Integer anioIngreso;
}
