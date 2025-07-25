package Model.Zombie;

public enum ZombieHealth {
    HIGH(14),MID(10),LOW(7);
    private final int peaCount;

     ZombieHealth(int peaCount){
        this.peaCount=peaCount;
    }

    public int getPeaCount() {
        return peaCount;
    }
}
