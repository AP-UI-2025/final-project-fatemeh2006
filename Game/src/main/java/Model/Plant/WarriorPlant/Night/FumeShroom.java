package Model.Plant.WarriorPlant.Night;

import Model.Plant.WarriorPlant.Ball;
import Model.Plant.WarriorPlant.OffensePower;
import Model.Plant.WarriorPlant.OffenseSpeed;
import Model.Plant.WarriorPlant.WarriorPlant;
import javafx.scene.image.Image;

import java.nio.file.Paths;

public class FumeShroom extends WarriorPlant {

    public FumeShroom() {
        super("Fume_shroom", 75, OffensePower.HIGH, OffenseSpeed.MID, Ball.FOGY);
        super.setDay(false);
        super.setPlantGifPath(Paths.get("src/main/resources/Images/Plants/FumeShroom/FumeShroom.gif").toAbsolutePath().toString());
        super.setPlantImage(new Image(super.getPlantGifPath()));
        super.getPlantImageView().setImage(super.getPlantImage());
        super.getPlantImageView().setFitWidth(70);
        super.getPlantImageView().setFitHeight(80);
        super.getPlantImageView().setPreserveRatio(true);
    }
}
