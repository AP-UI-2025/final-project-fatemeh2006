package Controller;

import Model.Sun.Sun;
import javafx.animation.Animation;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import org.example.game.Game1;

public class SunController extends Thread{

    private final ImageView sunImageView;
    private final Sun sun;
    private final TranslateTransition transition;
    private final double x;
    private final double y;

    public SunController(ImageView sunImageView){
        this.sunImageView=sunImageView;
        x=sunImageView.getLayoutX();
        y=sunImageView.getLayoutY();
        sun=new Sun();
        transition = new TranslateTransition();
        transition.setCycleCount(Animation.INDEFINITE);
        transition.setDuration(Duration.millis(20000));
        transition.setNode(sunImageView);
        transition.setByY(500);
    }

    @Override
    public void run(){

        while(true){
            try {
                Thread.sleep(20000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            sunMovement();
            sunImageView.setVisible(true);
            transition.play();

        }

    }

    private void sunMovement(){
        sunImageView.setImage(sun.getSunImage());
        transition.play();

        sunImageView.setOnMouseClicked(mouseEvent -> {
            sunImageView.setVisible(false);
            transition.stop();
            transition.setFromX(x);
            transition.setFromY(y);
            Game1.sunScoreCount+=25;
        });

        }

        public static void increaseSunScore(Label sunScoreLabel){
            new Thread(()->{
                while (true){
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    Platform.runLater(() -> {
                        sunScoreLabel.setText(String.valueOf(Game1.sunScoreCount));
                    });
                }

            }).start();
        }
    }

