package Controller.Plant.SunMakerPlant;

import Controller.Zombie.ZombieController;
import Model.Zombie.ResistiveZombie.ConeheadZombie;
import Model.Zombie.SimpleZombie.WalkingZombie;
import Model.Zombie.Zombie;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;

public class plantArea extends Thread {
    private Rectangle targetArea;
    private ImageView peaShooterImageView;

    public plantArea(Rectangle rectangle,ImageView peaShooterImageView){
        this.targetArea=rectangle;
        this.peaShooterImageView=peaShooterImageView;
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
                    PeaMove peaMove=new PeaMove(walkingZombie.getWalkingImageView(),peaShooterImageView);
                    peaMove.start();
                }
            }
            for (ConeheadZombie coneheadZombie: allConeHead){
                if(targetArea.intersects(coneheadZombie.getWalkingImageView().localToScene(coneheadZombie.getWalkingImageView().getBoundsInLocal())))
                {
                    PeaMove peaMove=new PeaMove(coneheadZombie.getWalkingImageView(),peaShooterImageView);
                    peaMove.start();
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
