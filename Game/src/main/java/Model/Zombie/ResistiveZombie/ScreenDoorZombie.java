package Model.Zombie.ResistiveZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;

public class ScreenDoorZombie extends ResistiveZombie{

    public ScreenDoorZombie() {
        super(ZombieHealth.HIGH, ZombieSpeed.LOW, 10);
        super.setDay(false);
    }
}
