package Model.Zombie.ResistiveZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;
import javafx.scene.image.Image;

import java.nio.file.Paths;

public class ScreenDoorZombie extends ResistiveZombie{

    public ScreenDoorZombie() {
        super(ZombieHealth.HIGH, ZombieSpeed.LOW, 10);
        super.setDay(false);
        super.setWalkingGifPath(Paths.get("src/main/resources/Images/Zombies/ScreenDoorZombie/ScreenDoorZombie.gif").toAbsolutePath().toString());
        super.setEatingGifPath(Paths.get("src/main/resources/Images/Zombies/ScreenDoorZombie/ScreenDoorZombieAttack.gif").toAbsolutePath().toString());
        super.setEatingImage(new Image(super.getEatingGifPath()));
        super.setWalkingImage(new Image(super.getWalkingGifPath()));
        super.getZombieImageView().setImage(super.getWalkingImage());
        super.getZombieImageView().setFitHeight(100);
        super.getZombieImageView().setFitWidth(100);
        super.getZombieImageView().setPreserveRatio(true);
        super.getZombieImageView().setMouseTransparent(false);
    }
}
