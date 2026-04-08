package br.com.joaocarloslima;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

public class Controller implements Initializable {

    private final Fazenda fazenda = new Fazenda();
    private final List<ImageView> imageTerrenos = new ArrayList<>();
    private int sleepTime = 3000;

    @FXML
    GridPane grid;
    @FXML
    ToggleButton botaoBatata;
    @FXML
    ToggleButton botaoCenoura;
    @FXML
    ToggleButton botaoMorango;
    @FXML
    ToggleButton botaoColher;
    @FXML
    ProgressBar ocupacaoDoCeleiro;
    @FXML
    CheckBox ckbAcelerar;

    public void acelerar() {
        if (ckbAcelerar.isSelected()) {
            sleepTime = 1000;
        } else {
            sleepTime = 3000;
        }
    }

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        for (int x = 0; x < Fazenda.COLUNAS; x++) {
            for (int y = 0; y < Fazenda.LINHAS; y++) {
                ImageView imageView = new ImageView();
                imageView.setFitHeight(50);
                imageView.setFitWidth(50);
                imageView.setPreserveRatio(true);
                imageView.setImage(new Image(getClass().getResourceAsStream("images/terreno.png")));
                grid.add(imageView, x, y);
                imageTerrenos.add(imageView);
            }
        }

        grid.setOnMouseClicked(e -> {
            int x = (int) (e.getX() / 50);
            int y = (int) (e.getY() / 50);
            if (x < 0 || x >= Fazenda.COLUNAS || y < 0 || y >= Fazenda.LINHAS) {
                return;
            }

            try {
                if (botaoBatata.isSelected()) {
                    fazenda.plantarBatata(x, y);
                } else if (botaoCenoura.isSelected()) {
                    fazenda.plantarCenoura(x, y);
                } else if (botaoMorango.isSelected()) {
                    fazenda.plantarMorango(x, y);
                } else if (botaoColher.isSelected()) {
                    fazenda.colher(x, y);
                } else {
                    throw new IllegalStateException("Selecione Batata, Cenoura, Morango ou Colher");
                }
                atualizar();
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erro");
                alert.setHeaderText(ex.getMessage());
                alert.showAndWait();
            }
        });

        atualizar();
        iniciarClock();
    }

    private void atualizar() {
        botaoBatata.setText("Batata x " + fazenda.getCeleiro().getQtdBatatas());
        botaoCenoura.setText("Cenoura x " + fazenda.getCeleiro().getQtdCenouras());
        botaoMorango.setText("Morango x " + fazenda.getCeleiro().getQtdMorangos());
        ocupacaoDoCeleiro.setProgress(fazenda.getCeleiro().getOcupacao());

        for (int x = 0; x < Fazenda.COLUNAS; x++) {
            for (int y = 0; y < Fazenda.LINHAS; y++) {
                Terreno terreno = fazenda.getTerreno(x, y);
                ImageView imageView = imageTerrenos.get(x * Fazenda.LINHAS + y);
                if (terreno.getBatata() != null) {
                    imageView.setImage(new Image(getClass().getResourceAsStream(terreno.getBatata().getImagem())));
                } else if (terreno.getCenoura() != null) {
                    imageView.setImage(new Image(getClass().getResourceAsStream(terreno.getCenoura().getImagem())));
                } else if (terreno.getMorango() != null) {
                    imageView.setImage(new Image(getClass().getResourceAsStream(terreno.getMorango().getImagem())));
                } else {
                    imageView.setImage(new Image(getClass().getResourceAsStream("images/terreno.png")));
                }
            }
        }
    }

    private void iniciarClock() {
        Thread thread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(sleepTime);
                    Platform.runLater(() -> {
                        fazenda.ciclo();
                        atualizar();
                    });
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });
        thread.setDaemon(true);
        thread.start();
    }
}
