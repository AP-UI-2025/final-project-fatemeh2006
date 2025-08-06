package Model.Plant;

import Model.Zombie.Zombie;
import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.HashSet;
import java.util.Set;

abstract public class Plant {

    private String plantName;
    private int sunCost;
    private boolean day;
    private String plantGifPath;
    private Image plantImage;
    private ImageView plantImageView;
    private Zombie isAttacking=null;
    private boolean isKilled=false;

    public Plant(String plantName, int sunCost) {
        this.plantName = plantName;
        this.sunCost = sunCost;
        this.plantImageView=new ImageView();
    }

    public boolean isKilled() {
        return isKilled;
    }

    public void setKilled(boolean killed) {
        isKilled = killed;
    }

    public Zombie getIsAttacking() {
        return isAttacking;
    }

    public void setIsAttacking(Zombie isAttacking) {
        this.isAttacking = isAttacking;
    }

    public String getPlantGifPath() {
        return plantGifPath;
    }

    public void setPlantGifPath(String plantGifPath) {
        this.plantGifPath = plantGifPath;
    }

    public Image getPlantImage() {
        return plantImage;
    }

    public void setPlantImage(Image plantImage) {
        this.plantImage = plantImage;
    }

    public ImageView getPlantImageView() {
        return plantImageView;
    }

    public void setPlantImageView(ImageView plantImageView) {
        this.plantImageView = plantImageView;
    }

    public String getPlantName() {
        return plantName;
    }

    public void setPlantName(String plantName) {
        this.plantName = plantName;
    }

    public int getSunCost() {
        return sunCost;
    }

    public void setSunCost(int sunCost) {
        this.sunCost = sunCost;
    }

    public boolean isDay() {
        return day;
    }

    public void setDay(boolean day) {
        this.day = day;
    }
}
