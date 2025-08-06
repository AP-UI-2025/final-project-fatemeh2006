package org.example.game;


import SQL.SQL;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import javafx.util.Duration;
import java.util.ResourceBundle;

public class Setting implements Initializable {


    @FXML
    private Button mainMenuButton;

    @FXML
    private MediaView mediaView;

    @FXML
    private TextField newUsername;

    @FXML
    private TextField password;

    @FXML
    private Button pauseButton;

    @FXML
    private Button playButton;

    @FXML
    private Button submitButton;

    private static boolean isPlaying=false;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        String path = "src/main/resources/Audios/04. Grasswalk.mp3";
        Media media = new Media(new File(path).toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(media);
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        mediaPlayer.setVolume(0.5);

        mediaView.setMediaPlayer(mediaPlayer);


        playButton.setOnMouseClicked(mouseEvent -> {

            if(!isPlaying){

                mediaPlayer.play();;
                isPlaying=true;
            }
            else{
                mediaPlayer.pause();
                isPlaying=false;
            }
        });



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

        submitButton.setOnMouseClicked(mouseEvent -> {
            SQL.getInstance().changeUsernameAndPassword(newUsername.getText(),password.getText());

        });
    }



}
