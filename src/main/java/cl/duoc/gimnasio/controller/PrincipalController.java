package cl.duoc.gimnasio.controller;

import cl.duoc.gimnasio.dao.DatosException;
import cl.duoc.gimnasio.model.CalculadoraIngresos;
import cl.duoc.gimnasio.model.Socio;
import cl.duoc.gimnasio.repository.GimnasioRepository;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

/**
 * Controlador de la vista principal (principal-view.fxml).
 * Responde a los botones, filtra la tabla y habla SOLO con el Repository.
 */
public class PrincipalController {

    // Componentes de la vista: el nombre coincide con el fx:id del FXML
    @FXML private TextField txtFiltro;
    @FXML private TableView<Socio> tablaSocios;
    @FXML private TableColumn<Socio, Integer> colId;
    @FXML private TableColumn<Socio, String> colNombre;
    @FXML private TableColumn<Socio, Integer> colEdad;
    @FXML private TableColumn<Socio, String> colTipo;
    @FXML private TableColumn<Socio, String> colPlan;
    @FXML private TableColumn<Socio, Integer> colMensualidad;
    @FXML private Label lblResumen;
    @FXML private Button btnEditar;
    @FXML private Button btnEliminar;

    private GimnasioRepository repository;

    // Lista observable: si cambia, la tabla se actualiza sola
    private final ObservableList<Socio> socios = FXCollections.observableArrayList();
    // Lista filtrada: "envuelve" a la observable y muestra solo lo que cumple el filtro
    private final FilteredList<Socio> sociosFiltrados = new FilteredList<>(socios, socio -> true);

    private final CalculadoraIngresos calculadora = new CalculadoraIngresos();

    /** Se ejecuta automáticamente al cargar el FXML: estado inicial de la vista. */
    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));          // llama a getId()
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));  // llama a getNombre()
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));      // llama a getEdad()
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));      // llama a getTipo()
        colPlan.setCellValueFactory(celda ->
                new SimpleStringProperty(celda.getValue().getPlan().getNombre()));
        // Polimorfismo visible: cada fila llama a calcularMensualidad() de SU subclase
        colMensualidad.setCellValueFactory(celda ->
                new SimpleObjectProperty<>(celda.getValue().calcularMensualidad()));

        tablaSocios.setItems(sociosFiltrados);

        // Editar y Eliminar solo se activan cuando hay una fila seleccionada
        btnEditar.disableProperty().bind(tablaSocios.getSelectionModel().selectedItemProperty().isNull());
        btnEliminar.disableProperty().bind(tablaSocios.getSelectionModel().selectedItemProperty().isNull());

        // Filtro en tiempo real: cada vez que cambia el texto, se vuelve a filtrar
        txtFiltro.textProperty().addListener((observable, textoAnterior, textoNuevo) -> aplicarFiltro(textoNuevo));
    }

    /** App entrega el Repository después de cargar la vista; recién ahí cargamos los datos. */
    public void setRepository(GimnasioRepository repository) {
        this.repository = repository;
        cargarSocios();
    }

    private void cargarSocios() {
        try {
            socios.setAll(repository.listarSocios());
        } catch (DatosException e) {
            mostrarError(e.getMessage());
        }
        actualizarResumen();
    }

    private void aplicarFiltro(String texto) {
        String criterio = texto.trim().toLowerCase();
        sociosFiltrados.setPredicate(socio -> {
            if (criterio.isEmpty()) {
                return true;
            }
            return socio.getNombre().toLowerCase().contains(criterio)
                    || socio.getTipo().toLowerCase().contains(criterio)
                    || socio.getPlan().getNombre().toLowerCase().contains(criterio);
        });
        actualizarResumen();
    }

    // ---------------- Botones (onAction="#..." en el FXML) ----------------

    /** Borra el texto del buscador; el listener del filtro vuelve a mostrar todos los socios. */
    @FXML
    private void onLimpiarFiltro() {
        txtFiltro.clear();
        txtFiltro.requestFocus();
    }

    @FXML
    private void onNuevo() {
        Socio nuevo = abrirFormulario(null);
        if (nuevo == null) {
            return; // el usuario canceló
        }
        try {
            repository.agregarSocio(nuevo);      // INSERT en la base de datos
            socios.add(nuevo);                   // la tabla se actualiza sola
            tablaSocios.getSelectionModel().select(nuevo);
            actualizarResumen();
        } catch (DatosException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onEditar() {
        Socio seleccionado = tablaSocios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAviso("Selecciona un socio de la tabla para editarlo.");
            return;
        }
        Socio editado = abrirFormulario(seleccionado);
        if (editado == null) {
            return;
        }
        try {
            repository.actualizarSocio(editado);  // UPDATE en la base de datos
            int posicion = socios.indexOf(seleccionado);
            socios.set(posicion, editado);        // reemplaza la fila en la tabla
            tablaSocios.getSelectionModel().select(editado);
            actualizarResumen();
        } catch (DatosException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onEliminar() {
        Socio seleccionado = tablaSocios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAviso("Selecciona un socio de la tabla para eliminarlo.");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Eliminar socio");
        confirmacion.setHeaderText("¿Eliminar a " + seleccionado.getNombre() + "?");
        confirmacion.setContentText("Esta acción no se puede deshacer.");
        Optional<ButtonType> respuesta = confirmacion.showAndWait();

        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            try {
                repository.eliminarSocio(seleccionado);   // DELETE en la base de datos
                socios.remove(seleccionado);              // desaparece de la tabla
                actualizarResumen();
            } catch (DatosException e) {
                mostrarError(e.getMessage());
            }
        }
    }

    // ---------------- Ventana secundaria (formulario) ----------------

    /**
     * Abre el formulario como ventana modal.
     * socio == null  -> formulario vacío (nuevo)
     * socio != null  -> formulario con los datos del socio (editar)
     * Devuelve el socio creado/editado, o null si el usuario canceló.
     */
    private Socio abrirFormulario(Socio socio) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/gimnasio/view/formulario-view.fxml"));
            Parent raiz = loader.load();

            // Transferencia de datos: principal -> formulario
            FormularioController formulario = loader.getController();
            formulario.setPlanes(repository.listarPlanes());
            formulario.setSocio(socio);

            Stage ventana = new Stage();
            ventana.setTitle(socio == null ? "Nuevo socio" : "Editar socio");
            ventana.initModality(Modality.APPLICATION_MODAL);   // bloquea la ventana principal
            ventana.initOwner(tablaSocios.getScene().getWindow());
            ventana.setScene(new Scene(raiz));
            ventana.showAndWait();                               // espera hasta que se cierre

            // Transferencia de datos: formulario -> principal
            return formulario.getResultado();
        } catch (IOException e) {
            mostrarError("No se pudo abrir el formulario: " + e.getMessage());
        } catch (DatosException e) {
            mostrarError(e.getMessage());
        }
        return null;
    }

    // ---------------- Apoyo ----------------

    private void actualizarResumen() {
        int mensual = calculadora.calcularTotal(sociosFiltrados);
        int anual = calculadora.calcularTotal(sociosFiltrados, 12);
        int estudiantes = calculadora.contarEstudiantes(sociosFiltrados);
        lblResumen.setText(String.format("Socios: %d  |  Estudiantes: %d  |  Ingreso mensual: $%,d  |  Ingreso anual: $%,d",
                sociosFiltrados.size(), estudiantes, mensual, anual));
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR, mensaje);
        alerta.setHeaderText("Ocurrió un error");
        alerta.showAndWait();
    }

    private void mostrarAviso(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION, mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
}
