package Model.Plant.ExplosivePlant;

import Model.Plant.Plant;

abstract public class ExplosivePlant extends Plant {

    private DestructionPower destructionPower;
    private int destructionLimit;

    public ExplosivePlant(DestructionPower destructionPower,int destructionLimit,String plantName, int sunCost) {
        super(plantName, sunCost);
        this.destructionPower=destructionPower;
        this.destructionLimit=destructionLimit;
    }

    public DestructionPower getDestructionPower() {
        return destructionPower;
    }

    public void setDestructionPower(DestructionPower destructionPower) {
        this.destructionPower = destructionPower;
    }

    public int getDestructionLimit() {
        return destructionLimit;
    }

    public void setDestructionLimit(int destructionLimit) {
        this.destructionLimit = destructionLimit;
    }
}
