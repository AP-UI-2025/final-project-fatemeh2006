package Model.Plant.SunMakerPlant.Night;

import Model.Plant.SunMakerPlant.ProductionSpeed;
import Model.Plant.SunMakerPlant.SunMakerPlant;
import javafx.scene.image.Image;

import java.nio.file.Paths;

public class BigSunShroom extends SunMakerPlant {

    public BigSunShroom() {
        super("Sun_shroom", 25, ProductionSpeed.HIGH, 25);
        super.setDay(false);
        super.setPlantGifPath(Paths.get("src/main/resources/Images/Plants/SunShroom/SunShroom2.gif").toAbsolutePath().toString());
        super.setPlantImage(new Image(super.getPlantGifPath()));
        super.getPlantImageView().setImage(super.getPlantImage());
        super.getPlantImageView().setFitWidth(70);
        super.getPlantImageView().setFitHeight(80);
        super.getPlantImageView().setPreserveRatio(true);

           }
}
