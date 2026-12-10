
package com.galileo.resultados.controladores;

import com.galileo.resultados.modelos.Encuesta;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;

import java.util.List;

public class ComentariosControlador {

    @FXML
    private TextArea detalleComentario;

    @FXML
    private ListView<String> listaComentarios;

    public void setEncuestas(List<Encuesta> encuestas) {

        listaComentarios.setItems(
                FXCollections.observableArrayList()
        );

        for (Encuesta encuesta : encuestas) {

            String comentario = encuesta.getComentario();

            if (comentario != null && !comentario.trim().isEmpty()) {
                listaComentarios.getItems().add(comentario);
            }
        }

        // Mostrar el comentario seleccionado
        listaComentarios.getSelectionModel().selectedItemProperty().addListener((observable, anterior, seleccionado) -> {

                    if (seleccionado != null) {
                        detalleComentario.setText(seleccionado);
                    }
                });
    }
}
