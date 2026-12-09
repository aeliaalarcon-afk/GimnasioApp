package cl.duoc.gimnasio.dao;

import cl.duoc.gimnasio.model.Plan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación concreta de PlanDAO usando MariaDB.
 */
public class PlanDAOMariaDB implements PlanDAO {

    private static final String SQL_LISTAR =
            "SELECT id_plan, nombre, precio_mensual FROM plan ORDER BY precio_mensual";

    @Override
    public List<Plan> listar() throws DatosException {
        List<Plan> planes = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_LISTAR);
             ResultSet filas = sentencia.executeQuery()) {

            while (filas.next()) {
                planes.add(new Plan(
                        filas.getInt("id_plan"),
                        filas.getString("nombre"),
                        filas.getInt("precio_mensual")));
            }
        } catch (SQLException e) {
            throw new DatosException("No se pudieron cargar los planes: " + e.getMessage(), e);
        }
        return planes;
    }
}
