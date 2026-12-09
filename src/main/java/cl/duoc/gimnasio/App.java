package cl.duoc.gimnasio;

import cl.duoc.gimnasio.controller.PrincipalController;
import cl.duoc.gimnasio.dao.ConexionBD;
import cl.duoc.gimnasio.dao.PlanDAOMariaDB;
import cl.duoc.gimnasio.dao.SocioDAOMariaDB;
import cl.duoc.gimnasio.repository.GimnasioRepository;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Clase de inicio de JavaFX.
 * Ciclo de vida: main() -> launch() -> start(stage).
 */
public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // 1) Antes de mostrar nada, comprobamos que MariaDB responde
        if (!ConexionBD.probarConexion()) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Sin conexión");
            alerta.setHeaderText("No se pudo conectar a la base de datos gimnasio_db");
            alerta.setContentText("Revisa que MariaDB esté encendido y que hayas ejecutado sql/gimnasio_db.sql.");
            alerta.showAndWait();
            Platform.exit();
            return;
        }

        // 2) Armamos las capas: DAO concretos -> Repository
        GimnasioRepository repository = new GimnasioRepository(new SocioDAOMariaDB(), new PlanDAOMariaDB());

        // 3) Cargamos la vista principal (FXML) y le entregamos el Repository a su controlador
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/cl/duoc/gimnasio/view/principal-view.fxml"));
        Scene scene = new Scene(loader.load(), 820, 520);
        PrincipalController controlador = loader.getController();
        controlador.setRepository(repository);

        stage.setTitle("Gimnasio FitDuoc · Socios");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
