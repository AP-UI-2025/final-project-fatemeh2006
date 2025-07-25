package Controller.Plant.SunMakerPlant;

import Controller.Zombie.ZombieController;
import Model.Zombie.ResistiveZombie.ConeheadZombie;
import Model.Zombie.SimpleZombie.WalkingZombie;
import Model.Zombie.Zombie;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;

public class plantArea extends Thread {
    private Rectangle targetArea;
    private ImageView peaShooterImageView;
    private Pane mainPane;
    public static ArrayList<WalkingZombie> allWalking=new ArrayList<>();
    public static ArrayList<ConeheadZombie> allConeHead=new ArrayList<>();

    public plantArea(Rectangle rectangle,ImageView peaShooterImageView,Pane mainPane){
        this.targetArea=rectangle;
        this.peaShooterImageView=peaShooterImageView;
        this.mainPane=mainPane;
    }

    @Override
    public void run(){

        while (true){
            for (Zombie zombie:ZombieController.allZombies){
                if(zombie instanceof WalkingZombie && !allWalking.contains((WalkingZombie) zombie))
                    allWalking.add((WalkingZombie) zombie);
                if(zombie instanceof ConeheadZombie && !allConeHead.contains((ConeheadZombie) zombie))
                    allConeHead.add((ConeheadZombie) zombie);
            }

            WalkingZombie deletedWalkingZombie=null;
            for (WalkingZombie walkingZombie: allWalking){
                if(targetArea.intersects(walkingZombie.getWalkingImageView().localToScene(walkingZombie.getWalkingImageView().getBoundsInLocal())))
                {
                    PeaMove peaMove=new PeaMove(walkingZombie.getWalkingImageView(),peaShooterImageView,mainPane);
                    peaMove.start();
                    deletedWalkingZombie=walkingZombie;
                    ZombieController.allZombies.remove(walkingZombie);
                }
            }
            allWalking.remove(deletedWalkingZombie);

            ConeheadZombie deletedConeheadZombie=null;
            for (ConeheadZombie coneheadZombie: allConeHead){
                if(targetArea.intersects(coneheadZombie.getWalkingImageView().localToScene(coneheadZombie.getWalkingImageView().getBoundsInLocal())))
                {
                    PeaMove peaMove=new PeaMove(coneheadZombie.getWalkingImageView(),peaShooterImageView,mainPane);
                    peaMove.start();
                    deletedConeheadZombie=coneheadZombie;
                    ZombieController.allZombies.remove(coneheadZombie);
                }
            }
            allConeHead.remove(deletedConeheadZombie);

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }


    }

}
