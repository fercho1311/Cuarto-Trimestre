
package com.galileo.encuesta.controladores;

import com.galileo.encuesta.modelos.Encuesta;
import com.galileo.encuesta.modelos.Respuesta;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;

import java.time.LocalDate;
import java.util.ArrayList;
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

    // Respuestas seleccionadas
    private Integer[] respuestas = new Integer[5];

    // Índice de la pregunta actual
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

        // Si el botón dice Finalizar, guardar la encuesta
        if (botonSiguiente.getText().equals("Finalizar")) {
            finalizarEncuesta();
            return;
        }

        indicePregunta++;

        // Si todavía hay preguntas
        if (indicePregunta < preguntas.length) {

            pregunta.setText(preguntas[indicePregunta]);

            // Limpiar selección anterior
            toggleGroup1.selectToggle(null);

            recuperarRespuesta();

            botonAnterior.setDisable(false);

        } else {

            // Mostrar pantalla de comentarios
            contenedorOpciones.setVisible(false);
            contenedorOpciones.setManaged(false);

            comentario.setVisible(true);
            comentario.setManaged(true);

            pregunta.setText("Si desea, puede dejar algún otro comentario");

            botonSiguiente.setText("Finalizar");
            botonSiguiente.setDisable(false);
        }
    }

    @FXML
    void preguntaAnterior(ActionEvent event) {

        // Si estamos en comentarios, volver a la quinta pregunta
        if (indicePregunta == preguntas.length) {

            comentario.setVisible(false);
            comentario.setManaged(false);

            contenedorOpciones.setVisible(true);
            contenedorOpciones.setManaged(true);

            botonSiguiente.setText("Siguiente");
        }

        indicePregunta--;

        pregunta.setText(preguntas[indicePregunta]);

        // Recuperar la respuesta guardada
        recuperarRespuesta();

        botonSiguiente.setDisable(false);

        // Deshabilitar Anterior en la primera pregunta
        botonAnterior.setDisable(indicePregunta == 0);
    }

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

    private void finalizarEncuesta() {

        LocalDate fecha = LocalDate.now();

        List<Respuesta> listaRespuestas = new ArrayList<>();

        // Crear los cinco objetos Respuesta
        for (int i = 0; i < preguntas.length; i++) {

            Respuesta respuesta = new Respuesta(preguntas[i], respuestas[i], fecha);

            listaRespuestas.add(respuesta);
        }

        // Crear el objeto Encuesta
        Encuesta encuesta = new Encuesta(listaRespuestas, comentario.getText(), fecha);

        // Imprimir resultados en consola
        System.out.println("===== RESULTADOS DE LA ENCUESTA =====");
        System.out.println("Fecha: " + encuesta.getFecha());

        for (Respuesta respuesta : encuesta.getRespuestas()) {

            System.out.println("Pregunta: " + respuesta.getPregunta());
            System.out.println("Calificación: " + respuesta.getRespuesta());
            System.out.println("------------------------------------");
        }

        System.out.println("Comentario: " + encuesta.getComentario());
        System.out.println("====================================");
    }
}
