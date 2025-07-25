package Model.Zombie;

public enum ZombieSpeed {
    HIGH(40000),LOW(70000);
    private int milliDuration;

    ZombieSpeed(int milliDuration){
        this.milliDuration=milliDuration;
    }

    public int getMilliDuration() {
        return milliDuration;
    }
}
