package cl.ipss.gestionpracticas.exception;

/**
 * Se lanza cuando los datos recibidos no cumplen una regla de negocio
 * (ej: fecha de término de práctica anterior a la de inicio).
 * El ManejadorGlobalErrores la convierte en una respuesta 400 Bad Request.
 */
public class DatosInvalidosException extends RuntimeException {

    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }
}