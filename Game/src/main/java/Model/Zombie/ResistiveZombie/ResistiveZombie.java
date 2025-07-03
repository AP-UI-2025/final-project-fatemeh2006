package Model.Zombie.ResistiveZombie;

import Model.Zombie.Zombie;
import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;

abstract public class ResistiveZombie extends Zombie {

    public ResistiveZombie(ZombieHealth zombieHealth, ZombieSpeed zombieSpeed, int powerToDestroyPlant) {
        super(zombieHealth, zombieSpeed, powerToDestroyPlant);
    }
}
