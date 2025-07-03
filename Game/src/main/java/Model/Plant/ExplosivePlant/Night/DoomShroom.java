package Model.Plant.ExplosivePlant.Night;

import Model.Plant.ExplosivePlant.DestructionPower;
import Model.Plant.ExplosivePlant.ExplosivePlant;

public class DoomShroom extends ExplosivePlant {
    public DoomShroom() {
        super(DestructionPower.veryHIGH, 45, "Doom_shroom", 125);
        super.setDay(false);
    }
}
