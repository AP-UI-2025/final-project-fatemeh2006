package Model.Plant.DefensivePlant;

import javafx.scene.image.Image;

import java.nio.file.Paths;

public class WallNut extends DefensivePlant{
    public WallNut() {
        super("Wall_nut", 50, HealthAmount.HIGH);
        super.setDay(true);
        super.setPlantGifPath(Paths.get("src/main/resources/Images/Plants/WallNut/WallNut.gif").toAbsolutePath().toString());
        super.setCracked_1GifPath(Paths.get("src/main/resources/Images/Plants/WallNut/Wallnut_cracked1.gif").toAbsolutePath().toString());
        super.setCracked_2GifPath(Paths.get("src/main/resources/Images/Plants/WallNut/Wallnut_cracked2.gif").toAbsolutePath().toString());
        super.setPlantImage(new Image(super.getPlantGifPath()));
        super.setCracked_1Image(new Image(super.getCracked_1GifPath()));
        super.setCracked_2Image(new Image(super.getCracked_2GifPath()));
        super.getPlantImageView().setImage(super.getPlantImage());
        super.getPlantImageView().setFitWidth(70);
        super.getPlantImageView().setFitHeight(80);
    }
}
