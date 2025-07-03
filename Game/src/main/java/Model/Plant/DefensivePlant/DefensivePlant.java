package Model.Plant.DefensivePlant;

import Model.Plant.Plant;

abstract public class DefensivePlant extends Plant {

    private HealthAmount healthAmount;

    public DefensivePlant(String plantName, int sunCost, HealthAmount healthAmount) {
        super(plantName, sunCost);
        this.healthAmount = healthAmount;
    }

    public HealthAmount getHealthAmount() {
        return healthAmount;
    }

    public void setHealthAmount(HealthAmount healthAmount) {
        this.healthAmount = healthAmount;
    }
}
