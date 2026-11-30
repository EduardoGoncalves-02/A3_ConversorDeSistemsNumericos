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
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SecundaryController {

    @FXML
    private GridPane gridTabela;

    @FXML
    private ComboBox<String> cbOrigem;

    @FXML
    private ComboBox<String> cbDestino;

    @FXML
    private VBox conteudoMetodo;

    // =====================================================
    // INICIALIZAÇÃO
    // =====================================================

    @FXML
    public void initialize() {

        String[] bases = {
            "Decimal",
            "Binário",
            "Octal",
            "Hexadecimal"
        };

        cbOrigem.getItems().addAll(bases);
        cbDestino.getItems().addAll(bases);

        cbOrigem.setValue("Binário");
        cbDestino.setValue("Octal");

        criarTabela();

        cbOrigem.valueProperty().addListener(
            (observable, antigo, novo) -> atualizarGuia()
        );

        cbDestino.valueProperty().addListener(
            (observable, antigo, novo) -> atualizarGuia()
        );

        atualizarGuia();
    }

    // =====================================================
    // TABELA DE EQUIVALÊNCIA
    // =====================================================

    private void criarTabela() {

        String[] cabecalhos = {
            "Hexadecimal",
            "Octal",
            "Binário",
            "Decimal"
        };

        for (int coluna = 0; coluna < cabecalhos.length; coluna++) {

            Label label = criarCelula(
                cabecalhos[coluna],
                "#5B9BD5",
                true
            );

            gridTabela.add(label, coluna, 0);
        }

        for (int numero = 0; numero <= 15; numero++) {

            int linha = numero + 1;

            String hexadecimal =
                Integer.toHexString(numero).toUpperCase();

            String octal =
                Integer.toOctalString(numero);

            String binario =
                Integer.toBinaryString(numero);

            String decimal =
                String.valueOf(numero);

            String[] valores = {
                hexadecimal,
                octal,
                binario,
                decimal
            };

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
                "-fx-background-color: " + cor + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 11px;" +
                "-fx-border-color: #9DBBD4;" +
                "-fx-border-width: 0.5;"
            );

        } else {

            label.setStyle(
                "-fx-background-color: " + cor + ";" +
                "-fx-text-fill: #17263b;" +
                "-fx-font-size: 11px;" +
                "-fx-border-color: #9DBBD4;" +
                "-fx-border-width: 0.5;"
            );
        }

        return label;
    }

    // =====================================================
    // ATUALIZAÇÃO DO GUIA
    // =====================================================

    private void atualizarGuia() {

        String origem = cbOrigem.getValue();
        String destino = cbDestino.getValue();

        conteudoMetodo.getChildren().clear();

        if (origem == null || destino == null) {
            return;
        }

        if (origem.equals(destino)) {

            adicionarTitulo("Bases iguais");

            adicionarTexto(
                "Você selecionou a mesma base de origem e destino. " +
                "Nesse caso, o número permanece inalterado."
            );

            adicionarResultado(
                "Não é necessária conversão."
            );

            return;
        }

        String conversao = origem + "->" + destino;

        switch (conversao) {

            // =============================================
            // DECIMAL PARA OUTRAS BASES
            // =============================================

            case "Decimal->Binário":

                adicionarTitulo("Decimal para Binário");

                adicionarTexto(
                    "Divida o número sucessivamente por 2. " +
                    "Anote os restos e leia de baixo para cima."
                );

                adicionarExemplo(
                    "EXEMPLO: CONVERTER 13 PARA BINÁRIO",
                    "13 ÷ 2 = 6 | Resto: 1\n" +
                    "6 ÷ 2 = 3 | Resto: 0\n" +
                    "3 ÷ 2 = 1 | Resto: 1\n" +
                    "1 ÷ 2 = 0 | Resto: 1\n\n" +
                    "Leitura dos restos: 1101"
                );

                adicionarResultado("13₁₀ = 1101₂");

                break;

            case "Decimal->Octal":

                adicionarTitulo("Decimal para Octal");

                adicionarTexto(
                    "Divida o número decimal sucessivamente por 8. " +
                    "Anote os restos e faça a leitura de baixo para cima."
                );

                adicionarExemplo(
                    "EXEMPLO: CONVERTER 13 PARA OCTAL",
                    "13 ÷ 8 = 1 | Resto: 5\n" +
                    "1 ÷ 8 = 0 | Resto: 1\n\n" +
                    "Leitura dos restos: 15"
                );

                adicionarResultado("13₁₀ = 15₈");

                break;

            case "Decimal->Hexadecimal":

                adicionarTitulo("Decimal para Hexadecimal");

                adicionarTexto(
                    "Divida o número decimal sucessivamente por 16. " +
                    "Os restos de 10 até 15 são representados pelas " +
                    "letras A, B, C, D, E e F."
                );

                adicionarExemplo(
                    "EXEMPLO: CONVERTER 13 PARA HEXADECIMAL",
                    "13 ÷ 16 = 0 | Resto: 13\n\n" +
                    "13 em hexadecimal corresponde a D."
                );

                adicionarResultado("13₁₀ = D₁₆");

                adicionarTexto(
                    "A = 10 | B = 11 | C = 12\n" +
                    "D = 13 | E = 14 | F = 15"
                );

                break;

            // =============================================
            // OUTRAS BASES PARA DECIMAL
            // =============================================

            case "Binário->Decimal":

                adicionarTitulo("Binário para Decimal");

                adicionarTexto(
                    "Multiplique cada algarismo pela potência de 2 " +
                    "correspondente à sua posição. Comece pela direita, " +
                    "utilizando o expoente zero."
                );

                adicionarExemplo(
                    "EXEMPLO: CONVERTER 1101 PARA DECIMAL",
                    "(1 × 2³) + (1 × 2²) +\n" +
                    "(0 × 2¹) + (1 × 2⁰)\n\n" +
                    "8 + 4 + 0 + 1 = 13"
                );

                adicionarResultado("1101₂ = 13₁₀");

                break;

            case "Octal->Decimal":

                adicionarTitulo("Octal para Decimal");

                adicionarTexto(
                    "Multiplique cada algarismo pela potência de 8 " +
                    "correspondente à sua posição, começando da direita."
                );

                adicionarExemplo(
                    "EXEMPLO: CONVERTER 15 PARA DECIMAL",
                    "(1 × 8¹) + (5 × 8⁰)\n\n" +
                    "8 + 5 = 13"
                );

                adicionarResultado("15₈ = 13₁₀");

                break;

            case "Hexadecimal->Decimal":

                adicionarTitulo("Hexadecimal para Decimal");

                adicionarTexto(
                    "Multiplique cada algarismo pela potência de 16 " +
                    "correspondente à sua posição. " +
                    "Substitua as letras pelos seus valores decimais."
                );

                adicionarExemplo(
                    "EXEMPLO: CONVERTER D PARA DECIMAL",
                    "D = 13\n\n" +
                    "13 × 16⁰\n\n" +
                    "13 × 1 = 13"
                );

                adicionarResultado("D₁₆ = 13₁₀");

                adicionarTexto(
                    "A = 10 | B = 11 | C = 12\n" +
                    "D = 13 | E = 14 | F = 15"
                );

                break;

            // =============================================
            // BINÁRIO E OCTAL
            // =============================================

            case "Binário->Octal":

                adicionarTitulo("Binário para Octal");

                adicionarTexto(
                    "Separe os algarismos binários em grupos de três, " +
                    "começando pela direita. Se faltar algum algarismo " +
                    "no primeiro grupo, complete com zeros à esquerda."
                );

                adicionarExemplo(
                    "EXEMPLO: CONVERTER 1101 PARA OCTAL",
                    "Agrupamento: 001 | 101\n\n" +
                    "001 = 1\n" +
                    "101 = 5\n\n" +
                    "Resultado dos grupos: 15"
                );

                adicionarResultado("1101₂ = 15₈");

                break;

            case "Octal->Binário":

                adicionarTitulo("Octal para Binário");

                adicionarTexto(
                    "Cada algarismo octal deve ser substituído " +
                    "por seu equivalente binário de exatamente três bits."
                );

                adicionarExemplo(
                    "EXEMPLO: CONVERTER 15 PARA BINÁRIO",
                    "1 = 001\n" +
                    "5 = 101\n\n" +
                    "Juntando os grupos:\n" +
                    "001101\n\n" +
                    "Removendo os zeros iniciais: 1101"
                );

                adicionarResultado("15₈ = 1101₂");

                break;

            // =============================================
            // BINÁRIO E HEXADECIMAL
            // =============================================

            case "Binário->Hexadecimal":

                adicionarTitulo("Binário para Hexadecimal");

                adicionarTexto(
                    "Agrupe os algarismos binários de quatro em quatro, " +
                    "começando pela direita. Complete com zeros à esquerda, " +
                    "se necessário."
                );

                adicionarExemplo(
                    "EXEMPLO: CONVERTER 1101 PARA HEXADECIMAL",
                    "Agrupamento: 1101\n\n" +
                    "1101 em binário corresponde a 13 decimal.\n" +
                    "13 em hexadecimal corresponde a D."
                );

                adicionarResultado("1101₂ = D₁₆");

                break;

            case "Hexadecimal->Binário":

                adicionarTitulo("Hexadecimal para Binário");

                adicionarTexto(
                    "Cada algarismo hexadecimal deve ser substituído " +
                    "por seu equivalente binário de exatamente quatro bits."
                );

                adicionarExemplo(
                    "EXEMPLO: CONVERTER D PARA BINÁRIO",
                    "D = 13 em decimal\n" +
                    "13 em binário = 1101\n\n" +
                    "Cada algarismo hexadecimal ocupa 4 bits."
                );

                adicionarResultado("D₁₆ = 1101₂");

                break;

            // =============================================
            // OCTAL E HEXADECIMAL
            // =============================================

            case "Octal->Hexadecimal":

                adicionarTitulo("Octal para Hexadecimal");

                adicionarTexto(
                    "Converta primeiro o octal para binário. " +
                    "Depois, agrupe os bits de quatro em quatro " +
                    "para obter o hexadecimal."
                );

                adicionarExemplo(
                    "EXEMPLO: CONVERTER 15 PARA HEXADECIMAL",
                    "Primeira etapa: Octal para Binário\n\n" +
                    "1 = 001\n" +
                    "5 = 101\n\n" +
                    "Binário: 001101\n\n" +
                    "Segunda etapa: agrupar em quatro bits\n\n" +
                    "0000 | 1101\n\n" +
                    "0000 = 0\n" +
                    "1101 = D"
                );

                adicionarResultado("15₈ = D₁₆");

                break;

            case "Hexadecimal->Octal":

                adicionarTitulo("Hexadecimal para Octal");

                adicionarTexto(
                    "Primeiro converta o hexadecimal para binário. " +
                    "Depois, agrupe os bits de três em três, " +
                    "começando pela direita."
                );

                adicionarExemplo(
                    "EXEMPLO: CONVERTER D PARA OCTAL",
                    "Primeira etapa: Hexadecimal para Binário\n\n" +
                    "D = 1101\n\n" +
                    "Segunda etapa: agrupar em três bits\n\n" +
                    "001 | 101\n\n" +
                    "001 = 1\n" +
                    "101 = 5"
                );

                adicionarResultado("D₁₆ = 15₈");

                break;

            default:

                adicionarTitulo("Conversão não encontrada");

                adicionarTexto(
                    "Não foi possível identificar o método selecionado."
                );

                break;
        }
    }

    // =====================================================
    // ELEMENTOS VISUAIS
    // =====================================================

    private void adicionarTitulo(String texto) {

        Label label = new Label(texto);

        label.setWrapText(true);

        label.setStyle(
            "-fx-text-fill: #72d6c9;" +
            "-fx-font-size: 15px;" +
            "-fx-font-weight: bold;"
        );

        conteudoMetodo.getChildren().add(label);
    }

    private void adicionarTexto(String texto) {

        Label label = new Label(texto);

        label.setWrapText(true);
        label.setMaxWidth(Double.MAX_VALUE);

        label.setStyle(
            "-fx-text-fill: #d5deea;" +
            "-fx-font-size: 12px;"
        );

        conteudoMetodo.getChildren().add(label);
    }

    private void adicionarExemplo(
            String titulo,
            String passos) {

        Label labelTitulo = new Label(titulo);

        labelTitulo.setWrapText(true);

        labelTitulo.setStyle(
            "-fx-text-fill: #72d6c9;" +
            "-fx-font-size: 11px;" +
            "-fx-font-weight: bold;"
        );

        Label labelPassos = new Label(passos);

        labelPassos.setWrapText(true);

        labelPassos.setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-family: monospace;" +
            "-fx-font-size: 12px;" +
            "-fx-background-color: #25364e;" +
            "-fx-background-radius: 7;" +
            "-fx-padding: 12;"
        );

        conteudoMetodo.getChildren().addAll(
            labelTitulo,
            labelPassos
        );
    }

    private void adicionarResultado(String resultado) {

        Label label = new Label("Resultado: " + resultado);

        label.setWrapText(true);

        label.setStyle(
            "-fx-text-fill: #72d6c9;" +
            "-fx-font-size: 16px;" +
            "-fx-font-weight: bold;"
        );

        conteudoMetodo.getChildren().add(label);
    }

    // =====================================================
    // VOLTAR PARA A TELA PRINCIPAL
    // =====================================================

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