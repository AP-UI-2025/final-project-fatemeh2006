package Controller;

import Model.Plant.SunMakerPlant.Day.Sunflower;
import Model.Plant.WarriorPlant.Day.PeaShooter;
import Model.Player;
import SQL.SQL;

public class PlayerController {

    private static PlayerController instance;

    private PlayerController(){

    }

    public static PlayerController getInstance(){
        if(instance==null)
            instance=new PlayerController();
        return instance;

    }

    public void signup(String username,String password){

        Player newPlayer=new Player(username, password);
        SQL.getInstance().addPlayer(newPlayer);
        System.out.println("");

    }

    public void login(){

    }

    public void showScoreTable(){

    }
}
