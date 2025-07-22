package Controller.Plant.SunMakerPlant;

import Controller.Zombie.ZombieController;
import Model.Zombie.ResistiveZombie.ConeheadZombie;
import Model.Zombie.SimpleZombie.WalkingZombie;
import Model.Zombie.Zombie;
import javafx.scene.shape.Rectangle;

import javax.swing.*;
import java.util.ArrayList;

public class PeaMove extends Thread {
    private Rectangle targetArea;

    public PeaMove(Rectangle rectangle){
        this.targetArea=rectangle;
    }

    @Override
    public void run(){
        ArrayList<WalkingZombie> allWalking=new ArrayList<>();
        ArrayList<ConeheadZombie> allConeHead=new ArrayList<>();
        while (true){
            for (Zombie zombie:ZombieController.allZombies){
                if(zombie instanceof WalkingZombie)
                    allWalking.add((WalkingZombie) zombie);
                if(zombie instanceof ConeheadZombie)
                    allConeHead.add((ConeheadZombie) zombie);
            }

            for (WalkingZombie walkingZombie: allWalking){
                if(targetArea.intersects(walkingZombie.getWalkingImageView().localToScene(walkingZombie.getWalkingImageView().getBoundsInLocal())))
                {
                    System.out.println("hello"+walkingZombie.getGifPath());
                }
            }
            for (ConeheadZombie coneheadZombie: allConeHead){
                if(targetArea.intersects(coneheadZombie.getWalkingImageView().localToScene(coneheadZombie.getWalkingImageView().getBoundsInLocal())))
                {
                    System.out.println("hello"+coneheadZombie.getGifPath());
                }
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }


    }

}
