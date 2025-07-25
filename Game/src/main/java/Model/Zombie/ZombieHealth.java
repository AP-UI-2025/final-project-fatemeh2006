package Model.Zombie;

public enum ZombieHealth {
    HIGH(14),MID(10),LOW(7);
    private int peaCount;

    private ZombieHealth(int peaCount){
        this.peaCount=peaCount;
    }
}
