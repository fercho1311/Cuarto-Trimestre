
package com.galileo.foro2.controladores;

import com.galileo.foro2.Application;
import com.galileo.foro2.modelos.Curso;
import com.galileo.foro2.modelos.Horario;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class CursosRetiradosControlador {

    @FXML
    private TableView<Curso> tableCursosRetirados;

    @FXML
    private TableColumn<Curso, String> columnCodigo;

    @FXML
    private TableColumn<Curso, String> columnCurso;

    @FXML
    private TableColumn<Curso, String> columnHorario;

    @FXML
    private TableColumn<Curso, String> columnProfesor;

    @FXML
    private TableColumn<Curso, String> columnDescripcion;

    @FXML
    private TableColumn<Curso, Integer> columnCreditos;

    public Application app;

    public void setMain(Application main) {
        this.app = main;

        columnHorario.setCellValueFactory(data -> {
            Horario horario = app.getEstudiante().obtenerHorarioRetirado(data.getValue());

            return new SimpleStringProperty(horario != null ? horario.toString() : "");
        });

        cargarCursos();
    }

    @FXML
    public void initialize() {

        columnCodigo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCodCurso()));

        columnCurso.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombre()));

        columnProfesor.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getProfesor().getNombre()));

        columnDescripcion.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDescripcion()));

        columnCreditos.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getCreditos()).asObject());
    }

    public void cargarCursos() {

        ObservableList<Curso> cursos = FXCollections.observableArrayList(app.getEstudiante().getCursosRetirados());

        tableCursosRetirados.setItems(cursos);
    }

    @FXML
    public void botonRegresar(ActionEvent event) {

        Stage stage = (Stage) tableCursosRetirados.getScene().getWindow();
        stage.close();
    }
}
