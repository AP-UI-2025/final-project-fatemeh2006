package Model.Plant.SunMakerPlant;

public class Sunflower extends SunMakerPlant{

    public Sunflower() {
        super("Sunflower", 50, ProductionSpeed.MID, 25);
        super.setDay(true);

    }
}
