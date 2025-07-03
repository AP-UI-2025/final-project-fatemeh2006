package Model.Zombie.SpecialZombie;

import Model.Zombie.Zombie;
import Model.Zombie.ZombieHealth;
import Model.Zombie.ZombieSpeed;

public class SpecialZombie extends Zombie {

    private String specialPower;
    private String resistance;
    private ZombieSpeed zombieSpeed;

    public SpecialZombie(ZombieHealth zombieHealth, ZombieSpeed zombieSpeed, int powerToDestroyPlant, String specialPower, String resistance, ZombieSpeed zombieSpeed1) {
        super(zombieHealth, zombieSpeed, powerToDestroyPlant);
        this.specialPower = specialPower;
        this.resistance = resistance;
        this.zombieSpeed = zombieSpeed1;
    }

    public String getSpecialPower() {
        return specialPower;
    }

    public void setSpecialPower(String specialPower) {
        this.specialPower = specialPower;
    }

    public String getResistance() {
        return resistance;
    }

    public void setResistance(String resistance) {
        this.resistance = resistance;
    }

    @Override
    public ZombieSpeed getZombieSpeed() {
        return zombieSpeed;
    }

    @Override
    public void setZombieSpeed(ZombieSpeed zombieSpeed) {
        this.zombieSpeed = zombieSpeed;
    }
}
