package org.example.game;

import Controller.PlayerController;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class Login implements Initializable {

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

            if(password.equals(PlayerController.getInstance().login(username.getText()))){
                situationLabel.setText("you can login :)");
            }

            else{
                situationLabel.setText("your password or username is wrong!");
            }

        });

    }
}
