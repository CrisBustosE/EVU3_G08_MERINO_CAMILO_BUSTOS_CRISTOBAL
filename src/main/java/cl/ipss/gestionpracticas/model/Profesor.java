package cl.ipss.gestionpracticas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * Representa a un profesor que supervisa prácticas.
 * Hereda de Persona (rut, nombre, apellido, email) y agrega su departamento.
 */
@Entity
@Table(name = "profesor")
@PrimaryKeyJoinColumn(name = "id", foreignKey = @ForeignKey(name = "fk_profesor_persona"))
@Getter
@Setter
public class Profesor extends Persona {

    // Departamento o especialidad al que pertenece el profesor
    @NotBlank(message = "El departamento es obligatorio")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String departamento;
}
