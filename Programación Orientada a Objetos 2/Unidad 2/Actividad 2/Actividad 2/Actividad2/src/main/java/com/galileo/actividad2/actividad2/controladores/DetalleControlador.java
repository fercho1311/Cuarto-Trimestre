package com.galileo.actividad2.actividad2.controladores;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import com.galileo.actividad2.actividad2.modelos.Estudiante;

public class DetalleControlador {

    @FXML
    private TextField campoAsistencia;

    @FXML
    private TextField campoCarnet;

    @FXML
    private TextField campoGrado;

    @FXML
    private TextField campoNombre;

    public void mostrarEstudiante(Estudiante estudiante) {

        campoNombre.setText(estudiante.getNombre());
        campoCarnet.setText(estudiante.getCarnet());
        campoGrado.setText(String.valueOf(estudiante.getGrado()));
        campoAsistencia.setText(estudiante.getAsistencia() ? "Asistió" : "No asistió");

    }

}
