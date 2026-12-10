package com.galileo.resultados;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ResultadosApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(ResultadosApplication.class.getResource("resultados.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1200, 760);
        stage.setTitle("Resultados de la encuesta");
        stage.setScene(scene);
        stage.show();
    }
}
