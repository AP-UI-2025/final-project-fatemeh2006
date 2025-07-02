package Model.Plant.WarriorPlant;

import Model.Plant.Ball;
import Model.Plant.OffensePower;
import Model.Plant.Plant;

abstract public class WarriorPlant extends Plant {

    private OffensePower offensePower;
    private OffenseSpeed offenseSpeed;
    private Ball ballType;
    private boolean day;

    public WarriorPlant(String plantName, int sunCost,OffensePower offensePower,OffenseSpeed offenseSpeed,Ball ballType) {

        super(plantName, sunCost);
        this.ballType=ballType;
        this.offensePower=offensePower;
        this.offenseSpeed=offenseSpeed;
    }

    public OffensePower getOffensePower() {
        return offensePower;
    }

    public void setOffensePower(OffensePower offensePower) {
        this.offensePower = offensePower;
    }

    public OffenseSpeed getOffenseSpeed() {
        return offenseSpeed;
    }

    public void setOffenseSpeed(OffenseSpeed offenseSpeed) {
        this.offenseSpeed = offenseSpeed;
    }

    public Ball getBallType() {
        return ballType;
    }

    public void setBallType(Ball ballType) {
        this.ballType = ballType;
    }

    public boolean isDay() {
        return day;
    }

    public void setDay(boolean day) {
        this.day = day;
    }
}
