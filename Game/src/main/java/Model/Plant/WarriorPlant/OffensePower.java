package Model.Plant.WarriorPlant;

public enum OffensePower {
    HIGH(5),MID(3),LOW(1);
    private final int powerToDecreaseZombieHealth;

    OffensePower(int powerToDecreaseZombieHealth){
        this.powerToDecreaseZombieHealth = powerToDecreaseZombieHealth;
    }

    public int getPowerToDecreaseZombieHealth() {
        return powerToDecreaseZombieHealth;
    }
}
