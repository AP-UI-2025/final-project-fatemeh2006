package Model.Plant.WarriorPlant.Day;

import Model.Plant.WarriorPlant.Ball;
import Model.Plant.WarriorPlant.OffensePower;
import Model.Plant.WarriorPlant.OffenseSpeed;
import Model.Plant.WarriorPlant.WarriorPlant;
import javafx.scene.image.Image;

import java.nio.file.Paths;

public class SnowPea extends WarriorPlant {

    public SnowPea() {
        super("Snow pea", 175, OffensePower.MID, OffenseSpeed.LOW, Ball.SNOWY);
        super.setDay(true);
        super.setPlantGifPath(Paths.get("src/main/resources/Images/Plants/SnowPea/SnowPea.gif").toAbsolutePath().toString());
        //آدرس اشتباه است
        super.setPlantImage(new Image(super.getPlantGifPath()));
        super.getPlantImageView().setImage(super.getPlantImage());
        super.getPlantImageView().setFitWidth(70);
        super.getPlantImageView().setFitHeight(80);
    }
}
