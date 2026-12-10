package com.galileo.foro3.controladores;

import com.galileo.foro3.Application;
import com.galileo.foro3.DAO.AsignacionDAO;
import com.galileo.foro3.modelos.Curso;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class RetiroControlador {

    @FXML
    private Button botonConfirmar;

    @FXML
    private Button botonRegresar;

    @FXML
    private TableView<Curso> tableCursosPorRetirar;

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

    private Application app;
    private Curso cursoSeleccionado;
    private Runnable alRetirar;

    @FXML
    public void initialize() {

        columnCodigo.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getCodCurso()));

        columnCurso.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getNombre()));

        columnHorario.setCellValueFactory(data ->
                new SimpleStringProperty(""));

        columnProfesor.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getProfesor().getNombre()));

        columnDescripcion.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getDescripcion()));

        columnCreditos.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getCreditos()).asObject());

        botonConfirmar.setDisable(true);

        tableCursosPorRetirar.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, anterior, seleccionado) -> {
                    botonConfirmar.setDisable(seleccionado == null);
                });
    }

    public void setMain(Application main, Curso curso, Runnable callback) {

        this.app = main;
        this.cursoSeleccionado = curso;
        this.alRetirar = callback;

        tableCursosPorRetirar.setItems(
                FXCollections.observableArrayList(curso)
        );

        System.out.println("Curso recibido: " + curso.getNombre());
    }

    @FXML
    public void botonRegresar(ActionEvent event) {

        Stage stage = (Stage) botonRegresar.getScene().getWindow();
        stage.close();
    }

    @FXML
    public void confirmarRetiroCurso(ActionEvent event) {

        Curso seleccionado =
                tableCursosPorRetirar.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            return;
        }

        // Registrar el retiro en SQLite
        AsignacionDAO asignacionDAO = new AsignacionDAO();

        boolean guardado = asignacionDAO.registrarRetiro(
                app.getEstudiante().getCarnet(),
                seleccionado.getCodCurso()
        );

        if (!guardado) {

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error al retirar");
            alerta.setHeaderText("No fue posible registrar el retiro");
            alerta.setContentText(
                    "No se pudo actualizar la asignación en la base de datos."
            );

            alerta.showAndWait();
            return;
        }

        // Actualizar las listas del estudiante en memoria
        boolean retirado = app.getEstudiante().retirarCurso(seleccionado);

        if (retirado) {

            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Retiro exitoso");
            alerta.setHeaderText("Curso retirado correctamente");
            alerta.setContentText(
                    "El curso " + seleccionado.getNombre() +
                            " fue retirado de tu asignación."
            );

            alerta.showAndWait();

            if (alRetirar != null) {
                alRetirar.run();
            }

            Stage stage = (Stage) botonConfirmar.getScene().getWindow();
            stage.close();

        } else {

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText("No fue posible retirar el curso");
            alerta.setContentText(
                    "El curso no pudo actualizarse en la lista del estudiante."
            );

            alerta.showAndWait();
        }
    }
}
