package Model.Plant.WarriorPlant;

public class PeaShooter extends WarriorPlant{


    public PeaShooter() {
        super("Peashooter",100, OffensePower.MID, OffenseSpeed.MID, Ball.NORMAL);
        super.setDay(true);
    }
}
