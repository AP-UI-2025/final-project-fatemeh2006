package org.example.game;

import Model.Temp.Temp;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;

import java.net.URL;
import java.util.ResourceBundle;

public class Game6 implements Initializable {

    @FXML
    private ImageView backYardImageView;

    @FXML
    private ImageView barImageView;

    @FXML
    private ImageView cherryBombCardImageView;

    @FXML
    private Pane fifth;

    @FXML
    private Pane first;

    @FXML
    private Pane forth;

    @FXML
    private ImageView fumeShroomCardImageView;

    @FXML
    private GridPane gridPane;

    @FXML
    private ImageView iceShroomCardImageView;

    @FXML
    private AnchorPane mainPane;

    @FXML
    private ImageView peashooterCardImageView;

    @FXML
    private ProgressBar progressBar;

    @FXML
    private ImageView puffShroomCardImageView;

    @FXML
    private ImageView repeaterCardImageView;

    @FXML
    private Pane second;

    @FXML
    private ImageView snowPeaCardImageView;

    @FXML
    private Label sunScoreLabel;

    @FXML
    private ImageView sunShroomCardImageView;

    @FXML
    private ImageView sunflowerCardImageView;

    @FXML
    private Pane third;

    @FXML
    private ImageView wallNutCardImageView;

    public static int sunScoreCount=50;

    private boolean isSun;
    private boolean isPeashooter;
    private boolean isSnowPea;
    private boolean isRepeater;
    private boolean isWallNut;
    private boolean isCherryBomb;
    private boolean isPuffShr;
    private boolean isSunShr;
    private boolean isFumeShr;
    private boolean isIceShr;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        Temp temp =new Temp();

        backYardImageView.setImage(temp.getNightImage());
        barImageView.setImage(temp.getBarImage());
        barImageView.setPreserveRatio(true);
        sunflowerCardImageView.setImage(temp.getSunflowerImage());
        peashooterCardImageView.setImage(temp.getPeaShooterImage());
        snowPeaCardImageView.setImage(temp.getSonwPeaImage());
        repeaterCardImageView.setImage(temp.getRepeaterImage());
        wallNutCardImageView.setImage(temp.getWallNutImage());
        cherryBombCardImageView.setImage(temp.getCherryBombImage());
        puffShroomCardImageView.setImage(temp.getPuffShroomImage());
        sunShroomCardImageView.setImage(temp.getSunShroomImage());
        fumeShroomCardImageView.setImage(temp.getFumeShroomImage());
        iceShroomCardImageView.setImage(temp.getIceShroomImage());

    }
}
