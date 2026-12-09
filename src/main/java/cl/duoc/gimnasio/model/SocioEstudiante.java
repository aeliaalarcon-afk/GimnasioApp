package cl.duoc.gimnasio.model;

/**
 * Socio estudiante: tiene 30% de descuento sobre el precio de su plan.
 */
public class SocioEstudiante extends Socio {

    public static final int DESCUENTO_PORCENTAJE = 30;

    public SocioEstudiante(int id, String nombre, int edad, Plan plan) {
        super(id, nombre, edad, plan);
    }

    @Override
    public String getTipo() {
        return "Estudiante";
    }

    /** Redefinición: el estudiante paga el precio del plan menos 30%. */
    @Override
    public int calcularMensualidad() {
        int precio = getPlan().getPrecioMensual();
        int descuento = precio * DESCUENTO_PORCENTAJE / 100;
        return precio - descuento;
    }
}
