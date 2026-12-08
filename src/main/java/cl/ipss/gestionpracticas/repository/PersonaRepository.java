package cl.ipss.gestionpracticas.repository;

import cl.ipss.gestionpracticas.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio de personas (estudiantes y profesores): acceso a la tabla persona.
 * JpaRepository ya trae findAll, findById, save y deleteById listos, sin escribir SQL.
 * No contiene reglas de negocio (eso va en el Service), solo acceso a datos.
 */
@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {

    /** Busca una persona por RUT. Devuelve Optional vacío si no existe. */
    Optional<Persona> findByRut(String rut);

    /** Indica si ya existe una persona con ese RUT (para evitar duplicados). */
    boolean existsByRut(String rut);

    /** Indica si ya existe una persona con ese email (para evitar duplicados). */
    boolean existsByEmail(String email);
}
