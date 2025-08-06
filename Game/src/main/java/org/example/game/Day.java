package org.example.game;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.ResourceBundle;

public class Day implements Initializable {

    @FXML
    private ImageView backGroundImageView;

    @FXML
    private Label levelOne;

    @FXML
    private Label levelThree;

    @FXML
    private Label levelTwo;

    @FXML
    private Label mainMenuLabel;

    @FXML
    private Label situationLabel;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        backGroundImageView.setImage(new Image(Paths.get("src/main/resources/Images/photo20154408488.jpg").toAbsolutePath().toString()));

        mainMenuLabel.setOnMouseClicked(mouseEvent -> {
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

        levelOne.setOnMouseClicked(mouseEvent -> {
            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(Game1.class.getResource("Game_1.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene game1=new Scene(root,800, 500);
            HelloApplication.getMainStage().setScene(game1);

        });

        levelTwo.setOnMouseClicked(mouseEvent -> {
            if(Login.player.getLevel()>=1){
                Parent root;
                FXMLLoader fxmlLoader=new FXMLLoader(Game2.class.getResource("Game_2.fxml"));

                try {
                    root=fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }

                Scene game2=new Scene(root,800, 500);
                HelloApplication.getMainStage().setScene(game2);

            }

            else{
                situationLabel.setText("Sorry! this level : "+2+" is locked");
            }
        });

        levelThree.setOnMouseClicked(mouseEvent -> {
            if(Login.player.getLevel()>=2){
                Parent root;
                FXMLLoader fxmlLoader=new FXMLLoader(Game3.class.getResource("Game_3.fxml"));

                try {
                    root=fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }

                Scene game3=new Scene(root,800, 500);
                HelloApplication.getMainStage().setScene(game3);

            }
            else{
                situationLabel.setText("Sorry! this level : "+3+" is locked");
            }
        });
    }
}
