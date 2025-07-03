package Model.Plant.WarriorPlant;

public class Repeater extends WarriorPlant{

    public Repeater() {
        super("Repeater", 200, OffensePower.HIGH, OffenseSpeed.HIGH, Ball.doubleNORMAL);
        super.setDay(true);
    }
}
