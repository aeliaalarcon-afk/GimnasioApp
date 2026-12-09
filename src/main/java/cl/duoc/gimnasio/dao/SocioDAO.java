package cl.duoc.gimnasio.dao;

import cl.duoc.gimnasio.model.Socio;

import java.util.List;

/**
 * Interfaz DAO: el CONTRATO de qué se puede hacer con los socios (CRUD).
 * No tiene SQL. El SQL vive en la implementación (SocioDAOMariaDB).
 */
public interface SocioDAO {

    List<Socio> listar() throws DatosException;

    void insertar(Socio socio) throws DatosException;

    void actualizar(Socio socio) throws DatosException;

    void eliminar(int idSocio) throws DatosException;
}
