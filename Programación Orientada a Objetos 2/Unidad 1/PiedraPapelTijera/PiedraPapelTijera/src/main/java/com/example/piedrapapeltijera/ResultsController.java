package com.example.piedrapapeltijera;

import com.example.piedrapapeltijera.models.Juego;
import com.example.piedrapapeltijera.models.Resultados;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.Callback;

import java.util.ArrayList;

public class ResultsController {

    @FXML
    private TableView<Resultados> tablaResults;
    @FXML
    private TableColumn<Resultados, String> colEmpates;

    @FXML
    private TableColumn<Resultados, Integer> colGanados;

    @FXML
    private TableColumn<Resultados, String> colOpcion;

    @FXML
    private TableColumn<Resultados, Integer> colPerdidos;

    @FXML
    private TableColumn<Resultados, String> colPorcent;

    @FXML
    private PieChart pieOpcion;

    @FXML
    private PieChart pieResultados;

    ArrayList<Juego> juegos = new ArrayList<>();
    ArrayList<Resultados> resultados = new ArrayList<>();

    int piedras = 0;
    int papeles = 0;
    int tijeras = 0;
    int totalGanados = 0;
    int totalPerdidos = 0;

    public void obtenerJuegos(ArrayList<Juego> juegosActuales){
        this.juegos = juegosActuales;
        Resultados rPiedra = new Resultados();
        rPiedra.setOpcion("piedra");
        Resultados rPapel = new Resultados();
        rPapel.setOpcion("papel");
        Resultados rTijera = new Resultados();
        rTijera.setOpcion("tijera");



        for(Juego j: juegos){
            if(j.getSeleccionJugador().equals("piedra")){
                piedras++;
                if(j.getSeleccionOponente().equals("papel")){
                    int perdidos = rPiedra.getPerdidos() + 1;
                    rPiedra.setPerdidos(perdidos);
                    totalPerdidos++;
                }
            }
            if(j.getSeleccionJugador().equals("papel")){
                papeles++;
                if(j.getSeleccionOponente().equals("piedra")){
                    int ganados = rPapel.getGanados() + 1;
                    rPapel.setGanados(ganados);
                    totalGanados++;
                }
            }
        }

        resultados.add(rPiedra);
        resultados.add(rPapel);
        resultados.add(rTijera);

        System.out.println(resultados);

        colOpcion.setCellValueFactory(new PropertyValueFactory<>("opcion"));
        colGanados.setCellValueFactory(new PropertyValueFactory<>("ganados"));
        colPerdidos.setCellValueFactory(new PropertyValueFactory<>("perdidos"));
        colEmpates.setCellValueFactory(new PropertyValueFactory<>("empates"));

        colPorcent.setCellValueFactory(juego -> {
            double total = juego.getValue().getEmpates() + juego.getValue().getGanados() + juego.getValue().getPerdidos();
            total = total == 0? 1:total;
            return new SimpleStringProperty(
                String.format("%.2f %%", juego.getValue().getGanados()*100.00/total)
            );
        });

        tablaResults.getItems().addAll(resultados);
        pieOpcion.getData().add(new PieChart.Data("Piedra",piedras));
        pieOpcion.getData().add(new PieChart.Data("Papel",papeles));
        pieOpcion.getData().add(new PieChart.Data("Tijera",tijeras));

        pieResultados.getData().add(new PieChart.Data("Ganados",totalGanados));
        pieResultados.getData().add(new PieChart.Data("Perdidos", totalPerdidos));

    }

    @FXML
    public void initialize(){
        System.out.println(resultados);
    }
}
