package com.galileo.actividad2.actividad2.controladores;

import com.galileo.actividad2.actividad2.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

import java.io.IOException;

public class InicioSesionControlador {


    @FXML
    private Button botonInicioSesion;

    @FXML
    private TextField campoContrasena;

    @FXML
    private TextField campoNombre;

    @FXML
    void iniciarSesion(ActionEvent event) {
        String nombre = campoNombre.getText();
        String password = campoContrasena.getText();

        if(nombre.isEmpty() || password.isEmpty()){
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Campos vacíos");
            alerta.setHeaderText(null);
            alerta.setContentText("No pueden haber campos vacíos");
            alerta.showAndWait();
            return;
        }

        if (application.validarAdministrador(nombre, password)) {
            try {
                application.cargarAsistencia();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error de inicio de sesión");
            alerta.setHeaderText(null);
            alerta.setContentText("Datos no válidos");
            alerta.showAndWait();
        }
    }

    private Application application;
    public void setMain(Application application) {
        this.application = application;
    }

}
