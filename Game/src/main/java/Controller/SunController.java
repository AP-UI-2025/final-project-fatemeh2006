package Controller;

import Model.Sun.Sun;
import javafx.animation.Animation;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import org.example.game.*;

public class SunController extends Thread{

    private final ImageView sunImageView;
    private final Sun sun;
    private final TranslateTransition transition;
    private final double x;
    private final double y;
    private final int level;

    public SunController(ImageView sunImageView,int level){
        this.sunImageView=sunImageView;
        x=sunImageView.getLayoutX();
        y=sunImageView.getLayoutY();
        sun=new Sun();
        transition = new TranslateTransition();
        transition.setCycleCount(Animation.INDEFINITE);
        transition.setDuration(Duration.millis(20000));
        transition.setNode(sunImageView);
        transition.setByY(500);
        this.level=level;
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

            if(level==1)
                Game1.sunScoreCount+=25;
            if(level==2)
                Game2.sunScoreCount+=25;
            if(level==3)
                Game3.sunScoreCount+=25;
        });

        }

        public static void increaseSunScore(Label sunScoreLabel,int level){
            new Thread(()->{
                while (true){
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    Platform.runLater(() -> {
                        if(level==1)
                            sunScoreLabel.setText(String.valueOf(Game1.sunScoreCount));
                        if(level==2)
                            sunScoreLabel.setText(String.valueOf(Game2.sunScoreCount));
                        if(level==3)
                            sunScoreLabel.setText(String.valueOf(Game3.sunScoreCount));
                        if(level==4)
                            sunScoreLabel.setText(String.valueOf(Game4.sunScoreCount));
                        if(level==5)
                            sunScoreLabel.setText(String.valueOf(Game5.sunScoreCount));
                        if(level==6)
                            sunScoreLabel.setText(String.valueOf(Game6.sunScoreCount));
                    });
                }

            }).start();
        }

    }

