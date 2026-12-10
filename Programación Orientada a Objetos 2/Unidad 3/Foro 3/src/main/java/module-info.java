module com.galileo.foro3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.galileo.foro3 to javafx.fxml;
    exports com.galileo.foro3;
    exports com.galileo.foro3.controladores;
    opens com.galileo.foro3.controladores to javafx.fxml;
    opens com.galileo.foro3.modelos;
    exports com.galileo.foro3.DAO;
    opens com.galileo.foro3.DAO to javafx.fxml;
}