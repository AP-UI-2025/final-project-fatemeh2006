package Model.Plant.WarriorPlant.Night;

import Model.Plant.WarriorPlant.Ball;
import Model.Plant.WarriorPlant.OffensePower;
import Model.Plant.WarriorPlant.OffenseSpeed;
import Model.Plant.WarriorPlant.WarriorPlant;

public class ScaredyShroom extends WarriorPlant {
    public ScaredyShroom() {
        super("Scaredy_shroom",125,OffensePower.HIGH,OffenseSpeed.HIGH,Ball.FOGY);
        super.setDay(false);
    }
}
