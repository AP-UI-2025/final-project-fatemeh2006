package org.example.game;

import Controller.Plant.SunMakerPlant.PeaMove;
import Controller.Plant.SunMakerPlant.plantArea;
import Controller.Plant.SunMakerPlant.SunMakerPlantController;
import Controller.SunController;
import Controller.Zombie.ZombieController;
import Model.Plant.SunMakerPlant.Day.Sunflower;
import Model.Plant.WarriorPlant.Day.PeaShooter;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;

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

//                System.out.println("Issun: "+isSun);
//                System.out.println("Pea: "+isPeashooter);
//                cell.setOnMouseClicked(mouseEvent -> {
//                    System.out.println("Issun: "+isSun);
//                    System.out.println("Pea: "+isPeashooter);
//                    if(isSun){
//                        Sunflower sunflower=new Sunflower();
//                        Image sunflowerImg = new Image(sunflower.getGifPath());
//                        ImageView sunflowerImgView = new ImageView(sunflowerImg);
//                        sunflowerImgView.setFitWidth(70);
//                        sunflowerImgView.setFitHeight(80);
//                        sunflowerImgView.setMouseTransparent(false);
//                            cell.getChildren().add(sunflowerImgView);
//                            isSun = false;
//                        sunScoreCount-=50;
//
//
//                        SunMakerPlantController.getInstance().produceSun(sunflowerImgView,mainPane);
//
//
//                    }
//                    if(isPeashooter){
//                        PeaShooter peaShooter=new PeaShooter();
//                        Image peashooterImg = new Image(peaShooter.getGifPath());
//                        ImageView peashooterImgView = new ImageView(peashooterImg);
//                        peashooterImgView.setFitWidth(70);
//                        peashooterImgView.setFitHeight(80);
//                        peashooterImgView.setMouseTransparent(false);
//                            cell.getChildren().add(peashooterImgView);
//                            isPeashooter = false;
//                        sunScoreCount-=100;
//
//                    }
//                });

            }
        }



        for (int i = 0; i < 45; i++) {


            int finalI = i;
            panes.get(i).setOnMouseClicked(mouseEvent -> {
                if (isSun) {
                    Sunflower sunflower = new Sunflower();
                    Image sunflowerImg = new Image(sunflower.getGifPath());
                    ImageView sunflowerImgView = new ImageView(sunflowerImg);
                    sunflowerImgView.setFitWidth(70);
                    sunflowerImgView.setFitHeight(80);
                    panes.get(finalI).getChildren().add(sunflowerImgView);
                    isSun = false;
                    sunScoreCount-=50;


                    SunMakerPlantController.getInstance().produceSun(sunflowerImgView, mainPane);


                }
                if (isPeashooter) {
                    PeaShooter peaShooter = new PeaShooter();
                    Image peashooterImg = new Image(peaShooter.getGifPath());
                    ImageView peashooterImgView = new ImageView(peashooterImg);
                    peashooterImgView.setFitWidth(70);
                    peashooterImgView.setFitHeight(80);
                    panes.get(finalI).getChildren().add(peashooterImgView);
                    isPeashooter = false;
                    sunScoreCount-=100;

                    Rectangle rectangle=new Rectangle(peashooterImgView.localToScene(0,0).getX(),peashooterImgView.localToScene(0,0).getY(),first.localToScene(0,0).getX(),first.localToScene(0,0).getY());
                   // rectangle.setFill(Color.WHITE);
                   // mainPane.getChildren().add(rectangle);

                    plantArea plantArea =new plantArea(rectangle,peashooterImgView,mainPane);
                    plantArea.start();




                }
            });
        }
    }



    }

