package Model.Zombie;

public enum ZombieHealth {
    HIGH(55),MID(40),LOW(30);
    private final int health;

     ZombieHealth(int health){
        this.health = health;
    }

    public int getHealth() {
        return health;
    }

}
