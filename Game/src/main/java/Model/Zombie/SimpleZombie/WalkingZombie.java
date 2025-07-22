package Model.Zombie.SimpleZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.nio.file.Paths;

public class WalkingZombie extends SimpleZombie{

    private String gifPath;
    private Image walkingImage;
    private ImageView walkingImageView=new ImageView();
    public WalkingZombie() {
        super(ZombieHealth.LOW, ZombieSpeed.LOW, 10);
        super.setDay(true);
        gifPath= Paths.get("src/main/resources/Images/animation.gif").toAbsolutePath().toString();
        walkingImage=new Image(gifPath);
        walkingImageView.setImage(walkingImage);
        walkingImageView.setFitHeight(100);
        walkingImageView.setFitWidth(100);
        walkingImageView.setPreserveRatio(true);
        walkingImageView.setMouseTransparent(false);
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
