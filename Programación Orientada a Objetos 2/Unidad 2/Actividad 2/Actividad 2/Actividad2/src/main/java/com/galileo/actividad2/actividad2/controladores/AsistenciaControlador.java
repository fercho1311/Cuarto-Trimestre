package com.galileo.actividad2.actividad2.controladores;

import com.galileo.actividad2.actividad2.Application;
import com.galileo.actividad2.actividad2.modelos.Estudiante;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import java.io.IOException;

public class AsistenciaControlador {

    @FXML
    private ListView<String> listadoAsistencia;

    @FXML
    private PieChart pieChart;

    private Application application;

    public void setMain(Application application) {
        this.application = application;
        cargarEstudiantes();
        cargarGrafico();
    }

    public void cargarEstudiantes() {
        listadoAsistencia.getItems().clear();

        for (Estudiante estudiante : application.getEstudiantes()) {
            listadoAsistencia.getItems().add(estudiante.getNombre());
        }
    }

    public void cargarGrafico() {

        int asistieron = 0;
        int faltaron = 0;

        for (Estudiante estudiante : application.getEstudiantes()) {
            if (estudiante.getAsistencia()) {
                asistieron++;
            } else {
                faltaron++;
            }
        }
        PieChart.Data datosAsistencia = new PieChart.Data("Asistieron", asistieron);
        PieChart.Data datosFaltas = new PieChart.Data("Faltaron", faltaron);

        pieChart.getData().clear();
        pieChart.getData().addAll(datosAsistencia, datosFaltas);
    }

    @FXML
    void seleccionarEstudiante(MouseEvent event) {

        int indice = listadoAsistencia.getSelectionModel().getSelectedIndex();

        if (indice >= 0) {
            Estudiante estudiante = application.getEstudiantes().get(indice);

            try {
                application.cargarDetalle(estudiante);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


}
