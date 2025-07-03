package Model.Plant.ExplosivePlant.Day;

import Model.Plant.ExplosivePlant.DestructionPower;
import Model.Plant.ExplosivePlant.ExplosivePlant;

public class CherryBomb extends ExplosivePlant {

    public CherryBomb() {
        super(DestructionPower.veryHIGH, 9, "Cherry bomb", 150);
        super.setDay(true);
    }
}
