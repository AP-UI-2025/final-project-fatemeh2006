package Model.Zombie.SpecialZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;

public class FirstNewspaperZombie extends SpecialZombie {
    public FirstNewspaperZombie() {
        super(ZombieHealth.MID, ZombieSpeed.LOW, 30, "specialPower", "resistance");
        super.setDay(false);
    }

}
