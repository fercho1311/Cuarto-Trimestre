package com.example.piedrapapeltijera;

import com.example.piedrapapeltijera.models.Juego;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.ArrayList;

public class HelloController {

    public int jugador; //id de jugador
    public Juego juegoActual;
    @FXML
    private Button botonPapel;

    @FXML
    private Button botonPiedra;

    @FXML
    private Button botonTijera;

    @FXML
    private ImageView imagenOponente;

    @FXML
    private ImageView imagenPapel;

    @FXML
    private ImageView imagenPiedra;

    @FXML
    private ImageView imagenTijera;

    @FXML
    private Label resultado;

    HelloApplication main;

    public void setMain(HelloApplication app){
        this.main = app;
    }
    @FXML
    private Button guardar;

    @FXML
    private Button resultados;

    @FXML
    void cargarResultados(ActionEvent event) {
        this.main.cargarResultados(juegos);
    }

    @FXML
    void guardarResultado(ActionEvent event) {
        this.main.reiniciarJuego();
    }

    public void mostrarJugadaOponente(){
        String jugadaOponente = juegoActual.getSeleccionOponente();
        if(jugadaOponente == null){
            return;
        }
        if(jugadaOponente.equals("piedra")){
            imagenOponente.setImage(new Image(getClass().getResource("images/piedra.png").toString()));
        } else if (jugadaOponente.equals("papel")) {
            imagenOponente.setImage(new Image(getClass().getResource("images/papel.png").toString()));
        }else {
            imagenOponente.setImage(new Image(getClass().getResource("images/tijera.png").toString()));
        }
        resultado.setText(juegoActual.obtenerResultado());
    }
    public void recibirJugada(String jugadaOponente){

        juegoActual.setSeleccionOponente(jugadaOponente);
        if(juegoActual.getSeleccionJugador() != null){
            mostrarJugadaOponente();
        }
        System.out.println(jugador +" recibio "+jugadaOponente);
        System.out.println(jugador+" : "+juegoActual.obtenerResultado());
    }

    @FXML
    void seleccionarPapel(ActionEvent event) {

        System.out.println(jugador+" Seleccionó papel");
        juegoActual.setSeleccionJugador("papel");
        main.enviarJugada("papel",jugador);
        System.out.println(jugador+" : "+juegoActual.obtenerResultado());
        if(juegoActual.getSeleccionOponente() != null){
            mostrarJugadaOponente();
        }
    }

    @FXML
    void seleccionarPiedra(ActionEvent event) {

        juegoActual.setSeleccionJugador("piedra");
        main.enviarJugada("piedra",jugador);
        System.out.println(jugador+" : "+juegoActual.obtenerResultado());
        if(juegoActual.getSeleccionOponente() != null){
            mostrarJugadaOponente();
        }
    }

    @FXML
    void seleccionarTijera(ActionEvent event) {

        juegoActual.setSeleccionJugador("tijera");
        main.enviarJugada("tijera",jugador);
        System.out.println(jugador+" : "+juegoActual.obtenerResultado());
        if(juegoActual.getSeleccionOponente() != null){
            mostrarJugadaOponente();
        }
    }

    ArrayList<Juego> juegos = new ArrayList<>();
    void nuevoJuego(){
        imagenOponente.setImage(new Image(getClass().getResource("images/pregunta.png").toString()));
        juegos.add(juegoActual);
        juegoActual = new Juego();
        resultado.setText("Espeerando a ambos jugadores");
        System.out.println(jugador + ": "+juegos);
    }

    @FXML
    public void initialize(){
        juegoActual = new Juego();
        //imagenOponente.setImage(new Image(getClass().getResource("images/papel.png").toString()));
    }

}
