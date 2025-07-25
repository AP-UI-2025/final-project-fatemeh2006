package Controller.Zombie;

import Model.Zombie.Zombie;
import javafx.animation.PauseTransition;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class ZombieController {
    private static ZombieController instance;

    private ZombieController(){

    }

    public static ZombieController getInstance(){
        if(instance==null)
            instance=new ZombieController();
        return instance;
    }

    public void eatPlant(Zombie zombie, Pane mainPane, ImageView peaShooter){
        zombie.getZombieTransition().stop();
        zombie.getZombieImageView().setImage(zombie.getEatingImage());

        PauseTransition pause=new PauseTransition(Duration.seconds(zombie.getPowerToDestroyPlant()));
        pause.play();

        pause.setOnFinished(actionEvent -> {
            mainPane.getChildren().remove(peaShooter);
            zombie.getZombieImageView().setImage(zombie.getWalkingImage());
            zombie.getZombieTransition().play();

        });
    }

}
