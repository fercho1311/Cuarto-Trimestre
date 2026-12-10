package com.example.piedrapapeltijera.models;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Resultados {

    SimpleStringProperty opcion;
    SimpleIntegerProperty ganados;
    SimpleIntegerProperty perdidos;
    SimpleIntegerProperty empates;

    SimpleIntegerProperty total;
    public Resultados() {
        this.opcion = new SimpleStringProperty();
        this.ganados = new SimpleIntegerProperty();
        this.perdidos = new SimpleIntegerProperty();
        this.empates = new SimpleIntegerProperty();
        this.total = new SimpleIntegerProperty();
    }

    public String getOpcion() {
        return opcion.get();
    }

    public SimpleStringProperty opcionProperty() {
        return opcion;
    }

    public void setOpcion(String opcion) {
        this.opcion.set(opcion);
    }

    public int getGanados() {
        return ganados.get();
    }

    public SimpleIntegerProperty ganadosProperty() {
        return ganados;
    }

    public void setGanados(int ganados) {
        this.ganados.set(ganados);
    }

    public int getPerdidos() {
        return perdidos.get();
    }

    public SimpleIntegerProperty perdidosProperty() {
        return perdidos;
    }

    public void setPerdidos(int perdidos) {
        this.perdidos.set(perdidos);
    }

    public int getEmpates() {
        return empates.get();
    }

    public SimpleIntegerProperty empatesProperty() {
        return empates;
    }

    public void setEmpates(int empates) {
        this.empates.set(empates);
    }

    @Override
    public String toString() {
        return "Resultados{" +
                "opcion=" + opcion.get() +
                ", ganados=" + ganados.get() +
                ", perdidos=" + perdidos.get() +
                ", empates=" + empates.get() +
                '}';
    }


}
