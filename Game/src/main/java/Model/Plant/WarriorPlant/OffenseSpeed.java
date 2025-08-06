package Model.Plant.WarriorPlant;

public enum OffenseSpeed {
    HIGH(850),MID(1500),LOW(3000);
    final private int milliDuration;

    OffenseSpeed(int milliDuration){
        this.milliDuration=milliDuration;
    }

    public int getMilliDuration() {
        return milliDuration;
    }
}
