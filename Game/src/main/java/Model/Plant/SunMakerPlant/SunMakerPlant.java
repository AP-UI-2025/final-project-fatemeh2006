package Model.Plant.SunMakerPlant;

import Model.Plant.Plant;

abstract public class SunMakerPlant extends Plant {

     private ProductionSpeed productionSpeed;
     private int productionRateInEveryCycle;

    public SunMakerPlant(String plantName, int sunCost, ProductionSpeed productionSpeed, int productionRateInEveryCycle) {
        super(plantName, sunCost);
        this.productionSpeed = productionSpeed;
        this.productionRateInEveryCycle = productionRateInEveryCycle;
    }

    public ProductionSpeed getProductionSpeed() {
        return productionSpeed;
    }

    public void setProductionSpeed(ProductionSpeed productionSpeed) {
        this.productionSpeed = productionSpeed;
    }

    public int getProductionRateInEveryCycle() {
        return productionRateInEveryCycle;
    }

    public void setProductionRateInEveryCycle(int productionRateInEveryCycle) {
        this.productionRateInEveryCycle = productionRateInEveryCycle;
    }
}
