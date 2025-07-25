package Model.Zombie.SimpleZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.nio.file.Paths;

public class WalkingZombie extends SimpleZombie{

    public WalkingZombie() {
        super(ZombieHealth.LOW, ZombieSpeed.LOW, 10);
        super.setDay(true);
        super.setGifPath(Paths.get("src/main/resources/Images/animation.gif").toAbsolutePath().toString());
        super.setWalkingImage(new Image(super.getGifPath()));
        super.getWalkingImageView().setImage(super.getWalkingImage());
        super.getWalkingImageView().setFitHeight(100);
        super.getWalkingImageView().setFitWidth(100);
        super.getWalkingImageView().setPreserveRatio(true);
        super.getWalkingImageView().setMouseTransparent(false);
    }

}
