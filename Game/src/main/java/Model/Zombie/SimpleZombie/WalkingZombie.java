package Model.Zombie.SimpleZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;
import javafx.scene.image.Image;

import java.nio.file.Paths;

public class WalkingZombie extends SimpleZombie{

    public WalkingZombie() {
        super(ZombieHealth.LOW, ZombieSpeed.LOW, 10);
        super.setDay(true);
        super.setWalkingGifPath(Paths.get("src/main/resources/Images/animation.gif").toAbsolutePath().toString());
        super.setEatingGifPath(Paths.get("src/main/resources/Images/zombi_con_cono.gif").toAbsolutePath().toString());
        super.setEatingImage(new Image(super.getEatingGifPath()));
        super.setWalkingImage(new Image(super.getWalkingGifPath()));
        super.getZombieImageView().setImage(super.getWalkingImage());
        super.getZombieImageView().setFitHeight(100);
        super.getZombieImageView().setFitWidth(100);
        super.getZombieImageView().setPreserveRatio(true);
        super.getZombieImageView().setMouseTransparent(false);
    }

}
