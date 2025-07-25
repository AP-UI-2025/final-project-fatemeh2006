package Controller.Plant.SunMakerPlant;

import Controller.Zombie.ZombieController;
import Model.Zombie.SimpleZombie.WalkingZombie;
import javafx.animation.Animation;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;
import org.example.game.Game1;


public class PeaMove extends Thread {


    private ImageView peaShooter;
    private ImageView zombie;

    public PeaMove(ImageView zombie,ImageView peaShooter,Pane mainPane) {

        this.peaShooter=peaShooter;
        this.zombie=zombie;


    }

    @Override
    public void run() {
        Circle Pea = new Circle();
        Pea.setFill(Color.LAWNGREEN);
        Pea.setRadius(10);

        Pane newPane = (Pane) peaShooter.getParent();

        Platform.runLater(() -> {
            newPane.getChildren().add(Pea);
            TranslateTransition transition = new TranslateTransition();
            transition.setCycleCount(Animation.INDEFINITE);
            transition.setDuration(Duration.millis(1500));
            transition.setNode(Pea);
            transition.setFromY(peaShooter.getLayoutY() - 18);
            transition.setFromX(peaShooter.getLayoutX() +5);
            transition.play();


            new Thread(() -> {
                while (true) {
                    double deltaX = Math.abs(zombie.localToScene(0, 0).getX() - Pea.localToScene(0, 0).getX());

                    Platform.runLater(() -> {
                        transition.stop();
                        transition.setByX(deltaX);
                        transition.play();
                    });

                    if((int)deltaX<25) {
                        Pea.setVisible(false);
                        transition.stop();
                        break;
                    }


                    try {
                        Thread.sleep(1650);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }


                }
            }).start();

        });
    }
}