package Model.Plant.ExplosivePlant;

public class CherryBomb extends ExplosivePlant{

    public CherryBomb() {
        super(DestructionPower.veryHIGH, 9, "Cherry bomb", 150);
        super.setDay(true);
    }
}
