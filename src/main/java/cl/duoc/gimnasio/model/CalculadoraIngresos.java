package cl.duoc.gimnasio.model;

import java.util.List;

/**
 * Reglas de negocio sobre un conjunto de socios.
 * Aquí están los CICLOS (for) y CONDICIONES (if) del caso.
 */
public class CalculadoraIngresos {

    /** SOBRECARGA 1: ingreso de un solo mes. Reutiliza la versión con meses. */
    public int calcularTotal(List<Socio> socios) {
        return calcularTotal(socios, 1);
    }

    /** SOBRECARGA 2: ingreso de varios meses (por ejemplo 12 = un año). */
    public int calcularTotal(List<Socio> socios, int meses) {
        int total = 0;
        for (Socio socio : socios) {
            // Polimorfismo: la misma llamada da distinto resultado
            // si el objeto es SocioRegular o SocioEstudiante.
            total += socio.calcularMensualidad(meses);
        }
        return total;
    }

    /** Cuenta cuántos socios de la lista son estudiantes. */
    public int contarEstudiantes(List<Socio> socios) {
        int cantidad = 0;
        for (Socio socio : socios) {
            if (socio instanceof SocioEstudiante) {
                cantidad++;
            }
        }
        return cantidad;
    }
}
