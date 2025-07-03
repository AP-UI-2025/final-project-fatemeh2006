package Model.Plant.WarriorPlant.Day;

import Model.Plant.WarriorPlant.Ball;
import Model.Plant.WarriorPlant.OffensePower;
import Model.Plant.WarriorPlant.OffenseSpeed;
import Model.Plant.WarriorPlant.WarriorPlant;

public class Repeater extends WarriorPlant {

    public Repeater() {
        super("Repeater", 200, OffensePower.HIGH, OffenseSpeed.HIGH, Ball.doubleNORMAL);
        super.setDay(true);
    }
}
