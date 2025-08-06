package org.example.game;

import Controller.PlayerController;
import Model.Player;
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
import java.util.ResourceBundle;

public class Signup implements Initializable {


    @FXML
    private ImageView backgroundImageView;

    @FXML
    private TextField password;

    @FXML
    private Label situationLabel;

    @FXML
    private Button submitButton;

    @FXML
    private TextField username;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        backgroundImageView.setImage(new Image(Paths.get("src/main/resources/Images/plants-vs-zombies-garden-warefare-keyart.jpg.adapt.crop1x1.767p.jpg").toAbsolutePath().toString()));
        backgroundImageView.setPreserveRatio(false);

        submitButton.setOnMouseClicked(mouseEvent -> {

            String result=PlayerController.getInstance().signup(username.getText(),password.getText());
            situationLabel.setText(result);

            if(result.equals("It is done successfully!")){

                Login.player=new Player(username.getText(),password.getText());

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


        });

    }
}
