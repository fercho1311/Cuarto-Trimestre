module com.galileo.encuesta {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.xerial.sqlitejdbc;

    opens com.galileo.encuesta to javafx.fxml;
    exports com.galileo.encuesta;
    exports com.galileo.encuesta.controladores;
    opens com.galileo.encuesta.controladores to javafx.fxml;
}