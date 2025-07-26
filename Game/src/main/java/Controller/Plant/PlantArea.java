package Controller.Plant;

import Controller.Zombie.ZombieWaves;
import Model.Plant.Plant;
import Model.Plant.WarriorPlant.Day.PeaShooter;
import Model.Zombie.Zombie;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;


public class PlantArea extends Thread {
    private final Rectangle targetArea;
    private final Pane mainPane;
    private final Plant plant;


    public PlantArea(Rectangle rectangle, Plant plant, Pane mainPane){
        this.targetArea=rectangle;
        this.plant = plant;
        this.mainPane=mainPane;
    }

    @Override
    public void run(){

        while (true){


            for (Zombie zombie: ZombieWaves.allZombies){
                if(targetArea.intersects(zombie.getZombieImageView().localToScene(zombie.getZombieImageView().getBoundsInLocal())) && plant.getIsAttacking()==null)
                {
                    plant.setIsAttacking(zombie);
                    PeaMove peaMove=new PeaMove(zombie,(PeaShooter) plant,mainPane);
                    peaMove.start();
                }
            }


            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }


    }

}
