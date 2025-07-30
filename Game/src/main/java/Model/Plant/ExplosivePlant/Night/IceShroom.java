package Model.Plant.ExplosivePlant.Night;

import Model.Plant.ExplosivePlant.DestructionPower;
import Model.Plant.ExplosivePlant.ExplosivePlant;
import javafx.scene.image.Image;

import java.nio.file.Paths;

public class IceShroom extends ExplosivePlant {
    public IceShroom() {
        super(DestructionPower.LOW, 45, "Ice_shroom", 75);
        super.setDay(false);
        super.setPlantGifPath(Paths.get("src/main/resources/Images/Plants/IceShroom/IceShroom.gif").toAbsolutePath().toString());
        super.setPlantImage(new Image(super.getPlantGifPath()));
        super.getPlantImageView().setImage(super.getPlantImage());
        super.getPlantImageView().setFitWidth(70);
        super.getPlantImageView().setFitHeight(80);
        super.getPlantImageView().setPreserveRatio(true);
    }
}
