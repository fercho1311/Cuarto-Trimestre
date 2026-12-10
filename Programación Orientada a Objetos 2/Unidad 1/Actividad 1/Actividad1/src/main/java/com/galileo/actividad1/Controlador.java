
package com.galileo.actividad1;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controlador {

    @FXML
    private TextField valor1;

    @FXML
    private TextField valor2;

    @FXML
    private ComboBox<String> combOperacion;

    @FXML
    private Label resultado;

    @FXML
    private void initialize() {
        combOperacion.getItems().addAll("Suma", "Resta", "Multiplicacion", "Division");
    }

    @FXML
    private void calcular() {

        if (combOperacion.getValue() == null) {
            resultado.setText("Por favor, seleccione una operacion");
            return;
        }

        try {
            double numero1 = Double.parseDouble(valor1.getText().trim());
            double numero2 = Double.parseDouble(valor2.getText().trim());

            double respuesta = 0;

            switch (combOperacion.getValue()) {

                case "Suma":
                    respuesta = numero1 + numero2;
                    break;

                case "Resta":
                    respuesta = numero1 - numero2;
                    break;

                case "Multiplicacion":
                    respuesta = numero1 * numero2;
                    break;

                case "Division":

                    if (numero2 == 0) {
                        resultado.setText("No se puede realizar division entre 0");
                        return;
                    }
                    respuesta = numero1 / numero2;
                    break;
            }

            String resultadoFinal;

            if (respuesta % 1 == 0) {
                resultadoFinal = String.format("%.0f", respuesta);
            } else {
                resultadoFinal = String.format("%.2f", respuesta);
            }

            resultado.setText("Resultado: " + resultadoFinal);

        } catch (NumberFormatException e) {

            resultado.setText("Por favor, ingrese numeros validos");
        }
    }
}
