package com.galileo.foro3.controladores;

import com.galileo.foro3.Application;
import com.galileo.foro3.DAO.AsignacionDAO;
import com.galileo.foro3.DAO.HorarioDAO;
import com.galileo.foro3.modelos.Curso;
import com.galileo.foro3.modelos.Estudiante;
import com.galileo.foro3.modelos.Horario;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.Optional;

public class CursosDisponiblesControlador {

    @FXML
    private Button botonAsignar;

    @FXML
    private Button botonRegresar;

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

    @FXML
    private TableView<Curso> tableCursosDisponibles;

    public Application app;

    public void setMain(Application main) {
        this.app = main;
        cargarCursos();
    }

    @FXML
    public void initialize() {

        columnCodigo.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getCodCurso()));

        columnCurso.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getNombre()));

        columnProfesor.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getProfesor().getNombre()));

        columnDescripcion.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getDescripcion()));

        columnCreditos.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(
                        data.getValue().getCreditos()).asObject());

        columnHorario.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getHorarios().toString()));
    }

    @FXML
    public void asignarCurso(ActionEvent event) {

        Curso cursoSeleccionado =
                tableCursosDisponibles.getSelectionModel().getSelectedItem();

        if (cursoSeleccionado == null) {
            mostrarAlerta(
                    Alert.AlertType.WARNING,
                    "Curso no seleccionado",
                    "Debes seleccionar un curso de la tabla."
            );
            return;
        }

        if (cursoSeleccionado.getHorarios().isEmpty()) {
            mostrarAlerta(
                    Alert.AlertType.ERROR,
                    "Sin horarios",
                    "Este curso no tiene horarios disponibles."
            );
            return;
        }

        ChoiceDialog<Horario> dialog = new ChoiceDialog<>(
                cursoSeleccionado.getHorarios().get(0),
                cursoSeleccionado.getHorarios()
        );

        dialog.setTitle("Asignar curso");
        dialog.setHeaderText(
                "Selecciona el horario para " + cursoSeleccionado.getNombre()
        );
        dialog.setContentText("Horario:");

        Optional<Horario> resultado = dialog.showAndWait();

        if (!resultado.isPresent()) {
            return;
        }

        Horario horarioSeleccionado = resultado.get();

        Estudiante estudiante = app.getEstudiante();

        if (estudiante.cursoFueRetirado(cursoSeleccionado)) {
            mostrarAlerta(
                    Alert.AlertType.ERROR,
                    "Curso retirado",
                    "No puedes volver a asignarte este curso."
            );
            return;
        }

        if (estudiante.cursoEstaAsignado(cursoSeleccionado)) {
            mostrarAlerta(
                    Alert.AlertType.INFORMATION,
                    "Curso asignado",
                    "Este curso ya está asignado."
            );
            return;
        }

        if (estudiante.existeConflicto(horarioSeleccionado)) {
            mostrarAlerta(
                    Alert.AlertType.WARNING,
                    "Conflicto de horario",
                    "El horario seleccionado se traslapa con otro curso " +
                            "que ya tienes asignado.\n\n" +
                            "Curso: " + cursoSeleccionado.getNombre() +
                            "\nHorario: " + horarioSeleccionado +
                            "\n\nSelecciona otro horario."
            );
            return;
        }

        // Buscar el ID del horario en SQLite
        HorarioDAO horarioDAO = new HorarioDAO();

        int idHorario = horarioDAO.obtenerIdHorario(
                cursoSeleccionado.getCodCurso(),
                horarioSeleccionado
        );

        if (idHorario == -1) {
            mostrarAlerta(
                    Alert.AlertType.ERROR,
                    "Error de horario",
                    "No se encontró el horario seleccionado en la base de datos."
            );
            return;
        }

        // Guardar la asignación en SQLite
        AsignacionDAO asignacionDAO = new AsignacionDAO();

        boolean guardado = asignacionDAO.registrarAsignacion(
                estudiante.getCarnet(),
                cursoSeleccionado.getCodCurso(),
                idHorario
        );

        if (!guardado) {
            mostrarAlerta(
                    Alert.AlertType.ERROR,
                    "Error de base de datos",
                    "No fue posible guardar la asignación."
            );
            return;
        }

        // Actualizar la información en memoria
        boolean asignado = estudiante.asignarCurso(
                cursoSeleccionado,
                horarioSeleccionado
        );

        if (asignado) {

            mostrarAlerta(
                    Alert.AlertType.INFORMATION,
                    "Curso asignado",
                    "El curso " + cursoSeleccionado.getNombre() +
                            " fue asignado correctamente.\n\n" +
                            "Horario: " + horarioSeleccionado
            );

            cargarCursos();

        } else {

            mostrarAlerta(
                    Alert.AlertType.ERROR,
                    "Error",
                    "No fue posible asignar el curso."
            );
        }
    }

    public void cargarCursos() {

        ObservableList<Curso> cursosDisponibles =
                FXCollections.observableArrayList();

        if (app == null) {
            return;
        }

        for (Curso curso : app.getCarrera().getCursos()) {

            if (!app.getEstudiante().cursoEstaAsignado(curso)
                    && !app.getEstudiante().cursoFueRetirado(curso)) {

                cursosDisponibles.add(curso);
            }
        }

        tableCursosDisponibles.setItems(cursosDisponibles);
    }

    private void mostrarAlerta(
            Alert.AlertType tipo,
            String titulo,
            String mensaje) {

        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    @FXML
    public void regresarVentanaAnterior(ActionEvent event) {

        Stage stage = (Stage) botonRegresar.getScene().getWindow();
        stage.close();
    }
}
