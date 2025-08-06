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

public class Night implements Initializable {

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
        backGroundImageView.setImage(new Image(Paths.get("src/main/resources/Images/photo20154420591.jpg").toAbsolutePath().toString()));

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
            if(Login.player.getLevel()>=3){
                Parent root;
                FXMLLoader fxmlLoader=new FXMLLoader(Game4.class.getResource("Game_4.fxml"));

                try {
                    root=fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }

                Scene game4=new Scene(root,800, 500);
                HelloApplication.getMainStage().setScene(game4);
            }

            else{
                situationLabel.setText("Sorry! this level: "+1+" is locked");
            }

        });

        levelTwo.setOnMouseClicked(mouseEvent -> {
            if(Login.player.getLevel()>=4){
                Parent root;
                FXMLLoader fxmlLoader=new FXMLLoader(Game5.class.getResource("Game_5.fxml"));

                try {
                    root=fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }

                Scene game5=new Scene(root,800, 500);
                HelloApplication.getMainStage().setScene(game5);

            }

            else{
                situationLabel.setText("Sorry! this level : "+2+" is locked");
            }

        });

        levelThree.setOnMouseClicked(mouseEvent -> {
            if(Login.player.getLevel()>=5){
                Parent root;
                FXMLLoader fxmlLoader=new FXMLLoader(Game6.class.getResource("Game_6.fxml"));

                try {
                    root=fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }

                Scene game6=new Scene(root,800, 500);
                HelloApplication.getMainStage().setScene(game6);

            }

            else{
                situationLabel.setText("Sorry! this level : "+3+" is locked");
            }
        });
    }
}
