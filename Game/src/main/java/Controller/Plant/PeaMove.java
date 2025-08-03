package Controller.Plant;


import Model.Plant.Plant;
import Model.Plant.WarriorPlant.Night.FumeShroom;
import Model.Plant.WarriorPlant.Night.PuffShroom;
import Model.Plant.WarriorPlant.Night.ScaredyShroom;
import Model.Plant.WarriorPlant.WarriorPlant;
import Model.Zombie.ResistiveZombie.ScreenDoorZombie;
import Model.Zombie.Zombie;
import Model.Zombie.ZombieHealth;
import javafx.animation.Animation;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

import java.util.Set;

public class PeaMove extends Thread {
    private final Plant plant;
    private final Zombie zombie;
    private final Pane cell;
    private final Set<Zombie> allZombies;

    public PeaMove(Zombie zombie, Plant plant, Pane cell, Set<Zombie> allZombies) {
        this.plant = plant;
        this.zombie=zombie;
        this.cell = cell;
        this.allZombies=allZombies;
    }

    @Override
    public void run() {

        WarriorPlant warriorPlant=(WarriorPlant) plant;

        Circle pea=new Circle();
        pea.setRadius(10);
        pea.setFill(warriorPlant.getBallType().getColor());

        Platform.runLater(() -> {
            boolean[] isStopped = {false};
            cell.getChildren().add(pea);
            TranslateTransition transition = new TranslateTransition();
            transition.setCycleCount(Animation.INDEFINITE);
            transition.setDuration(Duration.millis(warriorPlant.getOffenseSpeed().getMilliDuration()));
            transition.setNode(pea);
            transition.setFromX(plant.getPlantImageView().getLayoutX() +28);

            if(plant instanceof PuffShroom)
                transition.setFromY(plant.getPlantImageView().getLayoutY()+20);

            else if(plant instanceof FumeShroom)
            {
                transition.setFromY(plant.getPlantImageView().getLayoutY()-19);
                if(zombie instanceof ScreenDoorZombie)
                    zombie.setZombieHealth(ZombieHealth.LOW);
            }

            else if(plant instanceof ScaredyShroom)
                transition.setFromY(plant.getPlantImageView().getLayoutY()+10);

            else
                transition.setFromY(plant.getPlantImageView().getLayoutY() -22);


            transition.play();
            System.out.println("java");


            PlantController.getInstance().attackZombie(zombie,pea,transition,cell,plant,warriorPlant,isStopped,allZombies);

        });
    }
}