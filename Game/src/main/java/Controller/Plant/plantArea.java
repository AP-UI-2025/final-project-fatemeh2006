package Controller.Plant;

import Controller.Zombie.ZombieController;
import Model.Zombie.ResistiveZombie.ConeheadZombie;
import Model.Zombie.SimpleZombie.WalkingZombie;
import Model.Zombie.Zombie;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;

public class plantArea extends Thread {
    private final Rectangle targetArea;
    private final ImageView peaShooterImageView;

    public plantArea(Rectangle rectangle,ImageView peaShooterImageView){
        this.targetArea=rectangle;
        this.peaShooterImageView=peaShooterImageView;
    }

    @Override
    public void run(){

        while (true){

            Zombie deletedZombie=null;
            for (Zombie zombie:ZombieController.allZombies){
                if(targetArea.intersects(zombie.getWalkingImageView().localToScene(zombie.getWalkingImageView().getBoundsInLocal())))
                {
                    PeaMove peaMove=new PeaMove(zombie,peaShooterImageView);
                    peaMove.start();
                    deletedZombie=zombie;
                }
            }
            ZombieController.allZombies.remove(deletedZombie);

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }


    }

}
