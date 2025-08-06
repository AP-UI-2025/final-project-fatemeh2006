package org.example.game;

import Controller.PlayerController;
import Model.Plant.DefensivePlant.WallNut;
import Model.Plant.ExplosivePlant.Day.CherryBomb;
import Model.Plant.ExplosivePlant.Night.DoomShroom;
import Model.Plant.ExplosivePlant.Night.IceShroom;
import Model.Plant.SunMakerPlant.Night.BigSunShroom;
import Model.Plant.WarriorPlant.Day.Repeater;
import Model.Plant.WarriorPlant.Day.SnowPea;
import Model.Plant.WarriorPlant.Night.FumeShroom;
import Model.Plant.WarriorPlant.Night.PuffShroom;
import Model.Plant.WarriorPlant.Night.ScaredyShroom;
import Model.Player;
import SQL.SQL;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import java.sql.ResultSet;
import java.util.ResourceBundle;

public class Login implements Initializable {

    public static Player player;

    @FXML
    private ImageView backGroundImageView;

    @FXML
    private TextField password;

    @FXML
    private Label situationLabel;

    @FXML
    private Button submitButton;

    @FXML
    private TextField username;;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        backGroundImageView.setImage(new Image(Paths.get("src/main/resources/Images/pvz2-ea-hero-pvz2-xl.jpg.adapt.crop16x9.1023w.jpg").toAbsolutePath().toString()));
        backGroundImageView.setPreserveRatio(false);

        submitButton.setOnMouseClicked(mouseEvent -> {

            if(PlayerController.getInstance().login(username.getText(),password.getText())){
                situationLabel.setText("you can login :)");
                player=new Player(username.getText(),password.getText());

               PlayerController.getInstance().setPlayer(player,username.getText());

                Parent root;
                FXMLLoader fxmlLoader=new FXMLLoader(Home.class.getResource("Home.fxml"));

                try {
                    root=fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }

                Scene homeScene=new Scene(root,800, 500);
                HelloApplication.getMainStage().setScene(homeScene);

            }

            else{
                situationLabel.setText("your password or username is wrong!");
            }

        });

    }
}
