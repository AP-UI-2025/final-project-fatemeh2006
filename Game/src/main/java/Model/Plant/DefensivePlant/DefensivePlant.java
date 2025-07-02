package Model.Plant.DefensivePlant;

import Model.Plant.Plant;

public class DefensivePlant extends Plant {

    private int healthAmount;

    public DefensivePlant(String plantName, int sunCost, int healthAmount) {
        super(plantName, sunCost);
        this.healthAmount = healthAmount;
    }

    public int getHealthAmount() {
        return healthAmount;
    }

    public void setHealthAmount(int healthAmount) {
        this.healthAmount = healthAmount;
    }
}
