package Model.Plant.WarriorPlant.Day;

import Model.Plant.WarriorPlant.Ball;
import Model.Plant.WarriorPlant.OffensePower;
import Model.Plant.WarriorPlant.OffenseSpeed;
import Model.Plant.WarriorPlant.WarriorPlant;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.nio.file.Paths;

public class PeaShooter extends WarriorPlant {

    private String attackingGifPath;
    private Image attackingImage;
    private ImageView attackingImageView=new ImageView();

    public PeaShooter() {
        super("Peashooter",100, OffensePower.MID, OffenseSpeed.MID, Ball.NORMAL);
        super.setDay(true);
        super.setPlantGifPath(Paths.get("src/main/resources/Images/PeaShooter_Spit.gif").toAbsolutePath().toString());
        super.setPlantImage(new Image (super.getPlantGifPath()));
        super.getPlantImageView().setImage(super.getPlantImage());
        super.getPlantImageView().setFitWidth(70);
        super.getPlantImageView().setFitHeight(80);

        attackingGifPath=Paths.get("src/main/resources/Images/Pea.gif").toAbsolutePath().toString();
        attackingImage=new Image(attackingGifPath);
        attackingImageView.setImage(attackingImage);
        attackingImageView.setFitWidth(70);
        attackingImageView.setFitHeight(80);
        attackingImageView.setPreserveRatio(true);
    }

    public String getAttackingGifPath() {
        return attackingGifPath;
    }

    public void setAttackingGifPath(String attackingGifPath) {
        this.attackingGifPath = attackingGifPath;
    }

    public Image getAttackingImage() {
        return attackingImage;
    }

    public void setAttackingImage(Image attackingImage) {
        this.attackingImage = attackingImage;
    }

    public ImageView getAttackingImageView() {
        return attackingImageView;
    }

    public void setAttackingImageView(ImageView attackingImageView) {
        this.attackingImageView = attackingImageView;
    }
}
