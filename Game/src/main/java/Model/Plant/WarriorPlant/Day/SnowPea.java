package Model.Plant.WarriorPlant.Day;

import Model.Plant.WarriorPlant.Ball;
import Model.Plant.WarriorPlant.OffensePower;
import Model.Plant.WarriorPlant.OffenseSpeed;
import Model.Plant.WarriorPlant.WarriorPlant;

public class SnowPea extends WarriorPlant {

    public SnowPea() {
        super("Snow pea", 175, OffensePower.MID, OffenseSpeed.LOW, Ball.SNOWY);
        super.setDay(true);
    }
}
