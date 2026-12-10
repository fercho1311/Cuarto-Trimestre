package com.galileo.resultados.controladores;

import com.galileo.resultados.modelos.Encuesta;
import com.galileo.resultados.modelos.Respuesta;
import com.galileo.resultados.modelos.ResultadoPregunta;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.collections.FXCollections;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ResultadosControlador {

    @FXML
    private Button botonComentarios;

    @FXML
    private TableColumn<ResultadoPregunta, String> colPregunta;

    @FXML
    private TableColumn<ResultadoPregunta, Integer> colUno;

    @FXML
    private TableColumn<ResultadoPregunta, Integer> colDos;

    @FXML
    private TableColumn<ResultadoPregunta, Integer> colTres;

    @FXML
    private TableColumn<ResultadoPregunta, Integer> colCuatro;

    @FXML
    private TableColumn<ResultadoPregunta, Integer> colCinco;

    @FXML
    private DatePicker consultarFecha;

    @FXML
    private BarChart<String, Number> grafica1;

    @FXML
    private BarChart<String, Number> grafica2;

    @FXML
    private CategoryAxis ejeX1;

    @FXML
    private NumberAxis ejeY1;

    @FXML
    private CategoryAxis ejeX2;

    @FXML
    private NumberAxis ejeY2;

    @FXML
    private TableView<ResultadoPregunta> tableView;

    private List<Encuesta> encuestas = new ArrayList<>();

    private String[] preguntas = {
            "¿Cómo fue el servicio que recibió el día de hoy?",
            "¿Cómo calificaría la actitud y atención de nuestros empleados?",
            "¿Qué tan probable es que nos recomiende a sus amigos y conocidos?",
            "¿Qué probabilidad hay de que vuelva a usar nuestros servicios?",
            "¿Qué tan claros fueron los procesos que realizó?"
    };

    @FXML
    public void initialize() {

        crearDatosPrueba();
        configurarTabla();
        llenarTabla();
        crearGraficaPromedios();

        System.out.println("Encuestas de prueba creadas: " + encuestas.size());
    }

    private void crearDatosPrueba() {

        encuestas.clear();

        int[][] datos = {
                {5, 4, 5, 4, 5},
                {4, 4, 3, 5, 4},
                {3, 5, 4, 3, 4},
                {5, 5, 5, 5, 5},
                {2, 3, 4, 3, 2}
        };

        String[] comentarios = {
                "Excelente servicio, muchas gracias.",
                "Buena atención por parte del personal.",
                "El servicio fue bueno, pero puede mejorar.",
                "Todo estuvo perfecto.",
                "Los procesos podrían ser más claros."
        };

        for (int i = 0; i < datos.length; i++) {

            List<Respuesta> respuestas = new ArrayList<>();

            LocalDate fecha = LocalDate.now();

            for (int j = 0; j < preguntas.length; j++) {

                Respuesta respuesta = new Respuesta(
                        preguntas[j],
                        datos[i][j],
                        fecha
                );

                respuestas.add(respuesta);
            }

            Encuesta encuesta = new Encuesta(
                    respuestas,
                    comentarios[i],
                    fecha
            );

            encuestas.add(encuesta);
        }
    }

    private void configurarTabla() {

        colPregunta.setCellValueFactory(
                new PropertyValueFactory<>("pregunta")
        );

        colUno.setCellValueFactory(
                new PropertyValueFactory<>("uno")
        );

        colDos.setCellValueFactory(
                new PropertyValueFactory<>("dos")
        );

        colTres.setCellValueFactory(
                new PropertyValueFactory<>("tres")
        );

        colCuatro.setCellValueFactory(
                new PropertyValueFactory<>("cuatro")
        );

        colCinco.setCellValueFactory(
                new PropertyValueFactory<>("cinco")
        );
    }

    private void llenarTabla() {

        List<ResultadoPregunta> resultados = new ArrayList<>();

        for (String pregunta : preguntas) {

            int uno = 0;
            int dos = 0;
            int tres = 0;
            int cuatro = 0;
            int cinco = 0;

            for (Encuesta encuesta : encuestas) {

                for (Respuesta respuesta : encuesta.getRespuestas()) {

                    if (respuesta.getPregunta().equals(pregunta)) {

                        switch (respuesta.getRespuesta()) {
                            case 1: uno++; break;
                            case 2: dos++; break;
                            case 3: tres++; break;
                            case 4: cuatro++; break;
                            case 5: cinco++; break;
                        }
                    }
                }
            }

            resultados.add(new ResultadoPregunta(pregunta, uno, dos, tres, cuatro, cinco));
        }

        tableView.setItems(FXCollections.observableArrayList(resultados));
    }

    private void crearGraficaPromedios() {

        grafica1.getData().clear();

        XYChart.Series<String, Number> serie = new XYChart.Series<>();

        serie.setName("Promedio");

        String[] nombres = {
                "Servicio",
                "Atención",
                "Recomendación",
                "Regreso",
                "Procesos"
        };

        for (int i = 0; i < preguntas.length; i++) {

            int suma = 0;
            int cantidad = 0;

            for (Encuesta encuesta : encuestas) {

                for (Respuesta respuesta : encuesta.getRespuestas()) {

                    if (respuesta.getPregunta().equals(preguntas[i])) {
                        suma += respuesta.getRespuesta();
                        cantidad++;
                    }
                }
            }

            double promedio = 0;

            if (cantidad > 0) {
                promedio = (double) suma / cantidad;
            }

            serie.getData().add(new XYChart.Data<>(nombres[i], promedio));

            System.out.println("Promedio de " + nombres[i] + ": " + String.format("%.2f", promedio));
        }

        grafica1.getData().add(serie);
        grafica1.setTitle("Promedio por pregunta");
        grafica1.setLegendVisible(false);

        ejeY1.setLabel("Calificación");
        ejeY1.setLowerBound(0);
        ejeY1.setUpperBound(5);
        ejeY1.setTickUnit(1);

        ejeX1.setLabel("Preguntas");
    }

    @FXML
    void seleccionarPregunta(MouseEvent event) {

        ResultadoPregunta seleccionada =
                tableView.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            return;
        }

        String preguntaSeleccionada = seleccionada.getPregunta();

        int[] cantidades = new int[5];

        for (Encuesta encuesta : encuestas) {

            for (Respuesta respuesta : encuesta.getRespuestas()) {

                if (respuesta.getPregunta().equals(preguntaSeleccionada)) {

                    int calificacion = respuesta.getRespuesta();

                    if (calificacion >= 1 && calificacion <= 5) {
                        cantidades[calificacion - 1]++;
                    }
                }
            }
        }

        grafica2.getData().clear();

        XYChart.Series<String, Number> serie = new XYChart.Series<>();

        serie.setName("Cantidad de respuestas");

        for (int i = 0; i < cantidades.length; i++) {

            serie.getData().add(new XYChart.Data<>(String.valueOf(i + 1), cantidades[i]));
        }

        grafica2.getData().add(serie);
        grafica2.setTitle("Distribución de respuestas");
        grafica2.setLegendVisible(false);

        ejeX2.setLabel("Calificación");
        ejeY2.setLabel("Cantidad de respuestas");
        ejeY2.setAutoRanging(true);
    }

    @FXML
    void seleccionarFecha(ActionEvent event) {

        if (consultarFecha.getValue() != null) {

            String fecha = consultarFecha.getValue().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            System.out.println("Fecha seleccionada: " + fecha);
        }
    }

    @FXML
    void consultarComentarios(ActionEvent event) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/galileo/resultados/resultados_comentarios.fxml"));

            Parent root = loader.load();
            ComentariosControlador controlador = loader.getController();
            controlador.setEncuestas(encuestas);

            Stage ventana = new Stage();

            ventana.setTitle("Comentarios de las encuestas");
            ventana.setScene(new Scene(root));
            ventana.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
