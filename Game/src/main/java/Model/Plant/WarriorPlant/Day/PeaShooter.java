package Model.Plant.WarriorPlant.Day;

import Model.Plant.WarriorPlant.Ball;
import Model.Plant.WarriorPlant.OffensePower;
import Model.Plant.WarriorPlant.OffenseSpeed;
import Model.Plant.WarriorPlant.WarriorPlant;

public class PeaShooter extends WarriorPlant {


    public PeaShooter() {
        super("Peashooter",100, OffensePower.MID, OffenseSpeed.MID, Ball.NORMAL);
        super.setDay(true);
    }
}
