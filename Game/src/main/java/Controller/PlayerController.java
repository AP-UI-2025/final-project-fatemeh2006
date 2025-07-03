package Controller;

public class PlayerController {

    private static PlayerController instance;

    private PlayerController(){

    }

    public static PlayerController getInstance(){
        if(instance==null)
            instance=new PlayerController();
        return instance;

    }

    public void register(){

    }

    public void login(){

    }

    public void showScoreTable(){

    }
}
