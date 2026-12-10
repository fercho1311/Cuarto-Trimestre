package com.example.piedrapapeltijera.models;

public class Juego {

    int jugador;
    String seleccionOponente; // Resultado del juego (victoria, derrota, empate)
    String seleccionJugador; // Selección del jugador (piedra, papel, tijera)
    String resultado;

    public Juego(String resultado, String seleccion) {
        this.seleccionOponente = resultado;
        this.seleccionJugador = seleccion;
    }

    public Juego() {
    }

    public String getSeleccionOponente() {
        return seleccionOponente;
    }

    public void setSeleccionOponente(String seleccionOponente) {
        this.seleccionOponente = seleccionOponente;

    }

    public String getSeleccionJugador() {
        return seleccionJugador;
    }

    public void setSeleccionJugador(String seleccionJugador) {
        this.seleccionJugador = seleccionJugador;
    }

    private boolean juegoCompletado(){
        return this.seleccionJugador != null && this.seleccionOponente != null;
    }

    public String obtenerResultado(){
        resultado = "Aun no han jugado ambos judadores";
        if(juegoCompletado()){
            if(this.seleccionJugador.equals("papel")){
                if(this.seleccionOponente.equals("piedra")){
                    resultado ="Has ganado";
                }
            }
            if(this.seleccionJugador.equals("piedra")){
                if(this.seleccionOponente.equals("papel")){
                    resultado =  "Has perdido";
                }
            }
        }
        return resultado;
    }

    @Override
    public String toString() {
        return "Juego{" +
                "jugador=" + jugador +
                ", seleccionOponente='" + seleccionOponente + '\'' +
                ", seleccionJugador='" + seleccionJugador + '\'' +
                ", resultado='" + resultado + '\'' +
                '}';
    }
}
