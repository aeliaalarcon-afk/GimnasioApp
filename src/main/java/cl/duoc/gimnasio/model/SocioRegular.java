package cl.duoc.gimnasio.model;

/**
 * Socio regular: paga el precio completo de su plan.
 */
public class SocioRegular extends Socio {

    public SocioRegular(int id, String nombre, int edad, Plan plan) {
        super(id, nombre, edad, plan);
    }

    @Override
    public String getTipo() {
        return "Regular";
    }

    /** Redefinición: el regular paga el 100% del precio del plan. */
    @Override
    public int calcularMensualidad() {
        return getPlan().getPrecioMensual();
    }
}
