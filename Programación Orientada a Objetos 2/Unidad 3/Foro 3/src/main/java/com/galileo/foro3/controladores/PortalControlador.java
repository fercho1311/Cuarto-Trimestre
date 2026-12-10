package com.galileo.foro3.controladores;

import com.galileo.foro3.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import java.io.IOException;
import javafx.scene.Node;
import javafx.stage.Stage;

public class PortalControlador {

    @FXML
    private Button botonSalir;

    @FXML
    private Button botonVerCursosAsignados;

    @FXML
    private Button botonVerCursosDisponibles;

    @FXML
    private Button botonVerCursosRetirados;

    public Application app;

    public void setMain(Application main){
        this.app = main;
    }

    @FXML
    public void Salir(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    public void verCursosAsignados(ActionEvent event) throws IOException {
        app.cargarCursosAsignados();
    }

    @FXML
    public void verCursosDisponibles(ActionEvent event) throws IOException {
        app.cargarCursosDisponibles();
    }

    @FXML
    public void verCursosRetirados(ActionEvent event) throws IOException {
        app.cargarCursosRetirados();
    }

}
