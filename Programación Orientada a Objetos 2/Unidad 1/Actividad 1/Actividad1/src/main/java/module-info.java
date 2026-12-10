module com.galileo.actividad1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.galileo.actividad1 to javafx.fxml;
    exports com.galileo.actividad1;
}