package Model.Plant.SunMakerPlant.Day;

import Model.Plant.SunMakerPlant.ProductionSpeed;
import Model.Plant.SunMakerPlant.SunMakerPlant;

import java.nio.file.Paths;

public class Sunflower extends SunMakerPlant {

    private String gifPath;

    public Sunflower() {
        super("Sunflower", 50, ProductionSpeed.MID, 25);
        super.setDay(true);
        this.gifPath= Paths.get( "src/main/resources/Images/sunflower-pvz.gif").toAbsolutePath().toString();

    }

    public String getGifPath() {
        return gifPath;
    }

    public void setGifPath(String gifPath) {
        this.gifPath = gifPath;
    }
}
