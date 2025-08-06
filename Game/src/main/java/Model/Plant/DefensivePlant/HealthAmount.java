package Model.Plant.DefensivePlant;

public enum HealthAmount {
    HIGH(30),MID(20),LOW(10),ZERO(0);
    private final int health;

    HealthAmount(int health){
        this.health=health;
    }

    public int getHealth() {
        return health;
    }
}
