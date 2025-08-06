package Model.Zombie.SimpleZombie;

import Model.Zombie.Zombie;
import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;

abstract public class SimpleZombie extends Zombie {

    public SimpleZombie(ZombieHealth zombieHealth, ZombieSpeed zombieSpeed, int powerToDestroyPlant) {
        super(zombieHealth, zombieSpeed, powerToDestroyPlant);
    }
}
