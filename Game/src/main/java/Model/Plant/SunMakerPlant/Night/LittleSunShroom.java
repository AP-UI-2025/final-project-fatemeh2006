package Model.Plant.SunMakerPlant.Night;

import Model.Plant.SunMakerPlant.ProductionSpeed;
import Model.Plant.SunMakerPlant.SunMakerPlant;
import javafx.scene.image.Image;

import java.nio.file.Paths;

public class LittleSunShroom extends SunMakerPlant {

    public LittleSunShroom() {
        super("Sun_shroom", 25, ProductionSpeed.LOW, 15);
        super.setDay(false);
        super.setPlantGifPath(Paths.get("src/main/resources/Images/Plants/SunShroom/SunShroom2.gif").toAbsolutePath().toString());
        super.setPlantImage(new Image(super.getPlantGifPath()));
        super.getPlantImageView().setImage(super.getPlantImage());
        super.getPlantImageView().setFitWidth(70);
        super.getPlantImageView().setFitHeight(80);
        super.getPlantImageView().setPreserveRatio(true);
    }
}
