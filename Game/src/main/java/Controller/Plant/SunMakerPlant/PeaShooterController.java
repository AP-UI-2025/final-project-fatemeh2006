package Controller.Plant.SunMakerPlant;

public class PeaShooterController {
    private static PeaShooterController instance;

    private PeaShooterController(){

    }

    public static PeaShooterController getInstance(){
        if(instance==null)
            instance=new PeaShooterController();
        return instance;
    }

}
