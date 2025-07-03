package Model.Plant;

abstract public class Plant {

    private String plantName;
    private int sunCost;
    private boolean day;

    public Plant(String plantName, int sunCost) {
        this.plantName = plantName;
        this.sunCost = sunCost;
    }

    public String getPlantName() {
        return plantName;
    }

    public void setPlantName(String plantName) {
        this.plantName = plantName;
    }

    public int getSunCost() {
        return sunCost;
    }

    public void setSunCost(int sunCost) {
        this.sunCost = sunCost;
    }

    public boolean isDay() {
        return day;
    }

    public void setDay(boolean day) {
        this.day = day;
    }
}
