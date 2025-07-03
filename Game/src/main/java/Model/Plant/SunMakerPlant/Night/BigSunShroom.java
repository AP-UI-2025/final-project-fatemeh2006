package Model.Plant.SunMakerPlant.Night;

import Model.Plant.SunMakerPlant.ProductionSpeed;
import Model.Plant.SunMakerPlant.SunMakerPlant;

public class BigSunShroom extends SunMakerPlant {

    public BigSunShroom() {
        super("Sun_shroom", 25, ProductionSpeed.HIGH, 25);
        super.setDay(false);

           }
}
