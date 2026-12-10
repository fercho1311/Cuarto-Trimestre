module com.galileo.actividad2.actividad2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.galileo.actividad2.actividad2 to javafx.fxml;
    exports com.galileo.actividad2.actividad2;
    exports com.galileo.actividad2.actividad2.controladores;
    exports com.galileo.actividad2.actividad2.modelos;
    opens com.galileo.actividad2.actividad2.controladores to javafx.fxml;
}