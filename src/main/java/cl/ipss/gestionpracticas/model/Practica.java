package cl.ipss.gestionpracticas.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * Representa una práctica profesional: une a un estudiante, una empresa y
 * (opcionalmente) un profesor supervisor, con sus fechas y horas.
 * Es la tabla principal del sistema (relaciones muchos-a-uno).
 */
@Entity
@Table(name = "practica")
@Getter
@Setter
public class Practica extends Auditable {

    // Identificador único. Lo asigna la base de datos (autoincremental), no el usuario.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Estudiante que realiza la práctica. LAZY: se carga de la base solo cuando se usa.
    @NotNull(message = "El estudiante es obligatorio")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "estudiante_id", nullable = false, foreignKey = @ForeignKey(name = "fk_practica_estudiante"))
    private Estudiante estudiante;

    // Profesor supervisor. Opcional: el estudiante registra la práctica y el profesor se asigna después.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profesor_id", foreignKey = @ForeignKey(name = "fk_practica_profesor"))
    private Profesor profesor;

    // Empresa donde se realiza la práctica
    @NotNull(message = "La empresa es obligatoria")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "empresa_id", nullable = false, foreignKey = @ForeignKey(name = "fk_practica_empresa"))
    private Empresa empresa;

    // Fechas de inicio y término (formato AAAA-MM-DD)
    @NotNull(message = "La fecha de inicio es obligatoria")
    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @NotNull(message = "La fecha de término es obligatoria")
    @Column(name = "fecha_termino", nullable = false)
    private LocalDate fechaTermino;

    // Total de horas de la práctica
    @NotNull(message = "Las horas son obligatorias")
    @Min(value = 1, message = "Las horas deben ser mayores a 0")
    @Column(nullable = false)
    private Integer horas;

    // Se guarda como texto (ej: EN_CURSO). Toda práctica nueva parte PENDIENTE.
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoPractica estado = EstadoPractica.PENDIENTE;

    // Descripción de las actividades a realizar. Es opcional.
    @Size(max = 500)
    @Column(length = 500)
    private String descripcion;

    // Jefe directo: supervisor del estudiante dentro de la empresa. Se guarda en la práctica
    // porque cambia según la práctica y no es un usuario del sistema.
    @Size(max = 100)
    @Column(name = "jefe_directo_nombre", length = 100)
    private String jefeDirectoNombre;

    // Contacto del jefe directo (email o teléfono)
    @Size(max = 100)
    @Column(name = "jefe_directo_contacto", length = 100)
    private String jefeDirectoContacto;
}
