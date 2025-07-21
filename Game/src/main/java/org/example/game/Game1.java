package org.example.game;

import Controller.Plant.SunMakerPlant.SunMakerPlantController;
import Controller.SunController;
import Controller.Zombie.ZombieController;
import Model.Plant.SunMakerPlant.Day.Sunflower;
import Model.Plant.WarriorPlant.Day.PeaShooter;
import Model.Sun.Sun;
import Model.Zombie.ResistiveZombie.ConeheadZombie;
import Model.Zombie.SimpleZombie.Zombie;
import javafx.animation.AnimationTimer;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.util.Duration;

import java.net.URL;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.util.function.Predicate;

public class Game1 implements Initializable {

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
    private Pane second;

    @FXML
    private ImageView secondSunImageView;

    @FXML
    private Label sunScoreLabel;

    @FXML
    private ImageView sunflowerCardImageView;

    @FXML
    private Pane third;

    @FXML
    private ProgressBar progressBar;


    private boolean isSun;
    private boolean isPeashooter;

    public static int sunScoreCount=50;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        progressBar.setStyle("-fx-accent: #7CFC00;");
        progressBar.setProgress(0);

        ZombieController zombieController=new ZombieController(first,second,third,forth,fifth,progressBar);
        zombieController.start();


        new Thread(()->{
            while (true){
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                Platform.runLater(() -> {
                    sunScoreLabel.setText(String.valueOf(sunScoreCount));
                });
            }

        }).start();

        SunController sunController=new SunController(firstSunImageView);
        sunController.start();

        SunController sunController1=new SunController(secondSunImageView);
        sunController1.start();

        sunflowerCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=50){
            isSun=true;
            isPeashooter=false;
            sunScoreCount-=50;
            }
        });

        peashooterCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=100){
                isPeashooter=true;
                isSun=false;
                sunScoreCount-=100;
            }

        });

        PeaShooter peaShooter=new PeaShooter();
        Image peashooterImg = new Image(peaShooter.getGifPath());
        ImageView peashooterImgView = new ImageView(peashooterImg);
        Sunflower sunflower=new Sunflower();
        Image sunflowerImg = new Image(sunflower.getGifPath());
        ImageView sunflowerImgView = new ImageView(sunflowerImg);
        for (int col = 0; col < 9; col++) {
            for (int row = 0; row < 5; row++) {

                StackPane cell = new StackPane();
                cell.setPrefWidth(73);
                cell.setPrefHeight(81);
                gridPane.add(cell, col, row);

                cell.setOnMouseClicked(mouseEvent -> {
                    if(isSun){
                        sunflowerImgView.setFitWidth(70);
                        sunflowerImgView.setFitHeight(80);
                        if (cell.getChildren().isEmpty()) {
                            cell.getChildren().add(sunflowerImgView);
                            isSun = false;
                        }

                        SunMakerPlantController.getInstance().produceSun(sunflowerImgView,mainPane);


                    }
                    if(isPeashooter){
                        peashooterImgView.setFitWidth(70);
                        peashooterImgView.setFitHeight(80);
                        if (!cell.getChildren().contains(peashooterImgView)) {
                            cell.getChildren().add(peashooterImgView);
                            isPeashooter = false;
                        }
                    }
                });

            }
        }

    }
}
