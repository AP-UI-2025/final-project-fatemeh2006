package Model.Plant.WarriorPlant.Day;

import Model.Plant.WarriorPlant.Ball;
import Model.Plant.WarriorPlant.OffensePower;
import Model.Plant.WarriorPlant.OffenseSpeed;
import Model.Plant.WarriorPlant.WarriorPlant;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.nio.file.Paths;

public class PeaShooter extends WarriorPlant {

    public PeaShooter() {
        super("Peashooter",100, OffensePower.MID, OffenseSpeed.MID, Ball.NORMAL);
        super.setDay(true);
        super.setPlantGifPath(Paths.get("src/main/resources/Images/Plants/Peashooter/Peashooter.gif").toAbsolutePath().toString());
        super.setPlantImage(new Image (super.getPlantGifPath()));
        super.getPlantImageView().setImage(super.getPlantImage());
        super.getPlantImageView().setFitWidth(70);
        super.getPlantImageView().setFitHeight(80);

    }

}
