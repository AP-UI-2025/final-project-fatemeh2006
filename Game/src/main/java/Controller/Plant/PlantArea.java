package Controller.Plant;

import Controller.Zombie.ZombieWaves;
import Model.Plant.ExplosivePlant.Day.CherryBomb;
import Model.Plant.Plant;
import Model.Plant.WarriorPlant.WarriorPlant;
import Model.Zombie.Zombie;
import javafx.animation.PauseTransition;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;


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


            if(plant instanceof WarriorPlant){
                for (Zombie zombie: ZombieWaves.allZombies){
                    if(targetArea.intersects(zombie.getZombieImageView().localToScene(zombie.getZombieImageView().getBoundsInLocal())) && plant.getIsAttacking()==null)
                    {
                        plant.setIsAttacking(zombie);
                        PeaMove peaMove=new PeaMove(zombie,plant,mainPane);
                        peaMove.start();
                    }
                }
            }

            if(plant instanceof CherryBomb){
                for (Zombie zombie:ZombieWaves.allZombies){
                    if(targetArea.intersects(zombie.getZombieImageView().localToScene(zombie.getZombieImageView().getBoundsInLocal()))){
                       PlantController.getInstance().explode(mainPane,plant,zombie);
                    }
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
