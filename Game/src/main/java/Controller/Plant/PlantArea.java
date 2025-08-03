package Controller.Plant;

import Controller.Zombie.ZombieWaves;
import Model.Plant.ExplosivePlant.Day.CherryBomb;
import Model.Plant.Plant;
import Model.Plant.WarriorPlant.WarriorPlant;
import Model.Zombie.Zombie;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

import java.util.HashSet;
import java.util.Set;


public class PlantArea extends Thread {
    private final Rectangle targetArea;
    private final Pane cell;
    private final Plant plant;
    private final Set<Zombie> allZombies;


    public PlantArea(Rectangle rectangle, Plant plant, Pane cell, Set<Zombie> allZombies){
        this.targetArea=rectangle;
        this.plant = plant;
        this.cell = cell;
        this.allZombies=allZombies;
    }

    @Override
    public void run(){

        while (true){

            if(plant.isKilled())
                break;

            if(plant instanceof WarriorPlant){
                for (Zombie zombie: allZombies){
                    if(targetArea.intersects(zombie.getZombieImageView().localToScene(zombie.getZombieImageView().getBoundsInLocal())) && plant.getIsAttacking()==null)
                    {
                        plant.setIsAttacking(zombie);
                        PeaMove peaMove=new PeaMove(zombie,plant, cell,allZombies);
                        peaMove.start();
                    }
                }
            }

            if(plant instanceof CherryBomb){

                boolean isZombieInRegain=false;

                for (Zombie zombie: allZombies){
                    if(targetArea.intersects(zombie.getZombieImageView().localToScene(zombie.getZombieImageView().getBoundsInLocal()))){
//                        ColorAdjust colorAdjust=new ColorAdjust();
//                        colorAdjust.setHue(-1);
//                        colorAdjust.setSaturation(0.5);
//                        colorAdjust.setBrightness(0);
//                        zombie.getZombieImageView().setEffect(colorAdjust);
                      PlantController.getInstance().explode(cell,plant,zombie,allZombies);
                       isZombieInRegain=true;
                    }
                }
                if(!isZombieInRegain){
                   PlantController.getInstance().disappearPlant(cell,plant);
                }
                break;
            }



            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }


    }

}
