package cl.ipss.gestionpracticas.exception;


/**
 * Se lanza cuando se busca un registro que no existe (ej: estudiante,
 * práctica, empresa o profesor con id inexistente).
 * El ManejadorGlobalErrores la convierte en una respuesta 404 Not Found.
 */
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}