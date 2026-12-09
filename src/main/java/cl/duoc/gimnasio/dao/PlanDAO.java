package cl.duoc.gimnasio.dao;

import cl.duoc.gimnasio.model.Plan;

import java.util.List;

/**
 * Interfaz DAO de la tabla plan.
 * Los planes vienen cargados en el script SQL; la app solo los consulta
 * para llenar el ComboBox del formulario.
 */
public interface PlanDAO {

    List<Plan> listar() throws DatosException;
}
