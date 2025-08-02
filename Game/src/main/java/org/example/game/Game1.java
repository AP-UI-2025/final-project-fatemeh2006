package org.example.game;

import Controller.Plant.PlantController;
import Controller.Plant.PlantArea;
import Controller.SunController;
import Controller.Zombie.Waves.wave1;
import Controller.Zombie.ZombieController;
import Model.Plant.SunMakerPlant.Day.Sunflower;
import Model.Plant.WarriorPlant.Day.PeaShooter;
import Model.Temp.Temp;
import Model.Zombie.Zombie;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;

import java.io.IOException;
import java.net.URL;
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

    @FXML
    private ProgressBar progressBar;

    @FXML
    private ImageView barImageView;

    @FXML
    private ImageView backYardImageView;

    @FXML
    private ImageView flagImageView;

    @FXML
    private Pane lostGame;


    private boolean isSun;
    private boolean isPeashooter;

    public static int sunScoreCount=50;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        SunController.increaseSunScore(sunScoreLabel,1);

        SunController sunController1=new SunController(firstSunImageView,1);
        sunController1.start();

        SunController sunController2=new SunController(secondSunImageView,1);
        sunController2.start();

        wave1 wave=new wave1(first,second,third,forth,fifth,progressBar);
        wave.start();

        new Thread(()->{
            boolean end=false;
            while (true){
                for (Zombie zombie:wave1.allZombies){
                    if(lostGame.intersects(zombie.getZombieImageView().localToScene(zombie.getZombieImageView().getBoundsInLocal()))){

                        end=true;
                        for (Zombie zombie1: wave1.allZombies){
                            zombie1.getZombieTransition().stop();
                        }

                        Platform.runLater(()->{
                            Parent root;
                            FXMLLoader fxmlLoader=new FXMLLoader(GameOver.class.getResource("GameOver.fxml"));

                            try {
                                root=fxmlLoader.load();
                            } catch (IOException e1) {
                                throw new RuntimeException(e1);
                            }

                            Scene homeScene=new Scene(root,800, 600);
                            HelloApplication.getMainStage().setScene(homeScene);
                        });
                    }
                    if(end){
                        break;
                    }
                }

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();

        Temp temp =new Temp();

        backYardImageView.setImage(temp.getDayImage());
        barImageView.setImage(temp.getBarImage());
        sunflowerCardImageView.setImage(temp.getSunflowerImage());
        peashooterCardImageView.setImage(temp.getPeaShooterImage());
        flagImageView.setImage(temp.getFlag());



        sunflowerCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=50){
            isSun=true;
            isPeashooter=false;
            }
        });

        peashooterCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=100){
                isPeashooter=true;
                isSun=false;
            }

        });


        ArrayList<Pane> panes=new ArrayList<>();

        for (int col = 0; col < 9; col++) {
            for (int row = 0; row < 5; row++) {

                StackPane cell = new StackPane();
                cell.setPrefWidth(73);
                cell.setPrefHeight(81);
                panes.add(cell);
                gridPane.add(cell, col, row);

            }
        }



        for (int i = 0; i < 45; i++) {

            int finalI = i;
            panes.get(i).setOnMouseClicked(mouseEvent -> {
                if (isSun) {
                    Sunflower sunflower = new Sunflower();
                    panes.get(finalI).getChildren().add(sunflower.getPlantImageView());
                    isSun = false;
                    sunScoreCount-=50;

                    PlantController.getInstance().produceSun(sunflower, mainPane,1);
                    ZombieController.getInstance().eatOtherPlants(sunflower,panes.get(finalI),wave1.allZombies);

                }
                if (isPeashooter) {
                    PeaShooter peaShooter = new PeaShooter();
                    panes.get(finalI).getChildren().add(peaShooter.getPlantImageView());
                    isPeashooter = false;
                    sunScoreCount-=100;

                    Rectangle rectangle=new Rectangle(peaShooter.getPlantImageView().localToScene(0,0).getX(),peaShooter.getPlantImageView().localToScene(0,0).getY(),first.localToScene(0,0).getX(),first.localToScene(0,0).getY());
                    PlantArea plantArea =new PlantArea(rectangle,peaShooter,panes.get(finalI), wave1.allZombies);
                    plantArea.start();

                }
            });
        }
    }
}

