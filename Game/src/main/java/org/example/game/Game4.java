package org.example.game;

import Model.BackYard.BackYard;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.nio.file.Paths;
import java.util.ResourceBundle;

public class Game4 implements Initializable {

    @FXML
    private ImageView backYardImageView;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        BackYard backYard=new BackYard();

        backYardImageView.setImage(backYard.getNightImage());
    }
}
