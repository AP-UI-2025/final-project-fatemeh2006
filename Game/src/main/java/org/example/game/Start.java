package org.example.game;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.nio.file.Paths;
import java.util.ResourceBundle;

public class Start implements Initializable {

    @FXML
    private ImageView backGround;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
    Image backGroundImage=new Image(Paths.get("src/main/resources/Images/Untitled.png").toAbsolutePath().toString());
        backGround.setImage(backGroundImage);
        backGround.setPreserveRatio(true);

        System.out.println("hello");

    }
}
