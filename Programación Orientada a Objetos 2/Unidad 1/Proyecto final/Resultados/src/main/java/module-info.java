module com.galileo.resultados {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.galileo.resultados to javafx.fxml;
    exports com.galileo.resultados;
}