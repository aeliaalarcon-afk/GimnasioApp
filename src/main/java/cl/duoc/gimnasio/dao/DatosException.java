package cl.duoc.gimnasio.dao;

/**
 * Excepción propia de la capa de datos.
 * El DAO captura la SQLException (específica de JDBC) y la "traduce" a esta,
 * así el controlador no necesita saber que por debajo hay una base de datos.
 */
public class DatosException extends Exception {

    public DatosException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

    public DatosException(String mensaje) {
        super(mensaje);
    }
}
