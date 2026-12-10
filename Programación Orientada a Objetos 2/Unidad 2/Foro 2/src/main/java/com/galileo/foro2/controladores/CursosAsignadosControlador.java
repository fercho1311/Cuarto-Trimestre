
package com.galileo.foro2.controladores;

import com.galileo.foro2.Application;
import com.galileo.foro2.modelos.Curso;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CursosAsignadosControlador {

    @FXML
    private Button botonDesasignar;

    @FXML
    private Button botonRegresar;

    @FXML
    private TableColumn<Curso, String> columnCodigo;

    @FXML
    private TableColumn<Curso, Integer> columnCreditos;

    @FXML
    private TableColumn<Curso, String> columnCurso;

    @FXML
    private TableColumn<Curso, String> columnDescripcion;

    @FXML
    private TableColumn<Curso, String> columnHorario;

    @FXML
    private TableColumn<Curso, String> columnProfesor;

    @FXML
    private TableView<Curso> tableCursosAsignados;

    public Application app;

    public void setMain(Application main) {
        this.app = main;
        cargarCursos();
    }

    @FXML
    public void initialize() {

        columnCodigo.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCodCurso()));

        columnCurso.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNombre()));

        columnProfesor.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getProfesor().getNombre()));

        columnDescripcion.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDescripcion()));

        columnCreditos.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getCreditos()).asObject());

        columnHorario.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(app.getEstudiante().obtenerHorario(data.getValue()).toString()));

        // El botón se habilita solamente cuando hay un curso seleccionado
        botonDesasignar.setDisable(true);

        tableCursosAsignados.getSelectionModel().selectedItemProperty().addListener((observable, anterior, seleccionado) -> {
                    botonDesasignar.setDisable(seleccionado == null);
                });
    }

    public void cargarCursos() {

        ObservableList<Curso> cursos = FXCollections.observableArrayList(app.getEstudiante().getCursosAsignados());

        tableCursosAsignados.setItems(cursos);
    }

    @FXML
    public void botonRegresar(ActionEvent event) {

        Stage stage = (Stage) botonRegresar.getScene().getWindow();
        stage.close();
    }

    @FXML
    public void botonDesasignar(ActionEvent event) {
        Curso cursoSeleccionado = tableCursosAsignados.getSelectionModel().getSelectedItem();

        if (cursoSeleccionado == null) {
            return;
        }

        app.abrirRetirarCursos(cursoSeleccionado, this::cargarCursos);
    }
}
