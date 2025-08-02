package org.example.game;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.nio.file.Paths;
import java.util.ResourceBundle;

public class GameOver implements Initializable {

    @FXML
    private ImageView gameOverImageView;

    @FXML
    private Button mainMenuButton;

    private final String gameOverGifPath= Paths.get("src/main/resources/Images/photo20116466708.jpg").toAbsolutePath().toString();
    private final Image gameOverImage=new Image(gameOverGifPath);


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        gameOverImageView.setImage(gameOverImage);
        mainMenuButton.setOnMouseClicked(mouseEvent -> {

        });
    }
}
