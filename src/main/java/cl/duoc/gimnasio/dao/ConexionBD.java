package cl.duoc.gimnasio.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase dedicada a la conexión: TODOS los parámetros están solo aquí.
 *
 * El usuario "gimnasio_app" lo crea el script sql/gimnasio_db.sql.
 * Es un usuario local de prueba: solo entra desde este computador (localhost)
 * y solo tiene permisos sobre gimnasio_db. No es la clave de root.
 */
public final class ConexionBD {

    private static final String URL = "jdbc:mariadb://localhost:3306/gimnasio_db";
    private static final String USUARIO = "gimnasio_app";
    private static final String CLAVE = "Gimnasio2026";

    private ConexionBD() {
        // No se crean objetos de esta clase: solo se usan sus métodos estáticos.
    }

    /** Abre una conexión nueva. Quien la pide debe cerrarla (try-with-resources). */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    /** Cierra la conexión sin lanzar error si ya estaba cerrada o es null. */
    public static void cerrar(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException e) {
                System.err.println("No se pudo cerrar la conexión: " + e.getMessage());
            }
        }
    }

    /** Se usa al iniciar la app: devuelve false si MariaDB no responde. */
    public static boolean probarConexion() {
        Connection conexion = null;
        try {
            conexion = obtenerConexion();
            return conexion.isValid(2);
        } catch (SQLException e) {
            System.err.println("Conexión fallida: " + e.getMessage());
            return false;
        } finally {
            cerrar(conexion);   // finally: se ejecuta SIEMPRE, haya error o no
        }
    }
}
