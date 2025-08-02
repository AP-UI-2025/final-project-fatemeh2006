package Model.Plant.WarriorPlant.Night;

import Model.Plant.WarriorPlant.Ball;
import Model.Plant.WarriorPlant.OffensePower;
import Model.Plant.WarriorPlant.OffenseSpeed;
import Model.Plant.WarriorPlant.WarriorPlant;
import javafx.scene.image.Image;

import java.nio.file.Paths;

public class ScaredyShroom extends WarriorPlant {
    private final String cryingGifPath =Paths.get("src/main/resources/Images/Plants/ScaredyShroom/ScaredyShroomCry.gif").toAbsolutePath().toString();
    private final Image cryingImage =new Image(cryingGifPath);

    public ScaredyShroom() {
        super("Scaredy_shroom",125,OffensePower.HIGH,OffenseSpeed.HIGH,Ball.FOGY);
        super.setDay(false);
        super.setPlantGifPath(Paths.get("src/main/resources/Images/Plants/ScaredyShroom/ScaredyShroom.gif").toAbsolutePath().toString());
        super.setPlantImage(new Image(super.getPlantGifPath()));
        super.getPlantImageView().setImage(super.getPlantImage());
        super.getPlantImageView().setFitWidth(70);
        super.getPlantImageView().setFitHeight(80);
        super.getPlantImageView().setPreserveRatio(true);
    }

    public Image getCryingImage() {
        return cryingImage;
    }
}
