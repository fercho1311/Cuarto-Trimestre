module com.galileo.foro2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.galileo.foro2 to javafx.fxml;
    exports com.galileo.foro2;
    exports com.galileo.foro2.controladores;
    opens com.galileo.foro2.controladores to javafx.fxml;
    opens com.galileo.foro2.modelos;
}