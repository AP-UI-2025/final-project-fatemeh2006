package Controller.Plant.SunMakerPlant;

import Controller.Zombie.ZombieController;
import Model.Zombie.SimpleZombie.WalkingZombie;
import Model.Zombie.Zombie;
import javafx.scene.shape.Rectangle;

import javax.swing.*;

public class PeaMove extends Thread {
    private Rectangle targetArea;
    private WalkingZombie walkingZombie;

    public PeaMove(Rectangle rectangle){
        this.targetArea=rectangle;
        this.walkingZombie= (WalkingZombie) ZombieController.allZombies.get(1);
    }

    @Override
    public void run(){
            if(targetArea.intersects(walkingZombie.getWalkingImageView().localToScene(walkingZombie.getWalkingImageView().getBoundsInLocal())))
                {
                    System.out.println("hello");
                }
                else{
                    System.out.println("yes");
                }
    }

}
