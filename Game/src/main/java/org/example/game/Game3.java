package org.example.game;

import Controller.SunController;
import Controller.Zombie.ZombieWaves;
import Model.Plant.ExplosivePlant.Day.CherryBomb;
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

public class Game3 implements Initializable {

    @FXML
    private ImageView cherryBombCardImageView;

    @FXML
    private Pane fifth;

    @FXML
    private Pane first;

    @FXML
    private ImageView firstSunImageView;

    @FXML
    private Pane forth;

    @FXML
    private GridPane gridPane;

    @FXML
    private AnchorPane mainPane;

    @FXML
    private ImageView peashooterCardImageView;

    @FXML
    private ProgressBar progressBar;

    @FXML
    private ImageView repeaterCardImageView;

    @FXML
    private Pane second;

    @FXML
    private ImageView secondSunImageView;

    @FXML
    private ImageView snowpeaCardImageView;

    @FXML
    private Label sunScoreLabel;

    @FXML
    private ImageView sunflowerCardImageView;

    @FXML
    private Pane third;

    @FXML
    private ImageView wallNutCardImageView;

    private boolean isSun;
    private boolean isPeashooter;
    private boolean isSnowPea;
    private boolean isRepeater;
    private boolean isWallNut;
    private boolean isCherryBomb;

    public static int sunScoreCount=50;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        ZombieWaves zombieWaves =new ZombieWaves(first,second,third,forth,fifth,progressBar);
        zombieWaves.start();

        SunController.increaseSunScore(sunScoreLabel,3);

        SunController sunController1=new SunController(firstSunImageView,3);
        sunController1.start();

        SunController sunController2=new SunController(secondSunImageView,3);
        sunController2.start();


        sunflowerCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=50){
                isSun=true;
                isPeashooter=false;
                isSnowPea=false;
                isRepeater=false;
                isWallNut=false;
                isCherryBomb=false;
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
            }

        });

        snowpeaCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=175){
                isSnowPea=true;
                isSun=false;
                isPeashooter=false;
                isRepeater=false;
                isWallNut=false;
                isCherryBomb=false;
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
            }
        });

        wallNutCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=50){
                isWallNut=true;
                isSun=false;
                isPeashooter=false;
                isSnowPea=false;
                isRepeater=false;
                isCherryBomb=false;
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
            }
        });

    }



}
