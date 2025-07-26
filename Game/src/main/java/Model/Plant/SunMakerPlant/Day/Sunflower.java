package Model.Plant.SunMakerPlant.Day;

import Model.Plant.SunMakerPlant.ProductionSpeed;
import Model.Plant.SunMakerPlant.SunMakerPlant;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.nio.file.Paths;

public class Sunflower extends SunMakerPlant {

    public Sunflower() {
        super("Sunflower", 50, ProductionSpeed.MID, 25);
        super.setDay(true);
        super.setPlantGifPath( Paths.get( "src/main/resources/Images/Plants/SunFlower/SunFlower.gif").toAbsolutePath().toString());
        super.setPlantImage(new Image(super.getPlantGifPath()));
        super.getPlantImageView().setImage(super.getPlantImage());
        super.getPlantImageView().setFitWidth(70);
        super.getPlantImageView().setFitHeight(80);
    }
}
