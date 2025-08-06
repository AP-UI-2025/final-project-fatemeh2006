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

public class GameOver implements Initializable {

    @FXML
    private ImageView ateImageView;

    @FXML
    private ImageView gameOverImageView;

    @FXML
    private Button mainMenuButton;


    private final String gameOverGifPath= Paths.get("src/main/resources/Images/editorial-zombie-hand-xl.png.adapt.crop16x9.320w.png").toAbsolutePath().toString();
    private final Image gameOverImage=new Image(gameOverGifPath);

    private final String ateGifPath= Paths.get("src/main/resources/Images/gameOver.png").toAbsolutePath().toString();
    private final Image ateImage=new Image(ateGifPath);


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        gameOverImageView.setImage(gameOverImage);
        ateImageView.setImage(ateImage);
        mainMenuButton.setOnMouseClicked(mouseEvent -> {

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
    }
}
