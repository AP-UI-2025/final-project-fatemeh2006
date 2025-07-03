package Model.Plant.ExplosivePlant.Night;

import Model.Plant.ExplosivePlant.DestructionPower;
import Model.Plant.ExplosivePlant.ExplosivePlant;

public class IceShroom extends ExplosivePlant {
    public IceShroom() {
        super(DestructionPower.LOW, 45, "Ice_shroom", 75);
        super.setDay(false);
    }
}
