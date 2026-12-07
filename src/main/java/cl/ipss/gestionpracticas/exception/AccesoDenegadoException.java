package cl.ipss.gestionpracticas.exception;

/**
 * Se lanza cuando un usuario autenticado (ej: estudiante) intenta realizar
 * una operación para la que no tiene permiso (ej: actualizar o eliminar una
 * práctica, acciones reservadas a profesores).
 * El ManejadorGlobalErrores la convierte en una respuesta 403 Forbidden.
 */
public class AccesoDenegadoException extends RuntimeException {

    public AccesoDenegadoException(String mensaje) {
        super(mensaje);
    }
}
