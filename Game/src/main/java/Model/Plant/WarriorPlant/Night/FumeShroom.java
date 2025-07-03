package Model.Plant.WarriorPlant.Night;

import Model.Plant.WarriorPlant.Ball;
import Model.Plant.WarriorPlant.OffensePower;
import Model.Plant.WarriorPlant.OffenseSpeed;
import Model.Plant.WarriorPlant.WarriorPlant;

public class FumeShroom extends WarriorPlant {

    public FumeShroom() {
        super("Fume_shroom", 75, OffensePower.HIGH, OffenseSpeed.MID, Ball.FOGY);
        super.setDay(false);
    }
}
