package Model.Plant.ExplosivePlant.Day;

import Model.Plant.ExplosivePlant.DestructionPower;
import Model.Plant.ExplosivePlant.ExplosivePlant;
import javafx.scene.image.Image;

import java.nio.file.Paths;

public class CherryBomb extends ExplosivePlant {

    private String boomGifPath=Paths.get("src/main/resources/Images/Plants/CherryBomb/Boom.gif").toAbsolutePath().toString();
    private Image boomImage=new Image(boomGifPath);

    public CherryBomb() {
        super(DestructionPower.veryHIGH, 9, "Cherry bomb", 150);
        super.setDay(true);
        super.setPlantGifPath(Paths.get("src/main/resources/Images/Plants/CherryBomb/CherryBomb.gif").toAbsolutePath().toString());
        super.setPlantImage(new Image(super.getPlantGifPath()));
        super.getPlantImageView().setImage(super.getPlantImage());
        super.getPlantImageView().setFitWidth(70);
        super.getPlantImageView().setFitHeight(80);
        super.getPlantImageView().setPreserveRatio(true);
    }

    public String getBoomGifPath() {
        return boomGifPath;
    }

    public void setBoomGifPath(String boomGifPath) {
        this.boomGifPath = boomGifPath;
    }

    public Image getBoomImage() {
        return boomImage;
    }

    public void setBoomImage(Image boomImage) {
        this.boomImage = boomImage;
    }
}
