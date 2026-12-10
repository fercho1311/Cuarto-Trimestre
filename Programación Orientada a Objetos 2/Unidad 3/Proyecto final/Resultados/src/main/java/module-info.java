module com.galileo.resultados {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.xerial.sqlitejdbc;

    opens com.galileo.resultados to javafx.fxml;
    opens com.galileo.resultados.controladores to javafx.fxml;
    opens com.galileo.resultados.modelos to javafx.base;

    exports com.galileo.resultados;
    exports com.galileo.resultados.controladores;
    exports com.galileo.resultados.modelos;
}
