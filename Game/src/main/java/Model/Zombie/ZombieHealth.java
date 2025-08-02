package Model.Zombie;

public enum ZombieHealth {
    HIGH(39),MID(24),LOW(15);
    private final int health;

     ZombieHealth(int health){
        this.health = health;
    }

    public int getHealth() {
        return health;
    }

}
