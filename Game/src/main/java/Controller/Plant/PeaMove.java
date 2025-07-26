package Controller.Plant;

import Controller.Zombie.ZombieController;
import Model.Plant.Plant;
import Model.Plant.WarriorPlant.WarriorPlant;
import Model.Zombie.Zombie;
import javafx.animation.Animation;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.util.Duration;


public class PeaMove extends Thread {
    private final Plant plant;
    private final Zombie zombie;
    private final Pane cell;

    public PeaMove(Zombie zombie, Plant plant, Pane cell) {
        this.plant = plant;
        this.zombie=zombie;
        this.cell = cell;
    }

    @Override
    public void run() {



        WarriorPlant warriorPlant=(WarriorPlant) plant;

        Circle pea=new Circle();
        pea.setRadius(10);
        pea.setFill(warriorPlant.getBallType().getColor());

        Platform.runLater(() -> {
            cell.getChildren().add(pea);
            TranslateTransition transition = new TranslateTransition();
            transition.setCycleCount(Animation.INDEFINITE);
            transition.setDuration(Duration.millis(1500));
            transition.setNode(pea);
            transition.setFromY(plant.getPlantImageView().getLayoutY() - 22);
            transition.setFromX(plant.getPlantImageView().getLayoutX() +22);
            transition.play();

            Thread threadUpper = new Thread(() -> {
                while (!Thread.currentThread().isInterrupted()) {
                    double deltaX = Math.abs(zombie.getZombieImageView().localToScene(0, 0).getX() - pea.localToScene(0, 0).getX());

                    Platform.runLater(() -> {
                        transition.stop();
                        transition.setByX(deltaX);
                        transition.play();
                    });

                    if ((int) deltaX < 25) {
                        pea.setVisible(false);
                        transition.stop();

                        ZombieController.getInstance().eatPlant(zombie, cell, plant.getPlantImageView());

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

                    pea.setVisible(false);
                    transition.stop();

                    ZombieController.getInstance().killZombie(cell,zombie, plant);

                }
            }).start();

        });
    }
}