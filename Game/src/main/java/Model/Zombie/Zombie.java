package Model.Zombie;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

abstract public class Zombie {

    private ZombieHealth zombieHealth;
    private ZombieSpeed zombieSpeed;
    private int powerToDestroyPlant;
    private boolean isDay;

    public Zombie(ZombieHealth zombieHealth, ZombieSpeed zombieSpeed, int powerToDestroyPlant) {
        this.zombieHealth = zombieHealth;
        this.zombieSpeed = zombieSpeed;
        this.powerToDestroyPlant = powerToDestroyPlant;
    }

    public ZombieHealth getZombieHealth() {
        return zombieHealth;
    }

    public void setZombieHealth(ZombieHealth zombieHealth) {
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

    public boolean isDay() {
        return isDay;
    }

    public void setDay(boolean day) {
        isDay = day;
    }
}
