package Model.Zombie;

import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

abstract public class Zombie {

    private ZombieHealth zombieHealth;
    private ZombieSpeed zombieSpeed;
    private int powerToDestroyPlant;
    private boolean isDay;
    private String gifPath;
    private Image walkingImage;
    private ImageView walkingImageView;
    private TranslateTransition zombieTransition;

    public Zombie(ZombieHealth zombieHealth, ZombieSpeed zombieSpeed, int powerToDestroyPlant) {
        this.zombieHealth = zombieHealth;
        this.zombieSpeed = zombieSpeed;
        this.powerToDestroyPlant = powerToDestroyPlant;
        this.walkingImageView=new ImageView();
    }

    public TranslateTransition getZombieTransition() {
        return zombieTransition;
    }

    public void setZombieTransition(TranslateTransition zombieTransition) {
        this.zombieTransition = zombieTransition;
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

    public ZombieHealth getZombieHealth() {
        return zombieHealth;
    }

    public void setZombieHealth(ZombieHealth zombieHealth) {
        this.zombieHealth = zombieHealth;
    }

    public ZombieSpeed getZombieSpeed() {
        return zombieSpeed;
    }

    public void setZombieSpeed(ZombieSpeed zombieSpeed) {
        this.zombieSpeed = zombieSpeed;
    }

    public int getPowerToDestroyPlant() {
        return powerToDestroyPlant;
    }

    public void setPowerToDestroyPlant(int powerToDestroyPlant) {
        this.powerToDestroyPlant = powerToDestroyPlant;
    }

    public boolean isDay() {
        return isDay;
    }

    public void setDay(boolean day) {
        isDay = day;
    }
}
