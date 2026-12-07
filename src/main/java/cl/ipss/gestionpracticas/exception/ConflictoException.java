package cl.ipss.gestionpracticas.exception;

/**
 * Se lanza cuando la operación choca con el estado actual de los datos
 * (ej: eliminar un estudiante que tiene prácticas registradas,
 * empresa ya registrada con el mismo nombre).
 * El ManejadorGlobalErrores la convierte en una respuesta 409 Conflict.
 */
public class ConflictoException extends RuntimeException {

    public ConflictoException(String mensaje) {
        super(mensaje);
    }
}