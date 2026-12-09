package cl.duoc.gimnasio.model;

/**
 * Interfaz: define un CONTRATO.
 * Todo lo que sea "cobrable" está obligado a saber calcular su mensualidad.
 * No dice CÓMO se calcula: eso lo decide cada clase que la implementa.
 */
public interface Cobrable {

    int calcularMensualidad();
}
