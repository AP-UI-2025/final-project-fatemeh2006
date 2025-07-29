package org.example.game;

import Model.Temp.Temp;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;

import java.net.URL;
import java.util.ResourceBundle;

public class Game4 implements Initializable {

    @FXML
    private ImageView backYardImageView;

    @FXML
    private ImageView barImageView;

    @FXML
    private Pane fifth;

    @FXML
    private Pane first;

    @FXML
    private Pane forth;

    @FXML
    private GridPane gridPane;

    @FXML
    private ProgressBar progressBar;

    @FXML
    private Pane second;

    @FXML
    private Label sunScoreLabel;

    @FXML
    private Pane third;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        Temp temp =new Temp();

        backYardImageView.setImage(temp.getNightImage());
        barImageView.setImage(temp.getBarImage());
        barImageView.setPreserveRatio(true);


    }
}
