package Model.Plant.WarriorPlant.Night;

import Model.Plant.WarriorPlant.Ball;
import Model.Plant.WarriorPlant.OffensePower;
import Model.Plant.WarriorPlant.OffenseSpeed;
import Model.Plant.WarriorPlant.WarriorPlant;

public class PuffShroom extends WarriorPlant {

    public PuffShroom() {
        super("Puff_shroom", 0, OffensePower.LOW, OffenseSpeed.HIGH, Ball.FOGY);
        super.setDay(false);
    }
}
