package Model.Plant.DefensivePlant;

public class WallNut extends DefensivePlant{
    public WallNut() {
        super("Wall_nut", 50, HealthAmount.HIGH);
        super.setDay(true);
    }
}
