module cl.duoc.gimnasio {
    requires javafx.controls;   // botones, tablas, ventanas
    requires javafx.fxml;       // cargar archivos .fxml
    requires java.sql;          // JDBC: Connection, PreparedStatement, ResultSet
    requires org.mariadb.jdbc;  // driver de MariaDB

    // FXMLLoader usa reflexión para inyectar los @FXML en los controladores
    opens cl.duoc.gimnasio.controller to javafx.fxml;

    // PropertyValueFactory lee los getters del modelo (getNombre, getEdad...) por reflexión
    opens cl.duoc.gimnasio.model to javafx.base;

    // Paquete con la clase de inicio (App)
    exports cl.duoc.gimnasio;
}
