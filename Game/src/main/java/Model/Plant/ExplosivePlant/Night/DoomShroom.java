package Model.Plant.ExplosivePlant.Night;

import Model.Plant.ExplosivePlant.DestructionPower;
import Model.Plant.ExplosivePlant.ExplosivePlant;
import javafx.scene.image.Image;

import java.nio.file.Paths;

public class DoomShroom extends ExplosivePlant {

    private final String boomGifPath=Paths.get("src/main/resources/Images/Plants/DoomShroom/BeginBoom.gif").toAbsolutePath().toString();
    private final Image boomImage=new Image(boomGifPath);

    public DoomShroom() {
        super(DestructionPower.veryHIGH, 45, "Doom_shroom", 125);
        super.setDay(false);
        super.setPlantGifPath(Paths.get("src/main/resources/Images/Plants/DoomShroom/DoomShroom.gif").toAbsolutePath().toString());
        super.setPlantImage(new Image(super.getPlantGifPath()));
        super.getPlantImageView().setImage(super.getPlantImage());
        super.getPlantImageView().setFitWidth(70);
        super.getPlantImageView().setFitHeight(80);
        super.getPlantImageView().setPreserveRatio(true);
    }

    public Image getBoomImage() {
        return boomImage;
    }
}
