package cl.duoc.gimnasio.model;

/**
 * Plan del gimnasio (Básico, Full, Premium).
 * Cada socio TIENE un plan: así colaboran los objetos (Socio -> Plan).
 * En la base de datos corresponde a la tabla "plan".
 */
public class Plan {

    private int id;
    private String nombre;
    private int precioMensual;

    public Plan(int id, String nombre, int precioMensual) {
        this.id = id;
        this.nombre = nombre;
        this.precioMensual = precioMensual;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPrecioMensual() {
        return precioMensual;
    }

    public void setPrecioMensual(int precioMensual) {
        this.precioMensual = precioMensual;
    }

    /** Dos planes son iguales si tienen el mismo id (lo usa el ComboBox al editar). */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof Plan)) {
            return false;
        }
        return this.id == ((Plan) otro).id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    /** Redefinición de toString(): es el texto que muestra el ComboBox del formulario. */
    @Override
    public String toString() {
        return nombre + " ($" + precioMensual + ")";
    }
}
