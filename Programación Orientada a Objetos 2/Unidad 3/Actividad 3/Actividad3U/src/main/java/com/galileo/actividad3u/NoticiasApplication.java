package com.galileo.actividad3u;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class NoticiasApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                NoticiasApplication.class.getResource("noticias.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load(), 950, 600);

        stage.setTitle("Aplicación de Noticias");
        stage.setScene(scene);
        stage.show();
    }
}