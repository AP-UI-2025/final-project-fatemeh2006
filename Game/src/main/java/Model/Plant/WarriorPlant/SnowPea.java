package Model.Plant.WarriorPlant;

public class SnowPea extends WarriorPlant{

    public SnowPea() {
        super("Snow pea", 175, OffensePower.MID, OffenseSpeed.LOW, Ball.SNOWY);
        super.setDay(true);
    }
}
