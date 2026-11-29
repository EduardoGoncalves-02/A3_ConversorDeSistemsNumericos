/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.unisul.conversor;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class SecundaryController {

    @FXML
    private GridPane gridTabela;

    // Inicializa a tabela automaticamente
    @FXML
    public void initialize() {

        String[] cabecalhos = {
            "Hexadecimal",
            "Octal",
            "Binário",
            "Decimal"
        };

        // Criação do cabeçalho
        for (int coluna = 0; coluna < cabecalhos.length; coluna++) {

            Label label = criarCelula(
                    cabecalhos[coluna],
                    "#5B9BD5",
                    true
            );

            gridTabela.add(label, coluna, 0);
        }

        // Preenchimento dos números de 0 até 15
        for (int numero = 0; numero <= 15; numero++) {

            int linha = numero + 1;

            String hexadecimal
                    = Integer.toHexString(numero).toUpperCase();

            String octal
                    = Integer.toOctalString(numero);

            String binario
                    = Integer.toBinaryString(numero);

            String decimal
                    = String.valueOf(numero);

            String[] valores = {
                hexadecimal,
                octal,
                binario,
                decimal
            };

            // Alternância de cores
            String cor = (numero % 2 == 0)
                    ? "#DCE6F1"
                    : "#FFFFFF";

            for (int coluna = 0; coluna < valores.length; coluna++) {

                Label label = criarCelula(
                        valores[coluna],
                        cor,
                        false
                );

                gridTabela.add(label, coluna, linha);
            }
        }
    }

    // Cria as células da tabela
    private Label criarCelula(
            String texto,
            String cor,
            boolean cabecalho) {

        Label label = new Label(texto);

        label.setMaxWidth(Double.MAX_VALUE);
        label.setMinHeight(23);
        label.setPrefHeight(23);

        label.setAlignment(Pos.CENTER);

        if (cabecalho) {

            label.setStyle(
                    "-fx-background-color: " + cor + ";"
                    + "-fx-text-fill: white;"
                    + "-fx-font-weight: bold;"
                    + "-fx-font-size: 11px;"
                    + "-fx-border-color: #9DBBD4;"
                    + "-fx-border-width: 0.5;"
            );

        } else {

            label.setStyle(
                    "-fx-background-color: " + cor + ";"
                    + "-fx-text-fill: #17263b;"
                    + "-fx-font-size: 11px;"
                    + "-fx-border-color: #9DBBD4;"
                    + "-fx-border-width: 0.5;"
            );
        }

        return label;
    }

    // Retorna para a tela principal
    @FXML
    private void voltarTelaPrincipal(ActionEvent event) {

        try {

            Stage janela = (Stage) ((javafx.scene.Node) event.getSource())
                    .getScene().getWindow();

            FXMLLoader loader = new FXMLLoader(
                    App.class.getResource("primary.fxml")
            );

            Parent root = loader.load();

            janela.getScene().setRoot(root);

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}
