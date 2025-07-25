package Model.Zombie.ResistiveZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;
import javafx.scene.image.Image;

import java.nio.file.Paths;

public class ConeheadZombie extends ResistiveZombie {

    public ConeheadZombie() {
        super(ZombieHealth.MID, ZombieSpeed.LOW, 20);
        super.setDay(true);
        super.setWalkingGifPath(Paths.get("src/main/resources/Images/ConeheadZombie.gif").toAbsolutePath().toString());
        super.setEatingGifPath(Paths.get("src/main/resources/Images/zombi_con_cono.gif").toAbsolutePath().toString());
        super.setEatingImage(new Image(super.getEatingGifPath()));
        super.setWalkingImage(new Image(super.getWalkingGifPath()));
        super.getZombieImageView().setImage(super.getWalkingImage());
        super.getZombieImageView().setFitHeight(60);
        super.getZombieImageView().setFitWidth(60);
        super.getZombieImageView().setPreserveRatio(true);
        super.getZombieImageView().setMouseTransparent(false);
    }

}