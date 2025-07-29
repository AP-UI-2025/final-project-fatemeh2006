package Model.Plant.SunMakerPlant;

public enum ProductionSpeed {
    HIGH(7000),MID(11559),LOW(19000);

    private int milliDuration;
    ProductionSpeed(int milliDuration){
        this.milliDuration=milliDuration;
    }

    public void setMilliDuration(int milliDuration) {
        this.milliDuration = milliDuration;
    }
}
