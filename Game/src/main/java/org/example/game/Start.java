package org.example.game;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.ResourceBundle;

public class Start implements Initializable {

    @FXML
    private ImageView backGround;
    @FXML
    private Button loginButton;
    @FXML
    private Button signupButton;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    Image backGroundImage=new Image(Paths.get("src/main/resources/Images/Start/photo20146027343.jpg").toAbsolutePath().toString());
        backGround.setImage(backGroundImage);
        backGround.setPreserveRatio(false);

        loginButton.setOnMouseClicked(mouseEvent -> {

            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(Login.class.getResource("Login.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene loginScene=new Scene(root,800, 500);
            HelloApplication.getMainStage().setScene(loginScene);

        });

        signupButton.setOnMouseClicked(mouseEvent -> {

            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(Signup.class.getResource("Signup.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene signupScene=new Scene(root,800, 500);
            HelloApplication.getMainStage().setScene(signupScene);

        });

    }
}
