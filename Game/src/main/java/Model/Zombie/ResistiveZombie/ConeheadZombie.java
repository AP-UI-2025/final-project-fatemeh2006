package Model.Zombie.ResistiveZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.nio.file.Paths;

public class ConeheadZombie extends ResistiveZombie {

    public ConeheadZombie() {
        super(ZombieHealth.MID, ZombieSpeed.LOW, 20);
        super.setDay(true);
        super.setGifPath(Paths.get("src/main/resources/Images/ConeheadZombie.gif").toAbsolutePath().toString());
        super.setWalkingImage(new Image(super.getGifPath()));
        super.getWalkingImageView().setImage(super.getWalkingImage());
        super.getWalkingImageView().setFitHeight(60);
        super.getWalkingImageView().setFitWidth(60);
        super.getWalkingImageView().setPreserveRatio(true);
        super.getWalkingImageView().setMouseTransparent(false);
    }

}