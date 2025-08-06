package Model.Zombie.SpecialZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;
import javafx.scene.image.Image;

import java.nio.file.Paths;

public class SecondNewspaperZombie extends SpecialZombie{
    public SecondNewspaperZombie() {
        super(ZombieHealth.MID, ZombieSpeed.HIGH, 30, "specialPower", "resistance");
        super.setDay(false);
        super.setWalkingGifPath(Paths.get("src/main/resources/Images/Zombies/SecondNewspaperZombie/HeadWalk0.gif").toAbsolutePath().toString());
        super.setEatingGifPath(Paths.get("src/main/resources/Images/Zombies/SecondNewspaperZombie/HeadAttack0.gif").toAbsolutePath().toString());
        super.setEatingImage(new Image(super.getEatingGifPath()));
        super.setWalkingImage(new Image(super.getWalkingGifPath()));
        super.getZombieImageView().setImage(super.getWalkingImage());
        super.getZombieImageView().setFitHeight(100);
        super.getZombieImageView().setFitWidth(100);
        super.getZombieImageView().setPreserveRatio(true);
        super.getZombieImageView().setMouseTransparent(false);
    }
}
