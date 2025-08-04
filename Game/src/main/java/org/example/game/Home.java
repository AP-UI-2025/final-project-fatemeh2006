package org.example.game;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.nio.file.Paths;
import java.util.ResourceBundle;

public class Home implements Initializable {

    @FXML
    private ImageView backGroundImageView;

    @FXML
    private Label dayLabel;

    @FXML
    private Label nameLabel;

    @FXML
    private Label nightLabel;

    @FXML
    private Label scoreSheetLabel;

    @FXML
    private Label settingLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        backGroundImageView.setImage(new Image(Paths.get("src/main/resources/Images/photo20147708051.jpg").toAbsolutePath().toString()));
        backGroundImageView.setPreserveRatio(false);

        if(Login.player!=null)
          nameLabel.setText(Login.player.getUsername());

        dayLabel.setOnMouseClicked(mouseEvent -> {

        });

        nightLabel.setOnMouseClicked(mouseEvent -> {

        });

        scoreSheetLabel.setOnMouseClicked(mouseEvent -> {

        });

        settingLabel.setOnMouseClicked(mouseEvent -> {

        });
    }


}
