package com.galileo.encuesta.controladores;

import com.galileo.encuesta.Conexion;
import com.galileo.encuesta.modelos.Encuesta;
import com.galileo.encuesta.modelos.Respuesta;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EncuestaControlador {

    @FXML
    private Button botonAnterior;

    @FXML
    private Button botonSiguiente;

    @FXML
    private TextArea comentario;

    @FXML
    private VBox contenedorOpciones;

    @FXML
    private RadioButton opcion1;

    @FXML
    private RadioButton opcion2;

    @FXML
    private RadioButton opcion3;

    @FXML
    private RadioButton opcion4;

    @FXML
    private RadioButton opcion5;

    @FXML
    private Label pregunta;

    @FXML
    private ToggleGroup toggleGroup1;

    private String[] preguntas = {
            "¿Cómo fue el servicio que recibió el día de hoy?",
            "¿Cómo calificaría la actitud y atención de nuestros empleados?",
            "¿Qué tan probable es que nos recomiende a sus amigos y conocidos?",
            "1 siendo poco probable y 5 siendo muy probable ¿Qué probabilidad hay de que vuelva a usar nuestros servicios?",
            "1 siendo nada claro y 5 siendo muy claro ¿Qué tan claros fueron los procesos que realizó?"
    };

    private Integer[] respuestas = new Integer[5];

    private int indicePregunta = 0;

    @FXML
    public void initialize() {

        pregunta.setText(preguntas[indicePregunta]);

        botonAnterior.setDisable(true);
        botonSiguiente.setDisable(true);

        comentario.setVisible(false);
        comentario.setManaged(false);
    }

    // Seleccionar y guardar una respuesta
    @FXML
    void seleccionarRespuesta(ActionEvent event) {

        RadioButton seleccion = (RadioButton) event.getSource();

        respuestas[indicePregunta] =
                Integer.parseInt(seleccion.getText());

        botonSiguiente.setDisable(false);
    }

    // Avanzar a la siguiente pregunta
    @FXML
    void preguntaSiguiente(ActionEvent event) {

        if (botonSiguiente.getText().equals("Finalizar")) {
            finalizarEncuesta();
            return;
        }

        indicePregunta++;

        if (indicePregunta < preguntas.length) {

            pregunta.setText(preguntas[indicePregunta]);

            toggleGroup1.selectToggle(null);

            recuperarRespuesta();

            botonAnterior.setDisable(false);

        } else {

            contenedorOpciones.setVisible(false);
            contenedorOpciones.setManaged(false);

            comentario.setVisible(true);
            comentario.setManaged(true);

            pregunta.setText("Si desea, puede dejar algún otro comentario");

            botonSiguiente.setText("Finalizar");
            botonSiguiente.setDisable(false);
        }
    }

    // Regresar a la pregunta anterior
    @FXML
    void preguntaAnterior(ActionEvent event) {

        if (indicePregunta == preguntas.length) {

            comentario.setVisible(false);
            comentario.setManaged(false);

            contenedorOpciones.setVisible(true);
            contenedorOpciones.setManaged(true);

            botonSiguiente.setText("Siguiente");
        }

        indicePregunta--;

        pregunta.setText(preguntas[indicePregunta]);

        recuperarRespuesta();

        botonSiguiente.setDisable(false);

        botonAnterior.setDisable(indicePregunta == 0);
    }

    // Recuperar una respuesta previamente seleccionada
    private void recuperarRespuesta() {

        toggleGroup1.selectToggle(null);

        if (respuestas[indicePregunta] == null) {
            botonSiguiente.setDisable(true);
            return;
        }

        switch (respuestas[indicePregunta]) {

            case 1:
                opcion1.setSelected(true);
                break;

            case 2:
                opcion2.setSelected(true);
                break;

            case 3:
                opcion3.setSelected(true);
                break;

            case 4:
                opcion4.setSelected(true);
                break;

            case 5:
                opcion5.setSelected(true);
                break;
        }

        botonSiguiente.setDisable(false);
    }

    // Finalizar y guardar la encuesta
    private void finalizarEncuesta() {

        // Verificar que las cinco preguntas tengan respuesta
        for (Integer respuesta : respuestas) {

            if (respuesta == null) {

                mostrarAlerta(
                        Alert.AlertType.WARNING,
                        "Encuesta incompleta",
                        "Debe responder las cinco preguntas antes de finalizar."
                );

                return;
            }
        }

        LocalDate fecha = LocalDate.now();

        List<Respuesta> listaRespuestas = new ArrayList<>();

        for (int i = 0; i < preguntas.length; i++) {

            Respuesta respuesta = new Respuesta(
                    preguntas[i],
                    respuestas[i],
                    fecha
            );

            listaRespuestas.add(respuesta);
        }

        Encuesta encuesta = new Encuesta(
                listaRespuestas,
                comentario.getText(),
                fecha
        );

        try {

            guardarEncuesta(encuesta);

            mostrarAlerta(
                    Alert.AlertType.INFORMATION,
                    "Encuesta guardada",
                    "La encuesta se guardó correctamente."
            );

            reiniciarEncuesta();

        } catch (SQLException e) {

            mostrarAlerta(
                    Alert.AlertType.ERROR,
                    "Error al guardar",
                    "No fue posible guardar la encuesta en la base de datos.\n\n"
                            + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // Guardar la encuesta y sus respuestas en una transacción
    private void guardarEncuesta(Encuesta encuesta) throws SQLException {

        try (Connection conexion = Conexion.conectar()) {

            conexion.setAutoCommit(false);

            try {

                // 1. Insertar la encuesta y su fecha
                String sqlEncuesta =
                        "INSERT INTO Encuesta (fecha) VALUES (?)";

                int idEncuesta;

                try (PreparedStatement sentencia = conexion.prepareStatement(
                        sqlEncuesta
                )) {

                    sentencia.setString(
                            1,
                            encuesta.getFecha().toString()
                    );

                    sentencia.executeUpdate();
                }

                // Obtener el ID generado por SQLite
                try (Statement sentencia = conexion.createStatement();
                     ResultSet resultado =
                             sentencia.executeQuery("SELECT last_insert_rowid()")) {

                    if (!resultado.next()) {
                        throw new SQLException(
                                "No se pudo obtener el ID de la encuesta."
                        );
                    }

                    idEncuesta = resultado.getInt(1);
                }

                // 2. Insertar las cinco respuestas
                String sqlRespuesta =
                        "INSERT INTO Respuesta "
                                + "(id_encuesta, pregunta, respuesta) "
                                + "VALUES (?, ?, ?)";

                try (PreparedStatement sentencia =
                             conexion.prepareStatement(sqlRespuesta)) {

                    for (Respuesta respuesta : encuesta.getRespuestas()) {

                        sentencia.setInt(1, idEncuesta);
                        sentencia.setString(2, respuesta.getPregunta());
                        sentencia.setInt(3, respuesta.getRespuesta());

                        sentencia.addBatch();
                    }

                    sentencia.executeBatch();
                }

                // 3. Insertar el comentario solamente si no está vacío
                if (encuesta.getComentario() != null
                        && !encuesta.getComentario().isBlank()) {

                    String sqlComentario =
                            "INSERT INTO Comentario "
                                    + "(id_encuesta, comentario) "
                                    + "VALUES (?, ?)";

                    try (PreparedStatement sentencia =
                                 conexion.prepareStatement(sqlComentario)) {

                        sentencia.setInt(1, idEncuesta);

                        sentencia.setString(
                                2,
                                encuesta.getComentario().trim()
                        );

                        sentencia.executeUpdate();
                    }
                }

                // 4. Confirmar todos los cambios
                conexion.commit();

            } catch (SQLException e) {

                // Si algo falla, deshacer todos los cambios
                conexion.rollback();

                throw e;
            }
        }
    }

    // Preparar el formulario para una nueva encuesta
    private void reiniciarEncuesta() {

        Arrays.fill(respuestas, null);

        indicePregunta = 0;

        comentario.clear();

        toggleGroup1.selectToggle(null);

        pregunta.setText(preguntas[indicePregunta]);

        contenedorOpciones.setVisible(true);
        contenedorOpciones.setManaged(true);

        comentario.setVisible(false);
        comentario.setManaged(false);

        botonAnterior.setDisable(true);

        botonSiguiente.setText("Siguiente");
        botonSiguiente.setDisable(true);
    }

    // Mostrar mensajes al usuario
    private void mostrarAlerta(
            Alert.AlertType tipo,
            String titulo,
            String mensaje
    ) {

        Alert alerta = new Alert(tipo);

        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);

        alerta.showAndWait();
    }
}
