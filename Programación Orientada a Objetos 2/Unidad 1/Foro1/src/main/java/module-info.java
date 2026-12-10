module com.galileo.foro1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.galileo.foro1 to javafx.fxml;
    exports com.galileo.foro1;
}