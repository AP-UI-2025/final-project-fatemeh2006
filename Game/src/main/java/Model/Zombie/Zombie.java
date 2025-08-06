package Model.Zombie;

import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.nio.file.Paths;

abstract public class Zombie {

    private ZombieHealth zombieHealth;
    private int zombieHealthInteger;
    private ZombieSpeed zombieSpeed;
    private int powerToDestroyPlant;
    private boolean isDay;
    private String walkingGifPath;
    private String eatingGifPath;
    private String boomDingGifPath;
    private Image walkingImage;
    private Image eatingImage;
    private Image boomDingImage;
    private ImageView zombieImageView;
    private TranslateTransition zombieTransition;

    public Zombie(ZombieHealth zombieHealth, ZombieSpeed zombieSpeed, int powerToDestroyPlant) {
        this.zombieHealth = zombieHealth;
        this.zombieSpeed = zombieSpeed;
        this.powerToDestroyPlant = powerToDestroyPlant;
        this.zombieImageView =new ImageView();
        this.zombieHealthInteger=zombieHealth.getHealth();
        this.boomDingGifPath= Paths.get("src/main/resources/Images/Zombies/BoomDie.gif").toAbsolutePath().toString();
        this.boomDingImage=new Image(boomDingGifPath);
    }

    public String getBoomDingGifPath() {
        return boomDingGifPath;
    }

    public void setBoomDingGifPath(String boomDingGifPath) {
        this.boomDingGifPath = boomDingGifPath;
    }

    public Image getBoomDingImage() {
        return boomDingImage;
    }

    public void setBoomDingImage(Image boomDingImage) {
        this.boomDingImage = boomDingImage;
    }

    public int getZombieHealthInteger() {
        return zombieHealthInteger;
    }

    public void setZombieHealthInteger(int zombieHealthInteger) {
        this.zombieHealthInteger = zombieHealthInteger;
    }

    public TranslateTransition getZombieTransition() {
        return zombieTransition;
    }

    public void setZombieTransition(TranslateTransition zombieTransition) {
        this.zombieTransition = zombieTransition;
    }

    public String getWalkingGifPath() {
        return walkingGifPath;
    }

    public void setWalkingGifPath(String walkingGifPath) {
        this.walkingGifPath = walkingGifPath;
    }

    public Image getWalkingImage() {
        return walkingImage;
    }

    public void setWalkingImage(Image walkingImage) {
        this.walkingImage = walkingImage;
    }

    public ImageView getZombieImageView() {
        return zombieImageView;
    }

    public void setZombieImageView(ImageView zombieImageView) {
        this.zombieImageView = zombieImageView;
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

    public String getEatingGifPath() {
        return eatingGifPath;
    }

    public void setEatingGifPath(String eatingGifPath) {
        this.eatingGifPath = eatingGifPath;
    }

    public Image getEatingImage() {
        return eatingImage;
    }

    public void setEatingImage(Image eatingImage) {
        this.eatingImage = eatingImage;
    }
}
