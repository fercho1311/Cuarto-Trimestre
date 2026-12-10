module com.galileo.actividad3u {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.galileo.actividad3u to javafx.fxml;
    opens com.galileo.actividad3u.controladores to javafx.fxml;

    exports com.galileo.actividad3u;
}