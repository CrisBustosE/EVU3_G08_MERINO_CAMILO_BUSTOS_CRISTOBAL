package cl.ipss.gestionpracticas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * Representa a la empresa donde el estudiante realiza su práctica.
 * Una empresa puede recibir muchas prácticas.
 */
@Entity
@Table(name = "empresa")
@Getter
@Setter
public class Empresa extends Auditable {

    // Identificador único. Lo asigna la base de datos (autoincremental), no el usuario.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // El RUT es único: no se pueden registrar dos empresas con el mismo RUT.
    @NotBlank(message = "El RUT de la empresa es obligatorio")
    @Size(max = 12)
    @Column(nullable = false, unique = true, length = 12)
    private String rut;

    @NotBlank(message = "El nombre de la empresa es obligatorio")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String nombre;

    // Giro o área de la empresa (ej: tecnología, construcción). Es opcional.
    @Size(max = 100)
    @Column(length = 100)
    private String rubro;

    // Dirección de la empresa (calle, número y comuna)
    @NotBlank(message = "La dirección de la empresa es obligatoria")
    @Size(max = 150)
    @Column(nullable = false, length = 150)
    private String direccion;

    // Teléfono de contacto de la empresa
    @NotBlank(message = "El teléfono de la empresa es obligatorio")
    @Size(max = 20)
    @Column(nullable = false, length = 20)
    private String telefono;
}
