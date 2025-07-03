package Model.Zombie.ResistiveZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;

public class ConeheadZombie extends ResistiveZombie{

    public ConeheadZombie() {
        super(ZombieHealth.MID,ZombieSpeed.LOW,20);
        super.setDay(true);
    }
}
