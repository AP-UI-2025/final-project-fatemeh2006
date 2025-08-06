package org.example.game;

import Controller.Plant.PlantArea;
import Controller.Plant.PlantController;
import Controller.PlayerController;
import Controller.SunController;
import Controller.Zombie.Waves.wave6;
import Controller.Zombie.ZombieController;
import Model.Plant.DefensivePlant.WallNut;
import Model.Plant.ExplosivePlant.Day.CherryBomb;
import Model.Plant.ExplosivePlant.Night.DoomShroom;
import Model.Plant.ExplosivePlant.Night.IceShroom;
import Model.Plant.SunMakerPlant.Day.Sunflower;
import Model.Plant.SunMakerPlant.Night.BigSunShroom;
import Model.Plant.SunMakerPlant.Night.LittleSunShroom;
import Model.Plant.WarriorPlant.Day.PeaShooter;
import Model.Plant.WarriorPlant.Day.Repeater;
import Model.Plant.WarriorPlant.Day.SnowPea;
import Model.Plant.WarriorPlant.Night.FumeShroom;
import Model.Plant.WarriorPlant.Night.PuffShroom;
import Model.Plant.WarriorPlant.Night.ScaredyShroom;
import Model.Temp.Temp;
import Model.Zombie.Zombie;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class Game6 implements Initializable {

    @FXML
    private ImageView backYardImageView;

    @FXML
    private ImageView barImageView;

    @FXML
    private ImageView cherryBombCardImageView;

    @FXML
    private ImageView doomShroomCardImageView;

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
    private ImageView scaredyShroomCardImageView;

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

    @FXML
    private Button mainMenuButton;

    @FXML
    private ImageView flag1;

    @FXML
    private ImageView flag2;

    @FXML
    private ImageView flag3;

    public static int sunScoreCount;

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
    private boolean isDoomShr;
    private boolean isScaredyShr;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        wave6 wave=new wave6(first,second,third,forth,fifth,progressBar);
        wave.setShouldContinue(true);
        wave6.allZombies.clear();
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
        doomShroomCardImageView.setImage(temp.getDoomShroomImage());
        scaredyShroomCardImageView.setImage(temp.getScaredyShroomImage());
        flag2.setImage(temp.getFlag());
        flag1.setImage(temp.getFlag());
        flag3.setImage(temp.getFlag());


        SunController.increaseSunScore(sunScoreLabel,6);

        PlayerController.getInstance().loseLevelSix(wave);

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
                isDoomShr=false;
                isScaredyShr=false;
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
                isDoomShr=false;
                isScaredyShr=false;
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
                isDoomShr=false;
                isScaredyShr=false;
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
                isIceShr=false;
                isDoomShr=false;
                isScaredyShr=false;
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
                isPuffShr=false;
                isSunShr=false;
                isFumeShr=false;
                isIceShr=false;
                isDoomShr=false;
                isScaredyShr=false;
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
                isDoomShr=false;
                isScaredyShr=false;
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
            isDoomShr=false;
            isScaredyShr=false;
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
                isDoomShr=false;
                isScaredyShr=false;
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
                isDoomShr=false;
                isScaredyShr=false;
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
                isDoomShr=false;
                isScaredyShr=false;
            }
        });

        doomShroomCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=125){
                isDoomShr=true;
                isSun=false;
                isPeashooter=false;
                isSnowPea=false;
                isRepeater=false;
                isWallNut=false;
                isCherryBomb=false;
                isPuffShr=false;
                isSunShr=false;
                isFumeShr=false;
                isIceShr=false;
                isScaredyShr=false;
            }
        });

        scaredyShroomCardImageView.setOnMouseClicked(mouseEvent -> {
            if(sunScoreCount>=125){
                isScaredyShr=true;
                isSun=false;
                isPeashooter=false;
                isSnowPea=false;
                isRepeater=false;
                isWallNut=false;
                isCherryBomb=false;
                isPuffShr=false;
                isSunShr=false;
                isFumeShr=false;
                isIceShr=false;
                isDoomShr=false;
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

                    PlantController.getInstance().produceSun(sunflower, mainPane,6);
                    ZombieController.getInstance().eatOtherPlants(sunflower, panes.get(finalI),wave6.allZombies);

                }
                if (isPeashooter) {
                    PeaShooter peaShooter = new PeaShooter();
                    panes.get(finalI).getChildren().add(peaShooter.getPlantImageView());
                    isPeashooter = false;
                    sunScoreCount -= peaShooter.getSunCost();

                    Rectangle rectangle = new Rectangle(peaShooter.getPlantImageView().localToScene(0, 0).getX(), peaShooter.getPlantImageView().localToScene(0, 0).getY(), first.localToScene(0, 0).getX(), first.localToScene(0, 0).getY());
                    PlantArea plantArea = new PlantArea(rectangle, peaShooter, panes.get(finalI), wave6.allZombies);
                    plantArea.start();

                }

                if(isSnowPea){
                    SnowPea snowPea=new SnowPea();
                    panes.get(finalI).getChildren().add(snowPea.getPlantImageView());
                    isSnowPea=false;
                    sunScoreCount-=snowPea.getSunCost();

                    Rectangle rectangle = new Rectangle(snowPea.getPlantImageView().localToScene(0, 0).getX(), snowPea.getPlantImageView().localToScene(0, 0).getY(), first.localToScene(0, 0).getX(), first.localToScene(0, 0).getY());
                    PlantArea plantArea = new PlantArea(rectangle, snowPea, panes.get(finalI),wave6.allZombies);
                    plantArea.start();

                }

                if(isRepeater){
                    Repeater repeater=new Repeater();
                    panes.get(finalI).getChildren().add(repeater.getPlantImageView());
                    isRepeater=false;
                    sunScoreCount-=repeater.getSunCost();

                    Rectangle rectangle = new Rectangle(repeater.getPlantImageView().localToScene(0, 0).getX(), repeater.getPlantImageView().localToScene(0, 0).getY(), first.localToScene(0, 0).getX(), first.localToScene(0, 0).getY());
                    PlantArea plantArea = new PlantArea(rectangle, repeater, panes.get(finalI),wave6.allZombies);
                    plantArea.start();
                }

                if(isWallNut){
                    WallNut wallNut=new WallNut();
                    panes.get(finalI).getChildren().add(wallNut.getPlantImageView());
                    isWallNut=false;

                    sunScoreCount-=wallNut.getSunCost();

                    PlantController.getInstance().blockZombie(wallNut,panes.get(finalI),wave6.allZombies);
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
                            PlantArea plantArea = new PlantArea(range, cherryBomb, panes.get(finalI),wave6.allZombies);
                            plantArea.start();
                        }
                    }

                }

                if(isPuffShr){
                    PuffShroom puffShroom=new PuffShroom();
                    panes.get(finalI).getChildren().add(puffShroom.getPlantImageView());
                    isPuffShr=false;

                    sunScoreCount-=puffShroom.getSunCost();

                    Rectangle rectangle = new Rectangle(puffShroom.getPlantImageView().localToScene(0, 0).getX(), puffShroom.getPlantImageView().localToScene(0, 0).getY(), first.localToScene(0, 0).getX(), first.localToScene(0, 0).getY());
                    PlantArea plantArea = new PlantArea(rectangle, puffShroom, panes.get(finalI),wave6.allZombies);
                    plantArea.start();
                }

                if(isSunShr){
                    LittleSunShroom littleSunShroom=new LittleSunShroom();
                    BigSunShroom bigSunShroom=new BigSunShroom();
                    panes.get(finalI).getChildren().add(littleSunShroom.getPlantImageView());
                    isSunShr=false;

                    sunScoreCount-=littleSunShroom.getSunCost();

                    ZombieController.getInstance().eatOtherPlants(littleSunShroom, panes.get(finalI),wave6.allZombies);
                    PlantController.getInstance().produceSun(littleSunShroom,panes.get(finalI),6);

                    double afterTwoCycles=2.5;

                    PauseTransition pauseTransition=new PauseTransition(Duration.millis(afterTwoCycles*littleSunShroom.getProductionSpeed().getMilliDuration()));
                    pauseTransition.setOnFinished(mouseEvent2 ->{
                        panes.get(finalI).getChildren().remove(littleSunShroom.getPlantImageView());
                        panes.get(finalI).getChildren().add(bigSunShroom.getPlantImageView());

                        ZombieController.getInstance().eatOtherPlants(bigSunShroom, panes.get(finalI),wave6.allZombies);
                        PlantController.getInstance().produceSun(bigSunShroom,panes.get(finalI),6);
                    });
                    pauseTransition.play();


                }

                if(isFumeShr){
                    FumeShroom fumeShroom=new FumeShroom();
                    panes.get(finalI).getChildren().add(fumeShroom.getPlantImageView());
                    isFumeShr=false;

                    sunScoreCount-=fumeShroom.getSunCost();

                    Rectangle rectangle = new Rectangle(fumeShroom.getPlantImageView().localToScene(0, 0).getX(), fumeShroom.getPlantImageView().localToScene(0, 0).getY(), first.localToScene(0, 0).getX(), first.localToScene(0, 0).getY());
                    PlantArea plantArea = new PlantArea(rectangle, fumeShroom, panes.get(finalI),wave6.allZombies);
                    plantArea.start();

                }

                if(isIceShr){
                    IceShroom iceShroom=new IceShroom();
                    panes.get(finalI).getChildren().add(iceShroom.getPlantImageView());
                    isIceShr=false;

                    sunScoreCount-=iceShroom.getSunCost();

                    PlantController.getInstance().freezeZombies(iceShroom,panes.get(finalI),wave6.allZombies);
                }

                if(isDoomShr){
                    DoomShroom doomShroom=new DoomShroom();
                    panes.get(finalI).getChildren().add(doomShroom.getPlantImageView());
                    isDoomShr=false;

                    sunScoreCount-=doomShroom.getSunCost();

                    for (Zombie zombie: wave6.allZombies){
                       PlantController.getInstance().explode(panes.get(finalI),doomShroom,zombie,wave6.allZombies);
                    }

                }
                if(isScaredyShr){
                    ScaredyShroom scaredyShroom=new ScaredyShroom();
                    panes.get(finalI).getChildren().add(scaredyShroom.getPlantImageView());
                    isScaredyShr=false;

                    sunScoreCount-=scaredyShroom.getSunCost();

                    Rectangle rectangle = new Rectangle(scaredyShroom.getPlantImageView().localToScene(0, 0).getX(), scaredyShroom.getPlantImageView().localToScene(0, 0).getY(), first.localToScene(0, 0).getX(), first.localToScene(0, 0).getY());
                    PlantArea plantArea = new PlantArea(rectangle, scaredyShroom, panes.get(finalI), wave6.allZombies);
                    plantArea.start();
                }
            });
        }

    }
}
