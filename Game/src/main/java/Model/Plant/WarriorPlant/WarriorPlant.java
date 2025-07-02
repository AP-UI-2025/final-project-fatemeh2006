package Model.Plant.WarriorPlant;

import Model.Plant.Ball;
import Model.Plant.Plant;

abstract public class WarriorPlant extends Plant {

    private int offensePower;
    private int offenseSpeed;
    private Ball ballType;

    public WarriorPlant(String plantName, int sunCost,int offensePower,int offenseSpeed,Ball ballType) {

        super(plantName, sunCost);
        this.ballType=ballType;
        this.offensePower=offensePower;
        this.offenseSpeed=offenseSpeed;
    }





}
