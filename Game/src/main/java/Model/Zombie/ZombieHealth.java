package Model.Zombie;

public enum ZombieHealth {
    HIGH(60),MID(50),LOW(40);
    private final int health;

     ZombieHealth(int health){
        this.health = health;
    }

    public int getHealth() {
        return health;
    }

}
