package Model.Plant.DefensivePlant;

import Model.Plant.Plant;
import javafx.scene.image.Image;

abstract public class DefensivePlant extends Plant {

    private HealthAmount healthAmount;
    private String cracked_1GifPath;
    private String cracked_2GifPath;
    private Image cracked_1Image;
    private Image cracked_2Image;

    public DefensivePlant(String plantName, int sunCost, HealthAmount healthAmount) {
        super(plantName, sunCost);
        this.healthAmount = healthAmount;
    }

    public String getCracked_1GifPath() {
        return cracked_1GifPath;
    }

    public void setCracked_1GifPath(String cracked_1GifPath) {
        this.cracked_1GifPath = cracked_1GifPath;
    }

    public String getCracked_2GifPath() {
        return cracked_2GifPath;
    }

    public void setCracked_2GifPath(String cracked_2GifPath) {
        this.cracked_2GifPath = cracked_2GifPath;
    }

    public Image getCracked_1Image() {
        return cracked_1Image;
    }

    public void setCracked_1Image(Image cracked_1Image) {
        this.cracked_1Image = cracked_1Image;
    }

    public Image getCracked_2Image() {
        return cracked_2Image;
    }

    public void setCracked_2Image(Image cracked_2Image) {
        this.cracked_2Image = cracked_2Image;
    }

    public HealthAmount getHealthAmount() {
        return healthAmount;
    }

    public void setHealthAmount(HealthAmount healthAmount) {
        this.healthAmount = healthAmount;
    }
}
