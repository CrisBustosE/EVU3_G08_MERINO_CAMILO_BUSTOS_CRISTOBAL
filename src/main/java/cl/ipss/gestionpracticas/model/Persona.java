package cl.ipss.gestionpracticas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * Datos personales comunes de las personas del sistema (estudiantes y profesores).
 * Es abstracta: nunca se guarda una "persona" sola, siempre un Estudiante o un Profesor.
 * Herencia JOINED: la tabla persona guarda lo común y cada hija su tabla con lo propio,
 * unidas por el id.
 */
@Entity
@Table(name = "persona")
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
public abstract class Persona extends Auditable {

    // Identificador único. Lo asigna la base de datos (autoincremental), no el usuario.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Las anotaciones de validación (@NotBlank, @Size, @Email) se revisan al recibir los datos
    // y también antes de guardar. Si no se cumplen, la API responde 400 (datos inválidos).
    // @Column define cómo queda la columna en la base de datos; unique evita duplicados.
    @NotBlank(message = "El RUT es obligatorio")
    @Size(max = 12)
    @Column(nullable = false, unique = true, length = 12)
    private String rut;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 60)
    @Column(nullable = false, length = 60)
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 60)
    @Column(nullable = false, length = 60)
    private String apellido;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no es válido")
    @Size(max = 100)
    @Column(nullable = false, unique = true, length = 100)
    private String email;
}
