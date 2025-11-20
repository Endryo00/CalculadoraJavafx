package com.example.calculadorajavafx;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField txtNum1;

    @FXML
    private TextField txtNum2;

    @FXML
    private Label lblResultado;

    @FXML
    protected void somar() {
        double n1 = Double.parseDouble(txtNum1.getText());
        double n2 = Double.parseDouble(txtNum2.getText());
        lblResultado.setText("Resultado: " + (n1 + n2));
    }

    @FXML
    protected void subtrair() {
        double n1 = Double.parseDouble(txtNum1.getText());
        double n2 = Double.parseDouble(txtNum2.getText());
        lblResultado.setText("Resultado: " + (n1 - n2));
    }

    @FXML
    protected void multiplicar() {
        double n1 = Double.parseDouble(txtNum1.getText());
        double n2 = Double.parseDouble(txtNum2.getText());
        lblResultado.setText("Resultado: " + (n1 * n2));
    }

    @FXML
    protected void dividir() {
        double n1 = Double.parseDouble(txtNum1.getText());
        double n2 = Double.parseDouble(txtNum2.getText());

        if (n2 == 0) {
            lblResultado.setText("Erro: divisão por zero!");
        } else {
            lblResultado.setText("Resultado: " + (n1 / n2));
        }
    }
}
