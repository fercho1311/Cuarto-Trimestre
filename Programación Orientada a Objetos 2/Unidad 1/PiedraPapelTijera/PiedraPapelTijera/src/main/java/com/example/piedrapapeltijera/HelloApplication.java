package com.example.piedrapapeltijera;

import com.example.piedrapapeltijera.models.Juego;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class HelloApplication extends Application {

    Stage jugador1;
    HelloController controlador1;
    Stage jugador2;
    HelloController controlador2;
    @Override
    public void start(Stage stage) throws IOException {



        //Creando escenario jugador 1
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1000,700);
        controlador1 = fxmlLoader.getController();
        controlador1.setMain(this);
        controlador1.jugador = 1;
        jugador1 = new Stage();
        jugador1.setTitle("Hello!");
        jugador1.setScene(scene);
        jugador1.show();

        //creando escenario jugador 2

        fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene2 = new Scene(fxmlLoader.load(), 1000,700);
        controlador2 = fxmlLoader.getController();
        controlador2.setMain(this);
        controlador2.jugador = 2;
        jugador2 = new Stage();
        jugador2.setTitle("Hello!");
        jugador2.setScene(scene2);
        jugador2.show();

    }



    public void enviarJugada(String jugada, int jugador){
        if(jugador == 1){
            controlador2.recibirJugada(jugada);
        }
        if(jugador == 2){
            controlador1.recibirJugada(jugada);
        }
    }
    public void recibirJugada(String jugada){

    }

    public void reiniciarJuego(){
        controlador1.nuevoJuego();
        controlador2.nuevoJuego();
    }

    public void cargarResultados(ArrayList<Juego> juegos){
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("results.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load(), 1000,700);
            ResultsController controller = fxmlLoader.getController();
            controller.obtenerJuegos(juegos);
            Stage escenarioResultados = new Stage();
            escenarioResultados.setTitle("Hello!");
            escenarioResultados.setScene(scene);
            escenarioResultados.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    public static void main(String[] args) {
        launch();
    }
}