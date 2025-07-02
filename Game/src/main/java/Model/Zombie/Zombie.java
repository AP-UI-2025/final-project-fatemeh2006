package Model.Zombie;

abstract public class Zombie {

    private int zombieHealth;
    private ZombieSpeed zombieSpeed;
    private int powerToDestroyPlant;

    public Zombie(int zombieHealth, ZombieSpeed zombieSpeed, int powerToDestroyPlant) {
        this.zombieHealth = zombieHealth;
        this.zombieSpeed = zombieSpeed;
        this.powerToDestroyPlant = powerToDestroyPlant;
    }

    public int getZombieHealth() {
        return zombieHealth;
    }

    public void setZombieHealth(int zombieHealth) {
        this.zombieHealth = zombieHealth;
    }

    public ZombieSpeed getZombieSpeed() {
        return zombieSpeed;
    }

    public void setZombieSpeed(ZombieSpeed zombieSpeed) {
        this.zombieSpeed = zombieSpeed;
    }

    public int getPowerToDestroyPlant() {
        return powerToDestroyPlant;
    }

    public void setPowerToDestroyPlant(int powerToDestroyPlant) {
        this.powerToDestroyPlant = powerToDestroyPlant;
    }
}
