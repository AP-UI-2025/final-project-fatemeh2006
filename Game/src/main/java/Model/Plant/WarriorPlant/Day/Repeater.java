package Model.Plant.WarriorPlant.Day;

import Model.Plant.WarriorPlant.Ball;
import Model.Plant.WarriorPlant.OffensePower;
import Model.Plant.WarriorPlant.OffenseSpeed;
import Model.Plant.WarriorPlant.WarriorPlant;
import javafx.scene.image.Image;

import java.nio.file.Paths;

public class Repeater extends WarriorPlant {

    public Repeater() {
        super("Repeater", 200, OffensePower.HIGH, OffenseSpeed.HIGH, Ball.doubleNORMAL);
        super.setDay(true);
        super.setPlantGifPath(Paths.get("src/main/resources/Images/Plants/Repeater/Repeater.gif").toAbsolutePath().toString());
        super.setPlantImage(new Image(super.getPlantGifPath()));
        super.getPlantImageView().setImage(super.getPlantImage());
        super.getPlantImageView().setFitWidth(70);
        super.getPlantImageView().setFitHeight(80);
    }
}
