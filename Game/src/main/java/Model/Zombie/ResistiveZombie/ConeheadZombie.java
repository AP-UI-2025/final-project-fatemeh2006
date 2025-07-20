package Model.Zombie.ResistiveZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.nio.file.Paths;

public class ConeheadZombie extends ResistiveZombie{

    private String gifPath;
    private Image walkingImage;
    private ImageView walkingImageView=new ImageView();

    public ConeheadZombie() {
        super(ZombieHealth.MID,ZombieSpeed.LOW,20);
        super.setDay(true);
        gifPath= Paths.get("src/main/resources/Images/InShot_20250720_124049837.gif").toAbsolutePath().toString();
        walkingImage=new Image(gifPath);
        walkingImageView.setImage(walkingImage);
    }

    public String getGifPath() {
        return gifPath;
    }

    public void setGifPath(String gifPath) {
        this.gifPath = gifPath;
    }

    public Image getWalkingImage() {
        return walkingImage;
    }

    public void setWalkingImage(Image walkingImage) {
        this.walkingImage = walkingImage;
    }

    public ImageView getWalkingImageView() {
        return walkingImageView;
    }

    public void setWalkingImageView(ImageView walkingImageView) {
        this.walkingImageView = walkingImageView;
    }
}
