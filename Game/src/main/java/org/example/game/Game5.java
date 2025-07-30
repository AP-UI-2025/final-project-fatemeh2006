package org.example.game;

import Controller.SunController;
import Controller.Zombie.ZombieWaves;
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

public class Game5 implements Initializable {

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

        ZombieWaves zombieWaves =new ZombieWaves(first,second,third,forth,fifth,progressBar);
        zombieWaves.start();

        SunController.increaseSunScore(sunScoreLabel,5);

        sunflowerCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=50){
                isSun=true;
                isPeashooter=false;
                isSnowPea=false;
                isRepeater=false;
                isWallNut=false;
                isCherryBomb=false;
                isPuffShr=false;
                isSunShr=false;
                isFumeShr=false;
                isIceShr=false;
            }
        });

        peashooterCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=100){
                isPeashooter=true;
                isSun=false;
                isSnowPea=false;
                isRepeater=false;
                isWallNut=false;
                isCherryBomb=false;
                isPuffShr=false;
                isSunShr=false;
                isFumeShr=false;
                isIceShr=false;
            }

        });

        snowPeaCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=175){
                isSnowPea=true;
                isSun=false;
                isPeashooter=false;
                isRepeater=false;
                isWallNut=false;
                isCherryBomb=false;
                isPuffShr=false;
                isSunShr=false;
                isFumeShr=false;
                isIceShr=false;
            }
        });

        repeaterCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=200){
                isRepeater=true;
                isSun=false;
                isPeashooter=false;
                isSnowPea=false;
                isWallNut=false;
                isCherryBomb=false;
                isPuffShr=false;
                isSunShr=false;
                isFumeShr=false;
                isIceShr=false;            }
        });

        wallNutCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=50){
                isWallNut=true;
                isSun=false;
                isPeashooter=false;
                isSnowPea=false;
                isRepeater=false;
                isCherryBomb=false;
                isPuffShr=false;
                isSunShr=false;
                isFumeShr=false;
                isIceShr=false;
            }
        });

        cherryBombCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=150){
                isCherryBomb=true;
                isSun=false;
                isPeashooter=false;
                isSnowPea=false;
                isRepeater=false;
                isWallNut=false;
                isPuffShr=false;
                isSunShr=false;
                isFumeShr=false;
                isIceShr=false;
            }
        });

        puffShroomCardImageView.setOnMouseClicked(mouseEvent -> {
            isPuffShr=true;
            isSun=false;
            isPeashooter=false;
            isSnowPea=false;
            isRepeater=false;
            isWallNut=false;
            isCherryBomb=false;
            isSunShr=false;
            isFumeShr=false;
            isIceShr=false;
        });

        sunShroomCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=15){
                isSunShr=true;
                isSun=false;
                isPeashooter=false;
                isSnowPea=false;
                isRepeater=false;
                isWallNut=false;
                isCherryBomb=false;
                isPuffShr=false;
                isFumeShr=false;
                isIceShr=false;
            }
        });

        fumeShroomCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=75){
                isFumeShr=true;
                isSun=false;
                isPeashooter=false;
                isSnowPea=false;
                isRepeater=false;
                isWallNut=false;
                isCherryBomb=false;
                isPuffShr=false;
                isSunShr=false;
                isIceShr=false;
            }
        });

        iceShroomCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=75){
                isIceShr=true;
                isSun=false;
                isPeashooter=false;
                isSnowPea=false;
                isRepeater=false;
                isWallNut=false;
                isCherryBomb=false;
                isPuffShr=false;
                isSunShr=false;
                isFumeShr=false;
            }
        });
        
    }
}
