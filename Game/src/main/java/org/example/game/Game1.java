package org.example.game;

import Model.Plant.SunMakerPlant.Day.Sunflower;
import Model.Plant.WarriorPlant.Day.PeaShooter;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.StackPane;

import java.net.URL;
import java.nio.file.Paths;
import java.util.ResourceBundle;

public class Game1 implements Initializable {

    @FXML
    private GridPane gridPane;

    @FXML
    private ImageView peashooterCardImageView;

    @FXML
    private Label sunScoreLabel;

    @FXML
    private ImageView sunflowerCardImageView;

    private boolean isSun;
    private boolean isPeashooter;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        sunflowerCardImageView.setOnMouseClicked(mouseEvent -> {
            isSun=true;
            isPeashooter=false;
        });

        peashooterCardImageView.setOnMouseClicked(mouseEvent -> {
            isPeashooter=true;
            isSun=false;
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
    }
}
