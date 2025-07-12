package org.example.game;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.RowConstraints;

import java.net.URL;
import java.util.ResourceBundle;

public class Game1 implements Initializable {

    @FXML
    private RowConstraints gridPane;

    @FXML
    private ImageView peashooterCardImageView;

    @FXML
    private Label sunScoreLabel;

    @FXML
    private ImageView sunflowerCardImageView;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
