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
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class Signup implements Initializable {

    @FXML
    private TextField password;

    @FXML
    private Button submitButton;

    @FXML
    private TextField username;

    @FXML
    private Label situationLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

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

                Scene homeScene=new Scene(root,885, 680);
                HelloApplication.getMainStage().setScene(homeScene);

            }


        });

    }
}
