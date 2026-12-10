package com.galileo.actividad2.actividad2;

import com.galileo.actividad2.actividad2.controladores.AsistenciaControlador;
import com.galileo.actividad2.actividad2.controladores.InicioSesionControlador;
import com.galileo.actividad2.actividad2.controladores.DetalleControlador;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import com.galileo.actividad2.actividad2.modelos.Administrador;
import com.galileo.actividad2.actividad2.modelos.Estudiante;
import java.util.ArrayList;
import java.util.List;

import java.io.IOException;

public class Application extends javafx.application.Application {

    private Stage inicioSesionStage;
    private Administrador administrador = new Administrador("admin", "12345");
    private List<Estudiante> estudiantes = new ArrayList<>();

    @Override
    public void start(Stage stage) throws IOException {
        this.inicioSesionStage = stage;

        estudiantes.add(new Estudiante("Carlos Pineda", "1001", 1, true));
        estudiantes.add(new Estudiante("María Torres", "1002", 2, true));
        estudiantes.add(new Estudiante("José Madero", "1003", 3, false));
        estudiantes.add(new Estudiante("Ana Dardon", "1004", 1, true));
        estudiantes.add(new Estudiante("Pedro Picapiedra", "1005", 2, false));

        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("/com/galileo/actividad2/actividad2/inicio-sesion.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 400);
        stage.setTitle("Iniciar sesión");
        stage.setScene(scene);

        InicioSesionControlador isc = fxmlLoader.getController();
        isc.setMain(this);

        stage.show();
    }

    public void cargarAsistencia() throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("/com/galileo/actividad2/actividad2/asistencia.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage cargarAsistencia = new Stage();
        cargarAsistencia.setTitle("Asistencia");
        cargarAsistencia.setScene(scene);

        AsistenciaControlador ac = fxmlLoader.getController();
        ac.setMain(this);

        cargarAsistencia.initOwner(inicioSesionStage);
        cargarAsistencia.initModality(Modality.APPLICATION_MODAL);
        cargarAsistencia.show();
    }

    public boolean validarAdministrador(String nombre, String password) {
        return nombre.equals(administrador.getNombre()) && password.equals(administrador.getPassword());
    }

    public List<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void cargarDetalle(Estudiante estudiante) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("/com/galileo/actividad2/actividad2/detalle.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage detalleStage = new Stage();
        detalleStage.setTitle("Detalle del estudiante");
        detalleStage.setScene(scene);

        DetalleControlador dc = fxmlLoader.getController();
        dc.mostrarEstudiante(estudiante);

        detalleStage.initModality(Modality.APPLICATION_MODAL);
        detalleStage.showAndWait();
    }

}
