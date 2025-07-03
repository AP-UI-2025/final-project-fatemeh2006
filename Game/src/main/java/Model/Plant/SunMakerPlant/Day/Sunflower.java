package Model.Plant.SunMakerPlant.Day;

import Model.Plant.SunMakerPlant.ProductionSpeed;
import Model.Plant.SunMakerPlant.SunMakerPlant;

public class Sunflower extends SunMakerPlant {

    public Sunflower() {
        super("Sunflower", 50, ProductionSpeed.MID, 25);
        super.setDay(true);

    }
}
