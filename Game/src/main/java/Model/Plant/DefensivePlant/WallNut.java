package Model.Plant.DefensivePlant;

import javafx.scene.image.Image;

import java.nio.file.Paths;

public class WallNut extends DefensivePlant{
    public WallNut() {
        super("Wall_nut", 50, HealthAmount.HIGH);
        super.setDay(true);
        super.setPlantGifPath(Paths.get("src/main/resources/Images/Plants/WallNut/WallNut.gif").toAbsolutePath().toString());
        super.setPlantImage(new Image(super.getPlantGifPath()));
        super.getPlantImageView().setImage(super.getPlantImage());
        super.getPlantImageView().setFitWidth(70);
        super.getPlantImageView().setFitHeight(80);
    }
}
