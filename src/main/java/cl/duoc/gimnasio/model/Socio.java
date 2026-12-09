package cl.duoc.gimnasio.model;

/**
 * Clase ABSTRACTA: representa lo que todos los socios tienen en común.
 * No se puede hacer "new Socio(...)": solo se crean SocioRegular o SocioEstudiante.
 *
 * Implementa Cobrable, pero NO escribe calcularMensualidad():
 * obliga a cada subclase a definir su propia forma de cobrar.
 */
public abstract class Socio implements Cobrable {

    // Encapsulamiento: atributos privados y con tipo declarado
    private int id;
    private String nombre;
    private int edad;
    private Plan plan;          // colaboración: un socio tiene un plan

    protected Socio(int id, String nombre, int edad, Plan plan) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.plan = plan;
    }

    /** Cada subclase dice qué tipo de socio es ("Regular" o "Estudiante"). */
    public abstract String getTipo();

    /**
     * SOBRECARGA: mismo nombre que calcularMensualidad(), pero recibe un parámetro.
     * Calcula cuánto paga el socio por varios meses.
     * Llama a calcularMensualidad() y Java ejecuta la versión de la subclase (polimorfismo).
     */
    public int calcularMensualidad(int meses) {
        return calcularMensualidad() * meses;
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

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Plan getPlan() {
        return plan;
    }

    public void setPlan(Plan plan) {
        this.plan = plan;
    }

    @Override
    public String toString() {
        return getTipo() + ": " + nombre;
    }
}
