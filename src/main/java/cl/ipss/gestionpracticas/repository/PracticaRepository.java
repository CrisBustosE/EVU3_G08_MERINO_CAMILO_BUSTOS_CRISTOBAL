package cl.ipss.gestionpracticas.repository;

import cl.ipss.gestionpracticas.model.EstadoPractica;
import cl.ipss.gestionpracticas.model.Practica;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

/**
 * Repositorio de prácticas: acceso a la tabla practica.
 * JpaRepository ya trae findAll, findById, save y deleteById listos, sin escribir SQL.
 * No contiene reglas de negocio (eso va en el Service), solo acceso a datos.
 */
@Repository
public interface PracticaRepository extends JpaRepository<Practica, Long> {

    /* Todas las prácticas con estudiante, profesor y empresa cargados en una sola consulta */
    @Override
    @EntityGraph(attributePaths = {"estudiante", "profesor", "empresa"})
    List<Practica> findAll();

    /** Prácticas de un estudiante (lo que ve el perfil estudiante). */
    @EntityGraph(attributePaths = {"estudiante", "profesor", "empresa"})
    List<Practica> findByEstudianteId(Long estudianteId);

    /** Prácticas filtradas por estado (filtro opcional del perfil profesor). */
    @EntityGraph(attributePaths = {"estudiante", "profesor", "empresa"})
    List<Practica> findByEstado(EstadoPractica estado);

    /** Prácticas de un estudiante en ciertos estados (para validar solapamiento de fechas). */
    List<Practica> findByEstudianteIdAndEstadoIn(Long estudianteId, Collection<EstadoPractica> estados);

}
