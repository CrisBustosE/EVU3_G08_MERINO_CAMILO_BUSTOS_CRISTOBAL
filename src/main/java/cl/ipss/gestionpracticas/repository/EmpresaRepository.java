package cl.ipss.gestionpracticas.repository;

import cl.ipss.gestionpracticas.model.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio de empresas: acceso a la tabla empresa.
 * JpaRepository ya trae findAll, findById, save y deleteById listos, sin escribir SQL.
 * No contiene reglas de negocio (eso va en el Service), solo acceso a datos.
 */
@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Long> {

    /** Indica si ya existe una empresa con ese RUT (para evitar duplicados). */
    boolean existsByRut(String rut);
}
