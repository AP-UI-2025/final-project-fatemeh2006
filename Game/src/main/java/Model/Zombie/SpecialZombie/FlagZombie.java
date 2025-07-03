package Model.Zombie.SpecialZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;

public class FlagZombie extends SpecialZombie{

    public FlagZombie() {
        super(ZombieHealth.MID, ZombieSpeed.HIGH, 20, "specialPower", "resistance");
        super.setDay(true);
    }
}
