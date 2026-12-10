package com.galileo.actividad3u.controladores;

import com.galileo.actividad3u.Conexion;
import com.galileo.actividad3u.modelos.Noticia;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class NoticiasControlador {

    @FXML
    private ListView<Noticia> listaNoticias;

    @FXML
    private Label tituloNoticia;

    @FXML
    private Label autorNoticia;

    @FXML
    private Label fechaNoticia;

    @FXML
    private Label temaNoticia;

    @FXML
    private TextArea contenidoNoticia;

    @FXML
    private Button botonFavorito;

    @FXML
    private Button botonMostrarFavoritos;

    private ObservableList<Noticia> noticias;
    private boolean mostrandoFavoritos = false;

    @FXML
    public void initialize() {

        noticias = FXCollections.observableArrayList();

        listaNoticias.setCellFactory(listView -> new ListCell<>() {
            @Override
            protected void updateItem(Noticia noticia, boolean vacio) {
                super.updateItem(noticia, vacio);

                if (vacio || noticia == null) {
                    setText(null);
                } else {
                    setText(noticia.getTitulo());
                }
            }
        });

        listaNoticias.getSelectionModel().selectedItemProperty()
                .addListener((observable, anterior, seleccionada) -> {
                    mostrarDetalle(seleccionada);
                });

        cargarNoticias(false);
    }

    private void cargarNoticias(boolean favoritos) {

        noticias.clear();

        String sql;

        if (favoritos) {
            sql = """
                    SELECT n.*
                    FROM Noticia n
                    INNER JOIN Favorito f
                    ON n.idNoticia = f.idNoticia
                    ORDER BY n.fecha DESC
                    """;
        } else {
            sql = """
                    SELECT *
                    FROM Noticia
                    ORDER BY fecha DESC
                    """;
        }

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                int id = resultado.getInt("idNoticia");
                String titulo = resultado.getString("titulo");
                String autor = resultado.getString("autor");
                LocalDate fecha = LocalDate.parse(
                        resultado.getString("fecha")
                );
                String tema = resultado.getString("tema");
                String contenido = resultado.getString("contenido");

                Noticia noticia = new Noticia(
                        id, titulo, autor, fecha, tema, contenido
                );

                noticias.add(noticia);
            }

            listaNoticias.setItems(noticias);

            limpiarDetalle();

        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de conexión", "No se pudieron cargar las noticias.", e.getMessage());
        }
    }

    private void mostrarDetalle(Noticia noticia) {

        if (noticia == null) {
            limpiarDetalle();
            return;
        }

        tituloNoticia.setText(noticia.getTitulo());
        autorNoticia.setText(noticia.getAutor());

        fechaNoticia.setText(noticia.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        );

        temaNoticia.setText(noticia.getTema());
        contenidoNoticia.setText(noticia.getContenido());

        botonFavorito.setDisable(esFavorito(noticia.getIdNoticia()));
    }

    private void limpiarDetalle() {

        tituloNoticia.setText("Selecciona una noticia de la lista");
        autorNoticia.setText("-");
        fechaNoticia.setText("-");
        temaNoticia.setText("-");
        contenidoNoticia.clear();

        botonFavorito.setDisable(true);
    }

    private boolean esFavorito(int idNoticia) {

        String sql = """
                SELECT idFavorito
                FROM Favorito
                WHERE idNoticia = ?
                """;

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idNoticia);

            try (ResultSet resultado = sentencia.executeQuery()) {
                return resultado.next();
            }

        } catch (SQLException e) {

            mostrarAlerta(
                    Alert.AlertType.ERROR,
                    "Error",
                    "No se pudo comprobar si la noticia es favorita.",
                    e.getMessage()
            );

            return true;
        }
    }

    @FXML
    private void marcarFavorito() {

        Noticia seleccionada = listaNoticias.getSelectionModel()
                .getSelectedItem();

        if (seleccionada == null) {
            return;
        }

        String sql = """
                INSERT OR IGNORE INTO Favorito (idNoticia)
                VALUES (?)
                """;

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, seleccionada.getIdNoticia());
            sentencia.executeUpdate();

            botonFavorito.setDisable(true);

            mostrarAlerta(Alert.AlertType.INFORMATION, "Favorito guardado", "La noticia se marcó como favorita.", seleccionada.getTitulo());

        } catch (SQLException e) {

            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo guardar el favorito.", e.getMessage());
        }
    }

    @FXML
    private void mostrarFavoritos() {

        mostrandoFavoritos = !mostrandoFavoritos;

        if (mostrandoFavoritos) {
            botonMostrarFavoritos.setText("Mostrar Todo");
        } else {
            botonMostrarFavoritos.setText("Mostrar Favoritos");
        }

        cargarNoticias(mostrandoFavoritos);
    }

    private void mostrarAlerta(
            Alert.AlertType tipo,
            String titulo,
            String encabezado,
            String contenido) {

        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(encabezado);
        alerta.setContentText(contenido);
        alerta.showAndWait();
    }
}
