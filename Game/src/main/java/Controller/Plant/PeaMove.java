package Controller.Plant;

import Model.Zombie.Zombie;
import javafx.animation.Animation;
import javafx.animation.PauseTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;


public class PeaMove extends Thread {
    private final ImageView peaShooter;
    private final Zombie zombie;

    public PeaMove(Zombie zombie,ImageView peaShooter) {
        this.peaShooter=peaShooter;
        this.zombie=zombie;
    }

    @Override
    public void run() {
        Circle Pea = new Circle();
        Pea.setFill(Color.LAWNGREEN);
        Pea.setRadius(10);

        Pane mainPane = (Pane) peaShooter.getParent();

        Platform.runLater(() -> {
            mainPane.getChildren().add(Pea);
            TranslateTransition transition = new TranslateTransition();
            transition.setCycleCount(Animation.INDEFINITE);
            transition.setDuration(Duration.millis(1500));
            transition.setNode(Pea);
            transition.setFromY(peaShooter.getLayoutY() - 18);
            transition.setFromX(peaShooter.getLayoutX() +5);
            transition.play();



            Thread threadUpper = new Thread(() -> {
                while (!Thread.currentThread().isInterrupted()) {
                    double deltaX = Math.abs(zombie.getZombieImageView().localToScene(0, 0).getX() - Pea.localToScene(0, 0).getX());

                    Platform.runLater(() -> {
                        transition.stop();
                        transition.setByX(deltaX);
                        transition.play();
                    });

                    if ((int) deltaX < 25) {
                        Pea.setVisible(false);
                        transition.stop();

                        zombie.getZombieTransition().stop();
                        zombie.getZombieImageView().setImage(zombie.getEatingImage());

                        PauseTransition pause=new PauseTransition(Duration.seconds(zombie.getPowerToDestroyPlant()));
                        pause.play();

                        pause.setOnFinished(actionEvent -> {
                            mainPane.getChildren().remove(peaShooter);
                            zombie.getZombieImageView().setImage(zombie.getWalkingImage());
                            zombie.getZombieTransition().play();

                        });

                        break;
                    }

                    try {
                        Thread.sleep(1650);
                    } catch (InterruptedException e) {
                        // این خط مهم است، می‌گوییم ترد توسط interrupt متوقف شده است
                        Thread.currentThread().interrupt(); // مجدداً علامت‌گذاری می‌کنیم
                        break; // حلقه را ترک می‌کنیم
                    }
                }
            });
            threadUpper.start();


            new Thread(() -> {
                try {
                    Thread.sleep(1650L *(zombie.getZombieHealth().getPeaCount()));
                    //کاملا بر اساس سلامتی هر زامبی تنظیم میشود!
                } catch (InterruptedException e) {

                }
                if (threadUpper != null && threadUpper.isAlive()) {
                    threadUpper.interrupt();

                    transition.stop();
                    Pea.setVisible(false);

                    mainPane.getChildren().remove(zombie.getZombieImageView());
                    zombie.getZombieImageView().setVisible(false);
                    zombie.getZombieTransition().stop();

                }
            }).start();

        });
    }
}