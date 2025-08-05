package org.example.game;

import Controller.Plant.PlantArea;
import Controller.Plant.PlantController;
import Controller.PlayerController;
import Controller.SunController;
import Controller.Zombie.Waves.wave3;
import Controller.Zombie.ZombieController;
import Model.Plant.DefensivePlant.WallNut;
import Model.Plant.ExplosivePlant.Day.CherryBomb;
import Model.Plant.SunMakerPlant.Day.Sunflower;
import Model.Plant.WarriorPlant.Day.PeaShooter;
import Model.Plant.WarriorPlant.Day.Repeater;
import Model.Plant.WarriorPlant.Day.SnowPea;
import Model.Temp.Temp;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Button;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ResourceBundle;

public class Game3 implements Initializable {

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
    private ImageView firstSunImageView;

    @FXML
    private ImageView flag1;

    @FXML
    private ImageView flag2;

    @FXML
    private ImageView flag3;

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

    @FXML
    private Button mainMenuButton;



    private boolean isSun;
    private boolean isPeashooter;
    private boolean isSnowPea;
    private boolean isRepeater;
    private boolean isWallNut;
    private boolean isCherryBomb;

    public static int sunScoreCount;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        wave3 wave=new wave3(first,second,third,forth,fifth,progressBar);
        wave.setShouldContinue(true);
        wave3.allZombies.clear();
        wave.start();

        mainMenuButton.setOnMouseClicked(mouseEvent -> {

            wave.setShouldContinue(false);

            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(Home.class.getResource("Home.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene homeScene=new Scene(root,800, 500);
            HelloApplication.getMainStage().setScene(homeScene);
        });

        sunScoreCount=50;


        Temp temp =new Temp();

        backYardImageView.setImage(temp.getDayImage());
        barImageView.setImage(temp.getBarImage());
        sunflowerCardImageView.setImage(temp.getSunflowerImage());
        peashooterCardImageView.setImage(temp.getPeaShooterImage());
        snowpeaCardImageView.setImage(temp.getSonwPeaImage());
        repeaterCardImageView.setImage(temp.getRepeaterImage());
        wallNutCardImageView.setImage(temp.getWallNutImage());
        cherryBombCardImageView.setImage(temp.getCherryBombImage());
        flag2.setImage(temp.getFlag());
        flag1.setImage(temp.getFlag());
        flag3.setImage(temp.getFlag());


        PlayerController.getInstance().loseLevelThree(wave);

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
                    sunScoreCount -= sunflower.getSunCost();

                    PlantController.getInstance().produceSun(sunflower, mainPane,3);
                    ZombieController.getInstance().eatOtherPlants(sunflower, panes.get(finalI),wave3.allZombies);

                }
                if (isPeashooter) {
                    PeaShooter peaShooter = new PeaShooter();
                    panes.get(finalI).getChildren().add(peaShooter.getPlantImageView());
                    isPeashooter = false;
                    sunScoreCount -= peaShooter.getSunCost();

                    Rectangle rectangle = new Rectangle(peaShooter.getPlantImageView().localToScene(0, 0).getX(), peaShooter.getPlantImageView().localToScene(0, 0).getY(), first.localToScene(0, 0).getX(), first.localToScene(0, 0).getY());
                    PlantArea plantArea = new PlantArea(rectangle, peaShooter, panes.get(finalI), wave3.allZombies);
                    plantArea.start();

                }

                if(isSnowPea){
                    SnowPea snowPea=new SnowPea();
                    panes.get(finalI).getChildren().add(snowPea.getPlantImageView());
                    isSnowPea=false;
                    sunScoreCount-=snowPea.getSunCost();

                    Rectangle rectangle = new Rectangle(snowPea.getPlantImageView().localToScene(0, 0).getX(), snowPea.getPlantImageView().localToScene(0, 0).getY(), first.localToScene(0, 0).getX(), first.localToScene(0, 0).getY());
                    PlantArea plantArea = new PlantArea(rectangle, snowPea, panes.get(finalI),wave3.allZombies);
                    plantArea.start();

                }

                if(isRepeater){
                    Repeater repeater=new Repeater();
                    panes.get(finalI).getChildren().add(repeater.getPlantImageView());
                    isRepeater=false;
                    sunScoreCount-=repeater.getSunCost();

                    Rectangle rectangle = new Rectangle(repeater.getPlantImageView().localToScene(0, 0).getX(), repeater.getPlantImageView().localToScene(0, 0).getY(), first.localToScene(0, 0).getX(), first.localToScene(0, 0).getY());
                    PlantArea plantArea = new PlantArea(rectangle, repeater, panes.get(finalI),wave3.allZombies);
                    plantArea.start();
                }

                if(isWallNut){
                    WallNut wallNut=new WallNut();
                    panes.get(finalI).getChildren().add(wallNut.getPlantImageView());
                    isWallNut=false;

                    sunScoreCount-=wallNut.getSunCost();

                    PlantController.getInstance().blockZombie(wallNut,panes.get(finalI),wave3.allZombies);
                }

                if(isCherryBomb){
                    CherryBomb cherryBomb=new CherryBomb();
                    panes.get(finalI).getChildren().add(cherryBomb.getPlantImageView());
                    isCherryBomb=false;

                    sunScoreCount-=cherryBomb.getSunCost();


                    double plantX=cherryBomb.getPlantImageView().localToScene(0, 0).getX();
                    double plantY=cherryBomb.getPlantImageView().localToScene(0, 0).getY();

                    for (int row = -1; row <= 1; row++) {
                        for (int col = -1; col <= 1; col++) {
                            double x = plantX + col * 73;
                            double y = plantY + row * 81;
                            Rectangle range = new Rectangle(x, y, 73, 81);
                            PlantArea plantArea = new PlantArea(range, cherryBomb, panes.get(finalI),wave3.allZombies);
                            plantArea.start();
                        }
                    }

                }
            });
        }

    }



}
