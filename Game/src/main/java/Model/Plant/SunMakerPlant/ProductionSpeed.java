package Model.Plant.SunMakerPlant;

public enum ProductionSpeed {
    HIGH(8000,78),MID(12559,78),LOW(19000,58);

    private final int milliDuration;
    private final  int sunSize;

    ProductionSpeed(int milliDuration,int sunSize){
        this.milliDuration=milliDuration;
        this.sunSize=sunSize;
    }

    public int getMilliDuration() {
        return milliDuration;
    }

    public int getSunSize(){
        return sunSize;
    }
}
