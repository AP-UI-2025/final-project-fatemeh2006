package Model.Zombie.SpecialZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;
import javafx.scene.image.Image;

import java.nio.file.Paths;

public class FirstNewspaperZombie extends SpecialZombie {
    public FirstNewspaperZombie() {
        super(ZombieHealth.MID, ZombieSpeed.LOW, 30, "specialPower", "resistance");
        super.setDay(false);
        super.setWalkingGifPath(Paths.get("src/main/resources/Images/Zombies/FirstNewspaperZombie/HeadWalk1.gif").toAbsolutePath().toString());
        super.setEatingGifPath(Paths.get("src/main/resources/Images/Zombies/FirstNewspaperZombie/HeadAttack1.gif").toAbsolutePath().toString());
        super.setEatingImage(new Image(super.getEatingGifPath()));
        super.setWalkingImage(new Image(super.getWalkingGifPath()));
        super.getZombieImageView().setImage(super.getWalkingImage());
        super.getZombieImageView().setFitHeight(120);
        super.getZombieImageView().setFitWidth(120);
        super.getZombieImageView().setPreserveRatio(true);
        super.getZombieImageView().setMouseTransparent(false);
    }

}
