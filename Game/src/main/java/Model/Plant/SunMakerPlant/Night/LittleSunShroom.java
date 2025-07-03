package Model.Plant.SunMakerPlant.Night;

import Model.Plant.SunMakerPlant.ProductionSpeed;
import Model.Plant.SunMakerPlant.SunMakerPlant;

public class LittleSunShroom extends SunMakerPlant {

    public LittleSunShroom() {
        super("Sun_shroom", 25, ProductionSpeed.LOW, 15);
        super.setDay(false);
    }
}
