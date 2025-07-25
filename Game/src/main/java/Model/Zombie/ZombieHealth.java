package Model.Zombie;

public enum ZombieHealth {
    HIGH(20),MID(14),LOW(8);
    private final int peaCount;

     ZombieHealth(int peaCount){
        this.peaCount=peaCount;
    }

    public int getPeaCount() {
        return peaCount;
    }
}
