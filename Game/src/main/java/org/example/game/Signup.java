package org.example.game;

import Controller.PlayerController;
import SQL.SQL;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.sql.SQLException;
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

            try {
                System.out.println(SQL.getInstance().countPlayers());
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }

            //PlayerController.getInstance().signup(username.getText(),password.getText());
          //situationLabel.setText("It is done :)");

          //تغییر صفحه

        });

    }
}
