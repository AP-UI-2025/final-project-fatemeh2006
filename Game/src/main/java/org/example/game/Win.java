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

public class Win implements Initializable {

    @FXML
    private ImageView backGroundImageView;

    @FXML
    private Button mainMenuButton;

    private final String backGroundGifPath= Paths.get("src/main/resources/Images/apps.4851.68871528329885281.e03a829d-faa0-4a31-a5d8-785bb8b52288.jpg").toAbsolutePath().toString();
    private final Image backGroundImage=new Image(backGroundGifPath);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        backGroundImageView.setImage(backGroundImage);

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
