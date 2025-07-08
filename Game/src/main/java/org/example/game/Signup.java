package org.example.game;

import Controller.PlayerController;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.util.ResourceBundle;

public class Signup implements Initializable {

    @FXML
    private TextField password;

    @FXML
    private Button submitButton;

    @FXML
    private TextField username;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        submitButton.setOnMouseClicked(mouseEvent -> {

          PlayerController.getInstance().signup(username.getText(),password.getText());
          //تغییر صفحه

        });

    }
}
