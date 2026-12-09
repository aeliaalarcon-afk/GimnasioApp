package cl.duoc.gimnasio.repository;

import cl.duoc.gimnasio.dao.DatosException;
import cl.duoc.gimnasio.dao.PlanDAO;
import cl.duoc.gimnasio.dao.SocioDAO;
import cl.duoc.gimnasio.model.Plan;
import cl.duoc.gimnasio.model.Socio;

import java.util.List;

/**
 * Repository: el ÚNICO punto de acceso a los datos para el controlador.
 * Trabaja con las INTERFACES SocioDAO y PlanDAO, no con las clases MariaDB.
 * Si mañana cambiamos MariaDB por otra cosa, esta clase no cambia.
 */
public class GimnasioRepository {

    private final SocioDAO socioDAO;
    private final PlanDAO planDAO;

    /** Las implementaciones concretas se "inyectan" desde afuera (en App). */
    public GimnasioRepository(SocioDAO socioDAO, PlanDAO planDAO) {
        this.socioDAO = socioDAO;
        this.planDAO = planDAO;
    }

    public List<Socio> listarSocios() throws DatosException {
        return socioDAO.listar();
    }

    public void agregarSocio(Socio socio) throws DatosException {
        socioDAO.insertar(socio);
    }

    public void actualizarSocio(Socio socio) throws DatosException {
        socioDAO.actualizar(socio);
    }

    public void eliminarSocio(Socio socio) throws DatosException {
        socioDAO.eliminar(socio.getId());
    }

    public List<Plan> listarPlanes() throws DatosException {
        return planDAO.listar();
    }
}
