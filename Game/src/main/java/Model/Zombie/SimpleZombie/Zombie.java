package Model.Zombie.SimpleZombie;

import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;

public class Zombie extends SimpleZombie{

    public Zombie() {
        super(ZombieHealth.LOW, ZombieSpeed.LOW, 10);
        super.setDay(true);
    }
}
