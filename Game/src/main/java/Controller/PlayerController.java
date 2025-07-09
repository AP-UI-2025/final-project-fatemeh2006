package Controller;

import Model.Plant.SunMakerPlant.Day.Sunflower;
import Model.Plant.WarriorPlant.Day.PeaShooter;
import Model.Player;
import SQL.SQL;
import org.example.game.Login;

public class PlayerController {

    private static PlayerController instance;

    private PlayerController(){

    }

    public static PlayerController getInstance(){
        if(instance==null)
            instance=new PlayerController();
        return instance;

    }

    public String signup(String username,String password){

        Player newPlayer=new Player(username, password);
       return SQL.getInstance().addPlayer(newPlayer);


    }

    public String login(String username){

        String password=SQL.getInstance().login(username);
        return password;

    }

    public void showScoreTable(){

    }

    public void logout(){
        Login.player=null;
    }
}
