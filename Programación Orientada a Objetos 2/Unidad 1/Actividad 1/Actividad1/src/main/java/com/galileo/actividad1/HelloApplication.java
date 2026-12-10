
package com.galileo.actividad1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("calculadora.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 600, 220);

        stage.setTitle("Calculadora");
        stage.setScene(scene);
        stage.show();
    }
}
