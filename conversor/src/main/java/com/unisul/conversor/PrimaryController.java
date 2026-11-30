package com.unisul.conversor;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import java.io.IOException;
import javafx.animation.PauseTransition;
import javafx.scene.control.PopupControl;
import javafx.stage.Popup;
import javafx.util.Duration;
import javafx.event.ActionEvent;
import javafx.geometry.Bounds;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;

public class PrimaryController {

    @FXML
    private void onAbrirSegundaPagina() {
        try {
            App.setRoot("secondary");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private TextField txtDecimal;
    @FXML
    private TextField txtBinario;
    @FXML
    private TextField txtOctal;
    @FXML
    private TextField txtHexadecimal;
    @FXML
    private ListView<HistoricoConversao> listaHistorico;
    @FXML
    private Label lblStatusHistorico;
    private Popup popupCopiado;

    private final ConversorService service = new ConversorService();

    private final ObservableList<HistoricoConversao> historico
            = FXCollections.observableArrayList();

    private static final int LIMITE_HISTORICO = 30;

    private boolean atualizando = false;

    // Temporizador para evitar registros a cada caractere digitado
    private PauseTransition atrasoHistorico;

    private String ultimaOrigem;
    private String ultimaEntrada;
    private String[] ultimosValores;

    @FXML
    public void initialize() {

        listaHistorico.setItems(historico);

        // Inicializa o temporizador do histórico
        atrasoHistorico = new PauseTransition(Duration.millis(700));

        atrasoHistorico.setOnFinished(event -> {

            if (ultimaOrigem != null
                    && ultimaEntrada != null
                    && ultimosValores != null) {

                registrarSeValida(
                        ultimaOrigem,
                        ultimaEntrada,
                        ultimosValores
                );
            }

            ultimaOrigem = null;
            ultimaEntrada = null;
            ultimosValores = null;
        });

        // Conversão a partir do campo decimal
        txtDecimal.textProperty().addListener((obs, oldValue, newValue) -> {

            if (atualizando) {
                return;
            }

            atualizando = true;

            try {
                if (newValue == null || newValue.isEmpty()) {
                    cancelarHistoricoPendente();
                    limparTodos();
                } else {
                    String[] r = service.converterDeDecimal(newValue.trim());

                    if (r != null && r.length >= 3) {

                        txtBinario.setText(r[0]);
                        txtOctal.setText(r[1]);
                        txtHexadecimal.setText(r[2]);

                        agendarHistorico(
                                "Decimal",
                                newValue.trim(),
                                new String[]{
                                    newValue.trim(), r[0], r[1], r[2]
                                }
                        );
                    } else {
                        cancelarHistoricoPendente();
                    }
                }
            } finally {
                atualizando = false;
            }
        });

        // Conversão a partir do campo binário
        txtBinario.textProperty().addListener((obs, oldValue, newValue) -> {

            if (atualizando) {
                return;
            }

            atualizando = true;

            try {
                if (newValue == null || newValue.isEmpty()) {
                    cancelarHistoricoPendente();
                    limparTodos();
                } else {
                    String[] r = service.converterDeBinario(newValue.trim());

                    if (r != null && r.length >= 3) {

                        txtDecimal.setText(r[0]);
                        txtOctal.setText(r[1]);
                        txtHexadecimal.setText(r[2]);

                        agendarHistorico(
                                "Binário",
                                newValue.trim(),
                                new String[]{
                                    r[0], newValue.trim(), r[1], r[2]
                                }
                        );
                    } else {
                        cancelarHistoricoPendente();
                    }
                }
            } finally {
                atualizando = false;
            }
        });

        // Conversão a partir do campo octal
        txtOctal.textProperty().addListener((obs, oldValue, newValue) -> {

            if (atualizando) {
                return;
            }

            atualizando = true;

            try {
                if (newValue == null || newValue.isEmpty()) {
                    cancelarHistoricoPendente();
                    limparTodos();
                } else {
                    String[] r = service.converterDeOctal(newValue.trim());

                    if (r != null && r.length >= 3) {

                        txtDecimal.setText(r[0]);
                        txtBinario.setText(r[1]);
                        txtHexadecimal.setText(r[2]);

                        agendarHistorico(
                                "Octal",
                                newValue.trim(),
                                new String[]{
                                    r[0], r[1], newValue.trim(), r[2]
                                }
                        );
                    } else {
                        cancelarHistoricoPendente();
                    }
                }
            } finally {
                atualizando = false;
            }
        });

        // Conversão a partir do campo hexadecimal
        txtHexadecimal.textProperty().addListener((obs, oldValue, newValue) -> {

            if (atualizando) {
                return;
            }

            atualizando = true;

            try {
                if (newValue == null || newValue.isEmpty()) {
                    cancelarHistoricoPendente();
                    limparTodos();
                } else {
                    String[] r = service.converterDeHexadecimal(newValue.trim());

                    if (r != null && r.length >= 3) {

                        txtDecimal.setText(r[0]);
                        txtBinario.setText(r[1]);
                        txtOctal.setText(r[2]);

                        agendarHistorico(
                                "Hexadecimal",
                                newValue.trim(),
                                new String[]{
                                    r[0], r[1], r[2], newValue.trim()
                                }
                        );
                    } else {
                        cancelarHistoricoPendente();
                    }
                }
            } finally {
                atualizando = false;
            }
        });
    }

    // Agenda o registro da conversão após o usuário parar de digitar
    private void agendarHistorico(
            String origem,
            String entrada,
            String[] valores) {

        ultimaOrigem = origem;
        ultimaEntrada = entrada;
        ultimosValores = valores.clone();

        atrasoHistorico.stop();
        atrasoHistorico.playFromStart();
    }

    // Cancela um registro que ainda não foi realizado
    private void cancelarHistoricoPendente() {

        if (atrasoHistorico != null) {
            atrasoHistorico.stop();
        }

        ultimaOrigem = null;
        ultimaEntrada = null;
        ultimosValores = null;
    }

    // Registra somente resultados válidos
    private void registrarSeValida(
            String origem,
            String entrada,
            String[] valores) {

        if (!validoNaBase(valores[0], 10)
                || !validoNaBase(valores[1], 2)
                || !validoNaBase(valores[2], 8)
                || !validoNaBase(valores[3], 16)) {

            return;
        }

        HistoricoConversao novo = new HistoricoConversao(
                origem,
                entrada,
                valores[0],
                valores[1],
                valores[2],
                valores[3]
        );

        // Evita duplicar o último resultado
        if (!historico.isEmpty()
                && historico.get(0).mesmoResultado(novo)) {

            return;
        }

        // Adiciona o novo registro no início da lista
        historico.add(0, novo);

        // Mantém somente as 30 conversões mais recentes
        if (historico.size() > LIMITE_HISTORICO) {

            historico.remove(
                    LIMITE_HISTORICO,
                    historico.size()
            );
        }

        lblStatusHistorico.setText(
                historico.size() + " conversão(ões) registradas"
        );
    }

    // Verifica se os caracteres pertencem à base informada
    private boolean validoNaBase(String valor, int base) {

        if (valor == null || valor.isEmpty()) {
            return false;
        }

        String caracteres = "0123456789ABCDEF";
        String v = valor.toUpperCase();

        for (int i = 0; i < v.length(); i++) {

            int digito = caracteres.indexOf(v.charAt(i));

            if (digito < 0 || digito >= base) {
                return false;
            }
        }

        return true;
    }

    // Limpa os quatro campos de conversão
    @FXML
    private void onRestabelecer() {

        atualizando = true;

        try {
            cancelarHistoricoPendente();
            limparTodos();
        } finally {
            atualizando = false;
        }
    }

    // Limpa o histórico
    @FXML
    private void onLimparHistorico() {

        historico.clear();

        lblStatusHistorico.setText(
                "Nenhuma conversão registrada"
        );
    }

    // Reutiliza uma conversão selecionada no histórico
    @FXML
    private void onReutilizarHistorico() {

        HistoricoConversao selecionada
                = listaHistorico.getSelectionModel().getSelectedItem();

        if (selecionada == null) {

            lblStatusHistorico.setText(
                    "Selecione uma conversão primeiro"
            );

            return;
        }

        cancelarHistoricoPendente();

        atualizando = true;

        try {
            limparTodos();

            switch (selecionada.getOrigem()) {

                case "Decimal":
                    txtDecimal.setText(selecionada.getEntrada());
                    break;

                case "Binário":
                    txtBinario.setText(selecionada.getEntrada());
                    break;

                case "Octal":
                    txtOctal.setText(selecionada.getEntrada());
                    break;

                case "Hexadecimal":
                    txtHexadecimal.setText(selecionada.getEntrada());
                    break;

                default:
                    break;
            }

            recalcularSelecionado(selecionada);

        } finally {
            atualizando = false;
        }
    }

    // Refaz a conversão do item selecionado
    private void recalcularSelecionado(HistoricoConversao item) {

        switch (item.getOrigem()) {

            case "Decimal":

                String[] d
                        = service.converterDeDecimal(item.getEntrada());

                if (d != null && d.length >= 3) {

                    txtBinario.setText(d[0]);
                    txtOctal.setText(d[1]);
                    txtHexadecimal.setText(d[2]);
                }

                break;

            case "Binário":

                String[] b
                        = service.converterDeBinario(item.getEntrada());

                if (b != null && b.length >= 3) {

                    txtDecimal.setText(b[0]);
                    txtOctal.setText(b[1]);
                    txtHexadecimal.setText(b[2]);
                }

                break;

            case "Octal":

                String[] o
                        = service.converterDeOctal(item.getEntrada());

                if (o != null && o.length >= 3) {

                    txtDecimal.setText(o[0]);
                    txtBinario.setText(o[1]);
                    txtHexadecimal.setText(o[2]);
                }

                break;

            case "Hexadecimal":

                String[] h
                        = service.converterDeHexadecimal(item.getEntrada());

                if (h != null && h.length >= 3) {

                    txtDecimal.setText(h[0]);
                    txtBinario.setText(h[1]);
                    txtOctal.setText(h[2]);
                }

                break;

            default:
                break;
        }
    }

    // Botões de copiar
    @FXML
private void onCopiarDecimal(ActionEvent event) {
    copiarParaAreaTransferencia(
        txtDecimal.getText(),
        (Button) event.getSource()
    );
}

    @FXML
private void onCopiarBinario(ActionEvent event) {
    copiarParaAreaTransferencia(
        txtBinario.getText(),
        (Button) event.getSource()
    );
}

    @FXML
private void onCopiarOctal(ActionEvent event) {
    copiarParaAreaTransferencia(
        txtOctal.getText(),
        (Button) event.getSource()
    );
}

@FXML
private void onCopiarHexadecimal(ActionEvent event) {
    copiarParaAreaTransferencia(
        txtHexadecimal.getText(),
        (Button) event.getSource()
    );
}

    // Limpa todos os campos
    private void limparTodos() {

        txtDecimal.clear();
        txtBinario.clear();
        txtOctal.clear();
        txtHexadecimal.clear();
    }

    // Copia o conteúdo para a área de transferência
    private void copiarParaAreaTransferencia(String texto, Button botao) {
    if (texto == null || texto.isEmpty()) {
        return;
    }

    ClipboardContent content = new ClipboardContent();
    content.putString(texto);
    Clipboard.getSystemClipboard().setContent(content);

    mostrarAvisoCopiado(botao);
}

    // Classe responsável por armazenar cada conversão
    public static class HistoricoConversao {

        private final String origem;
        private final String entrada;
        private final String decimal;
        private final String binario;
        private final String octal;
        private final String hexadecimal;
        private final String horario;

        HistoricoConversao(
                String origem,
                String entrada,
                String decimal,
                String binario,
                String octal,
                String hexadecimal) {

            this.origem = origem;
            this.entrada = entrada;
            this.decimal = decimal;
            this.binario = binario;
            this.octal = octal;
            this.hexadecimal = hexadecimal;

            this.horario = LocalTime.now().format(
                    DateTimeFormatter.ofPattern("HH:mm:ss")
            );
        }

        String getOrigem() {
            return origem;
        }

        String getEntrada() {
            return entrada;
        }

        // Compara os resultados para evitar duplicações consecutivas
        boolean mesmoResultado(HistoricoConversao outro) {

            return decimal.equals(outro.decimal)
                    && binario.equals(outro.binario)
                    && octal.equals(outro.octal)
                    && hexadecimal.equals(outro.hexadecimal);
        }

        // Define como cada registro aparece na ListView
        @Override
        public String toString() {

            return horario
                    + "  •  " + entrada + " (" + origem + ")"
                    + "\nDEC " + decimal
                    + "   BIN " + binario
                    + "\nOCT " + octal
                    + "   HEX " + hexadecimal;
        }
    }

private void mostrarAvisoCopiado(Button botao) {

    if (popupCopiado != null) {
        popupCopiado.hide();
    }

    popupCopiado = new Popup();

    Label mensagem = new Label("✓ Copiado!");

    mensagem.setStyle(
        "-fx-background-color: #20c997;" +
        "-fx-text-fill: white;" +
        "-fx-font-size: 12px;" +
        "-fx-font-weight: bold;" +
        "-fx-padding: 7 12;" +
        "-fx-background-radius: 6;"
    );

    popupCopiado.getContent().add(mensagem);
    popupCopiado.setAutoHide(true);

    // Obtém a posição do botão na tela
    Bounds posicao = botao.localToScreen(botao.getBoundsInLocal());

    if (posicao == null) {
        return;
    }

    // Exibe o aviso ao lado direito do botão
    popupCopiado.show(
        botao,
        posicao.getMaxX() + 8,
        posicao.getMinY()
    );

    // Fecha automaticamente após 1,5 segundo
    PauseTransition pausa = new PauseTransition(Duration.seconds(1.5));

    pausa.setOnFinished(event -> popupCopiado.hide());

    pausa.play();
}
}
