package Controller.Plant;

import Controller.Zombie.ZombieWaves;
import Model.Zombie.Zombie;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;


public class plantArea extends Thread {
    private final Rectangle targetArea;
    private final ImageView peaShooterImageView;
    private final Pane mainPane;

    public plantArea(Rectangle rectangle,ImageView peaShooterImageView,Pane mainPane){
        this.targetArea=rectangle;
        this.peaShooterImageView=peaShooterImageView;
        this.mainPane=mainPane;
    }

    @Override
    public void run(){

        while (true){

            Zombie deletedZombie=null;
            for (Zombie zombie: ZombieWaves.allZombies){
                if(targetArea.intersects(zombie.getZombieImageView().localToScene(zombie.getZombieImageView().getBoundsInLocal())))
                {
                    PeaMove peaMove=new PeaMove(zombie,peaShooterImageView,mainPane);
                    peaMove.start();
                    deletedZombie=zombie;
                }
            }
            ZombieWaves.allZombies.remove(deletedZombie);

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }


    }

}
