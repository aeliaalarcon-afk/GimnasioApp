package cl.duoc.gimnasio.dao;

import cl.duoc.gimnasio.model.Plan;
import cl.duoc.gimnasio.model.Socio;
import cl.duoc.gimnasio.model.SocioEstudiante;
import cl.duoc.gimnasio.model.SocioRegular;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación concreta de SocioDAO usando MariaDB.
 * Aquí (y solo aquí) está el SQL de los socios.
 * Todas las sentencias usan PreparedStatement con "?" (nada de concatenar valores).
 */
public class SocioDAOMariaDB implements SocioDAO {

    private static final String SQL_LISTAR =
            "SELECT s.id_socio, s.nombre, s.edad, s.tipo, "
            + "p.id_plan, p.nombre AS nombre_plan, p.precio_mensual "
            + "FROM socio s JOIN plan p ON s.id_plan = p.id_plan "
            + "ORDER BY s.id_socio";

    private static final String SQL_INSERTAR =
            "INSERT INTO socio (nombre, edad, tipo, id_plan) VALUES (?, ?, ?, ?)";

    private static final String SQL_ACTUALIZAR =
            "UPDATE socio SET nombre = ?, edad = ?, tipo = ?, id_plan = ? WHERE id_socio = ?";

    private static final String SQL_ELIMINAR =
            "DELETE FROM socio WHERE id_socio = ?";

    private static final String TIPO_ESTUDIANTE = "ESTUDIANTE";

    @Override
    public List<Socio> listar() throws DatosException {
        List<Socio> socios = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_LISTAR);
             ResultSet filas = sentencia.executeQuery()) {

            while (filas.next()) {
                socios.add(convertirFilaEnSocio(filas));
            }
        } catch (SQLException e) {
            throw new DatosException("No se pudieron cargar los socios: " + e.getMessage(), e);
        }
        return socios;
    }

    @Override
    public void insertar(Socio socio) throws DatosException {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia =
                     conexion.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setString(1, socio.getNombre());
            sentencia.setInt(2, socio.getEdad());
            sentencia.setString(3, socio.getTipo().toUpperCase());
            sentencia.setInt(4, socio.getPlan().getId());

            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas != 1) {
                throw new DatosException("No se guardó el socio (filas afectadas: " + filasAfectadas + ")");
            }

            // Recuperamos el id que generó AUTO_INCREMENT y se lo ponemos al objeto
            try (ResultSet claves = sentencia.getGeneratedKeys()) {
                if (claves.next()) {
                    socio.setId(claves.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new DatosException("Error al guardar el socio: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Socio socio) throws DatosException {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ACTUALIZAR)) {

            sentencia.setString(1, socio.getNombre());
            sentencia.setInt(2, socio.getEdad());
            sentencia.setString(3, socio.getTipo().toUpperCase());
            sentencia.setInt(4, socio.getPlan().getId());
            sentencia.setInt(5, socio.getId());

            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas == 0) {
                throw new DatosException("No existe un socio con id " + socio.getId());
            }
        } catch (SQLException e) {
            throw new DatosException("Error al actualizar el socio: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int idSocio) throws DatosException {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ELIMINAR)) {

            sentencia.setInt(1, idSocio);

            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas == 0) {
                throw new DatosException("No existe un socio con id " + idSocio);
            }
        } catch (SQLException e) {
            throw new DatosException("Error al eliminar el socio: " + e.getMessage(), e);
        }
    }

    /** Convierte UNA fila del ResultSet en UN objeto del modelo. */
    private Socio convertirFilaEnSocio(ResultSet fila) throws SQLException {
        Plan plan = new Plan(
                fila.getInt("id_plan"),
                fila.getString("nombre_plan"),
                fila.getInt("precio_mensual"));

        int id = fila.getInt("id_socio");
        String nombre = fila.getString("nombre");
        int edad = fila.getInt("edad");
        String tipo = fila.getString("tipo");

        // La columna "tipo" decide qué subclase se crea
        if (TIPO_ESTUDIANTE.equals(tipo)) {
            return new SocioEstudiante(id, nombre, edad, plan);
        }
        return new SocioRegular(id, nombre, edad, plan);
    }
}
