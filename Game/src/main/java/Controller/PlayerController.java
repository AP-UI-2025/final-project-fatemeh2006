package Controller;

public class PlayerController {

    private PlayerController instance;

    private PlayerController(){

    }

    public PlayerController getInstance(){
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
