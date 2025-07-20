package org.example.game;

import Controller.Plant.SunMakerPlant.SunMakerPlantController;
import Controller.SunController;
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
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.util.Duration;

import java.net.URL;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.ResourceBundle;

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


    private boolean isSun;
    private boolean isPeashooter;

    public static int sunScoreCount=50;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

            ArrayList<Zombie> allZombie = new ArrayList<>();
        new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                Zombie newZombie = new Zombie();
                allZombie.add(newZombie);
                int finalI = i;
                Platform.runLater(() -> {
                    if ((finalI % 5) == 1)
                        first.getChildren().add(newZombie.getWalkingImageView());
                    if ((finalI % 5) == 2)
                        second.getChildren().add(newZombie.getWalkingImageView());
                    if (finalI % 5 == 3)
                        third.getChildren().add(newZombie.getWalkingImageView());
                    if (finalI % 5 == 4)
                        forth.getChildren().add(newZombie.getWalkingImageView());
                    if (finalI % 5 == 0)
                        fifth.getChildren().add(newZombie.getWalkingImageView());

                    TranslateTransition transition=new TranslateTransition();
                    transition.setDuration(Duration.millis(70000));
                    transition.setNode(newZombie.getWalkingImageView());

                    transition.setByX(-600);

                    transition.play();
                });
            }
        }).start();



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

        for (int col = 0; col < 9; col++) {
            for (int row = 0; row < 5; row++) {

                StackPane cell = new StackPane();
                cell.setPrefWidth(73);
                cell.setPrefHeight(81);
                gridPane.add(cell, col, row);

                cell.setOnMouseClicked(mouseEvent -> {
                    if(isSun){
                        Sunflower sunflower=new Sunflower();
                        Image img = new Image(sunflower.getGifPath());
                        ImageView imgView = new ImageView(img);
                        imgView.setFitWidth(70);
                        imgView.setFitHeight(80);
                        if (cell.getChildren().isEmpty()) {
                            cell.getChildren().add(imgView);
                            isSun = false;
                        }

                        SunMakerPlantController.getInstance().produceSun(imgView,mainPane);


                    }
                    if(isPeashooter){
                        PeaShooter peaShooter=new PeaShooter();
                        Image img = new Image(peaShooter.getGifPath());
                        ImageView imgView = new ImageView(img);
                        imgView.setFitWidth(70);
                        imgView.setFitHeight(80);
                        if (cell.getChildren().isEmpty()) {
                            cell.getChildren().add(imgView);
                            isPeashooter = false;
                        }
                    }
                });

            }
        }

        Timeline suddenTimeline=new Timeline(new KeyFrame(Duration.seconds(5),actionEvent -> {
            for (int i = 0; i < 5; i++) {
               Zombie newZombie = new Zombie();
                allZombie.add(newZombie);
                int finalI = i;
                    if ((finalI % 5) == 1)
                        first.getChildren().add(newZombie.getWalkingImageView());
                    if ((finalI % 5) == 2)
                        second.getChildren().add(newZombie.getWalkingImageView());
                    if (finalI % 5 == 3)
                        third.getChildren().add(newZombie.getWalkingImageView());
                    if (finalI % 5 == 4)
                        forth.getChildren().add(newZombie.getWalkingImageView());
                    if (finalI % 5 == 0)
                        fifth.getChildren().add(newZombie.getWalkingImageView());
            }
        }));
        suddenTimeline.setCycleCount(1);
        //suddenTimeline.play();
    }
}
