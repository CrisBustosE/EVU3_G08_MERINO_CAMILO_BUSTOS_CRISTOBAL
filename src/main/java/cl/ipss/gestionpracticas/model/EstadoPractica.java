package cl.ipss.gestionpracticas.model;

/**
 * Estados posibles de una práctica.
 * PENDIENTE: registrada, aún no comienza.
 * EN_CURSO: el estudiante la está realizando.
 * FINALIZADA: terminó correctamente.
 * RECHAZADA: no fue aprobada.
 */
public enum EstadoPractica {
    PENDIENTE,
    EN_CURSO,
    FINALIZADA,
    RECHAZADA
}
