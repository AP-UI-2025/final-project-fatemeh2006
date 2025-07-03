package Model.Zombie.SpecialZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;

public class SecondNewspaperZombie extends SpecialZombie{
    public SecondNewspaperZombie() {
        super(ZombieHealth.MID, ZombieSpeed.HIGH, 30, "specialPower", "resistance");
        super.setDay(false);
    }
}
