package org.example.game;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.IOException;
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

        backGroundImageView.setImage(new Image(Paths.get("src/main/resources/Images/Selector_main_background.png").toAbsolutePath().toString()));
        backGroundImageView.setPreserveRatio(false);

        if(Login.player!=null)
          nameLabel.setText(Login.player.getUsername());

        dayLabel.setOnMouseClicked(mouseEvent -> {

            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(Day.class.getResource("Day.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene dayScene=new Scene(root,800, 500);
            HelloApplication.getMainStage().setScene(dayScene);


        });

        nightLabel.setOnMouseClicked(mouseEvent -> {
            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(Night.class.getResource("Night.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene nightScene=new Scene(root,800, 500);
            HelloApplication.getMainStage().setScene(nightScene);
        });

        scoreSheetLabel.setOnMouseClicked(mouseEvent -> {

            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(ScoreBoard.class.getResource("ScoreBoard.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene scoreBoardScene=new Scene(root,800, 500);
            HelloApplication.getMainStage().setScene(scoreBoardScene);

        });

        settingLabel.setOnMouseClicked(mouseEvent -> {
            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(Setting.class.getResource("Setting.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene settingBoardScene=new Scene(root,800, 500);
            HelloApplication.getMainStage().setScene(settingBoardScene);
        });
    }


}
