package cl.duoc.gimnasio.controller;

import cl.duoc.gimnasio.model.Plan;
import cl.duoc.gimnasio.model.Socio;
import cl.duoc.gimnasio.model.SocioEstudiante;
import cl.duoc.gimnasio.model.SocioRegular;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.List;

/**
 * Controlador del formulario (formulario-view.fxml).
 * Valida los datos y arma el objeto Socio. NO guarda en la base de datos:
 * eso lo hace el PrincipalController a través del Repository.
 */
public class FormularioController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtEdad;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private ComboBox<Plan> cmbPlan;
    @FXML private Label lblError;

    private int idSocio = 0;     // 0 = socio nuevo (la BD le asignará el id)
    private Socio resultado;     // queda en null si el usuario cancela

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("Regular", "Estudiante");
        lblError.setText("");
    }

    /** Datos que recibe desde la ventana principal. */
    public void setPlanes(List<Plan> planes) {
        cmbPlan.getItems().setAll(planes);
    }

    /** Si recibe un socio, rellena el formulario (modo editar). */
    public void setSocio(Socio socio) {
        if (socio != null) {
            idSocio = socio.getId();
            txtNombre.setText(socio.getNombre());
            txtEdad.setText(String.valueOf(socio.getEdad()));
            cmbTipo.setValue(socio.getTipo());
            cmbPlan.setValue(socio.getPlan());
        }
    }

    /** Dato que devuelve a la ventana principal. */
    public Socio getResultado() {
        return resultado;
    }

    @FXML
    private void onGuardar() {
        // ----- Validaciones: si algo falla, se muestra qué corregir y NO se guarda -----
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            lblError.setText("El nombre es obligatorio.");
            return;
        }

        int edad;
        try {
            edad = Integer.parseInt(txtEdad.getText().trim());
        } catch (NumberFormatException e) {
            lblError.setText("La edad debe ser un número entero (ejemplo: 25).");
            return;
        }
        if (edad < 14 || edad > 99) {
            lblError.setText("La edad debe estar entre 14 y 99 años.");
            return;
        }

        String tipo = cmbTipo.getValue();
        if (tipo == null) {
            lblError.setText("Selecciona el tipo de socio.");
            return;
        }

        Plan plan = cmbPlan.getValue();
        if (plan == null) {
            lblError.setText("Selecciona un plan.");
            return;
        }

        // ----- Datos válidos: se crea la subclase que corresponde -----
        if (tipo.equals("Estudiante")) {
            resultado = new SocioEstudiante(idSocio, nombre, edad, plan);
        } else {
            resultado = new SocioRegular(idSocio, nombre, edad, plan);
        }
        cerrarVentana();
    }

    @FXML
    private void onCancelar() {
        resultado = null;
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage ventana = (Stage) txtNombre.getScene().getWindow();
        ventana.close();
    }
}
