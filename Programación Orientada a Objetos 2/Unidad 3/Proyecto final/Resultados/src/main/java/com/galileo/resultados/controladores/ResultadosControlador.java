package com.galileo.resultados.controladores;

import com.galileo.resultados.Conexion;
import com.galileo.resultados.modelos.Encuesta;
import com.galileo.resultados.modelos.Respuesta;
import com.galileo.resultados.modelos.ResultadoPregunta;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ResultadosControlador {

    @FXML
    private Button botonComentarios;

    @FXML
    private TableColumn<ResultadoPregunta, String> colPregunta;

    @FXML
    private TableColumn<ResultadoPregunta, Integer> colUno, colDos,
            colTres, colCuatro, colCinco;

    @FXML
    private DatePicker consultarFecha;

    @FXML
    private BarChart<String, Number> grafica1, grafica2;

    @FXML
    private CategoryAxis ejeX1, ejeX2;

    @FXML
    private NumberAxis ejeY1, ejeY2;

    @FXML
    private TableView<ResultadoPregunta> tableView;

    private List<Encuesta> encuestas = new ArrayList<>();

    private String[] preguntas = {
            "¿Cómo fue el servicio que recibió el día de hoy?",
            "¿Cómo calificaría la actitud y atención de nuestros empleados?",
            "¿Qué tan probable es que nos recomiende a sus amigos y conocidos?",
            "1 siendo poco probable y 5 siendo muy probable ¿Qué probabilidad hay de que vuelva a usar nuestros servicios?",
            "1 siendo nada claro y 5 siendo muy claro ¿Qué tan claros fueron los procesos que realizó?"
    };

    @FXML
    public void initialize() {

        configurarTabla();

        consultarFecha.setValue(LocalDate.now());

        cargarEncuestasPorFecha(LocalDate.now());

        actualizarResultados();
    }

    // Configurar las columnas de la tabla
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

    // Consultar las encuestas guardadas para una fecha
    private void cargarEncuestasPorFecha(LocalDate fecha) {

        List<Encuesta> encuestasCargadas = new ArrayList<>();

        String sqlEncuestas =
                "SELECT id_encuesta, fecha FROM Encuesta WHERE fecha = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sqlEncuestas)) {

            sentencia.setString(1, fecha.toString());

            Map<Integer, LocalDate> idsEncuestas = new LinkedHashMap<>();

            try (ResultSet resultado = sentencia.executeQuery()) {

                while (resultado.next()) {

                    int id = resultado.getInt("id_encuesta");

                    LocalDate fechaEncuesta = LocalDate.parse(
                            resultado.getString("fecha")
                    );

                    idsEncuestas.put(id, fechaEncuesta);
                }
            }

            // Consultar las respuestas y comentarios de cada encuesta
            for (Map.Entry<Integer, LocalDate> entrada : idsEncuestas.entrySet()) {

                int idEncuesta = entrada.getKey();

                List<Respuesta> respuestas = new ArrayList<>();

                String sqlRespuestas =
                        "SELECT pregunta, respuesta FROM Respuesta " +
                                "WHERE id_encuesta = ? ORDER BY id_respuesta";

                try (PreparedStatement consultaRespuestas =
                             conexion.prepareStatement(sqlRespuestas)) {

                    consultaRespuestas.setInt(1, idEncuesta);

                    try (ResultSet resultado = consultaRespuestas.executeQuery()) {

                        while (resultado.next()) {

                            Respuesta respuesta = new Respuesta(
                                    resultado.getString("pregunta"),
                                    resultado.getInt("respuesta"),
                                    entrada.getValue()
                            );

                            respuestas.add(respuesta);
                        }
                    }
                }

                String comentario = null;

                String sqlComentario =
                        "SELECT comentario FROM Comentario " +
                                "WHERE id_encuesta = ? ORDER BY id_comentario LIMIT 1";

                try (PreparedStatement consultaComentario =
                             conexion.prepareStatement(sqlComentario)) {

                    consultaComentario.setInt(1, idEncuesta);

                    try (ResultSet resultado = consultaComentario.executeQuery()) {

                        if (resultado.next()) {
                            comentario = resultado.getString("comentario");
                        }
                    }
                }

                // Solo agregar encuestas que tengan las cinco respuestas
                if (respuestas.size() == 5) {

                    Encuesta encuesta = new Encuesta(
                            respuestas,
                            comentario,
                            entrada.getValue()
                    );

                    encuestasCargadas.add(encuesta);
                }
            }

            encuestas = encuestasCargadas;

        } catch (SQLException e) {

            mostrarAlerta(
                    Alert.AlertType.ERROR,
                    "Error de conexión",
                    "No fue posible consultar las encuestas.\n\n" + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // Actualizar tabla y gráficas
    private void actualizarResultados() {

        llenarTabla();

        crearGraficaPromedios();

        grafica2.getData().clear();
    }

    // Llenar la tabla con la distribución de respuestas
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

                    if (pregunta.equals(respuesta.getPregunta())) {

                        switch (respuesta.getRespuesta()) {

                            case 1:
                                uno++;
                                break;

                            case 2:
                                dos++;
                                break;

                            case 3:
                                tres++;
                                break;

                            case 4:
                                cuatro++;
                                break;

                            case 5:
                                cinco++;
                                break;
                        }
                    }
                }
            }

            resultados.add(
                    new ResultadoPregunta(
                            pregunta, uno, dos, tres, cuatro, cinco
                    )
            );
        }

        tableView.setItems(
                FXCollections.observableArrayList(resultados)
        );
    }

    // Crear gráfica de promedios
    private void crearGraficaPromedios() {

        grafica1.getData().clear();

        XYChart.Series<String, Number> serie = new XYChart.Series<>();

        serie.setName("Promedio");

        for (String pregunta : preguntas) {

            int suma = 0;
            int cantidad = 0;

            for (Encuesta encuesta : encuestas) {

                for (Respuesta respuesta : encuesta.getRespuestas()) {

                    if (pregunta.equals(respuesta.getPregunta())) {

                        suma += respuesta.getRespuesta();
                        cantidad++;
                    }
                }
            }

            if (cantidad > 0) {

                double promedio = (double) suma / cantidad;

                serie.getData().add(
                        new XYChart.Data<>(
                                "Pregunta " + (java.util.Arrays.asList(preguntas).indexOf(pregunta) + 1),
                                promedio
                        )
                );
            }
        }

        grafica1.setTitle("Promedio por pregunta");

        ejeY1.setLowerBound(0);
        ejeY1.setUpperBound(5);
        ejeY1.setTickUnit(1);

        grafica1.getData().add(serie);
    }

    // Mostrar distribución de respuestas de la pregunta seleccionada
    @FXML
    public void seleccionarPregunta(MouseEvent event) {

        ResultadoPregunta seleccionada =
                tableView.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            return;
        }

        int[] cantidades = new int[5];

        for (Encuesta encuesta : encuestas) {

            for (Respuesta respuesta : encuesta.getRespuestas()) {

                if (seleccionada.getPregunta().equals(respuesta.getPregunta())) {

                    int valor = respuesta.getRespuesta();

                    if (valor >= 1 && valor <= 5) {
                        cantidades[valor - 1]++;
                    }
                }
            }
        }

        grafica2.getData().clear();

        XYChart.Series<String, Number> serie = new XYChart.Series<>();

        serie.setName("Cantidad de respuestas");

        for (int i = 0; i < cantidades.length; i++) {

            serie.getData().add(
                    new XYChart.Data<>(
                            String.valueOf(i + 1),
                            cantidades[i]
                    )
            );
        }

        grafica2.setTitle("Distribución de respuestas");

        grafica2.getData().add(serie);
    }

    // Consultar la fecha seleccionada
    @FXML
    public void seleccionarFecha(ActionEvent event) {

        LocalDate fecha = consultarFecha.getValue();

        if (fecha == null) {

            mostrarAlerta(
                    Alert.AlertType.WARNING,
                    "Fecha no seleccionada",
                    "Seleccione una fecha para consultar los resultados."
            );

            return;
        }

        cargarEncuestasPorFecha(fecha);

        actualizarResultados();
    }

    // Abrir la ventana de comentarios
    @FXML
    public void consultarComentarios(ActionEvent event) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/galileo/resultados/resultados_comentarios.fxml"
                    )
            );

            Parent root = loader.load();

            ComentariosControlador controlador = loader.getController();

            controlador.setEncuestas(encuestas);

            Stage stage = new Stage();

            stage.setTitle("Comentarios de las encuestas");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {

            mostrarAlerta(
                    Alert.AlertType.ERROR,
                    "Error al abrir ventana",
                    "No fue posible abrir la ventana de comentarios."
            );

            e.printStackTrace();
        }
    }

    // Mostrar mensajes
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
