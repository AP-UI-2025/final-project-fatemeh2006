package Controller;

import Controller.Zombie.Waves.*;
import Model.Plant.DefensivePlant.WallNut;
import Model.Plant.ExplosivePlant.Day.CherryBomb;
import Model.Plant.ExplosivePlant.Night.DoomShroom;
import Model.Plant.ExplosivePlant.Night.IceShroom;
import Model.Plant.SunMakerPlant.Day.Sunflower;
import Model.Plant.SunMakerPlant.Night.BigSunShroom;
import Model.Plant.WarriorPlant.Day.PeaShooter;
import Model.Plant.WarriorPlant.Day.Repeater;
import Model.Plant.WarriorPlant.Day.SnowPea;
import Model.Plant.WarriorPlant.Night.FumeShroom;
import Model.Plant.WarriorPlant.Night.PuffShroom;
import Model.Plant.WarriorPlant.Night.ScaredyShroom;
import Model.Player;
import Model.Zombie.Zombie;
import SQL.SQL;
import com.mysql.cj.log.Log;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import org.example.game.GameOver;
import org.example.game.HelloApplication;
import org.example.game.Login;

import java.io.IOException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;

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

    public boolean login(String username,String passWord){

        ResultSet resultSet =SQL.getInstance().login(username);
        String password=null;

        try {
            if (resultSet.next()) {
                password = resultSet.getString("password");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        if(password!=null)
         return password.equals(passWord);
        else
            return false;

    }

    public void setPlayer(Player player,String username){
        ResultSet resultSet = SQL.getInstance().login(username);

        int level=1;
        int wonLevels=0;
        int lostLevels=0;
        int score=0;
        try {
            if (resultSet.next()) {
                level= resultSet.getInt("level");
                wonLevels=resultSet.getInt("wonLevels");
                lostLevels=resultSet.getInt("lostLevels");
                score=resultSet.getInt("score");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        player.setLevel(level);
        player.setScore(score);
        player.setWonLevels(wonLevels);
        player.setLostLevels(lostLevels);

        if(level==2){
            player.getAvailablePlants().add(new SnowPea());
            player.getAvailablePlants().add(new Repeater());
        }
        if(level==3){
            player.getAvailablePlants().add(new SnowPea());
            player.getAvailablePlants().add(new Repeater());
            player.getAvailablePlants().add(new WallNut());
            player.getAvailablePlants().add(new CherryBomb());
        }
        if(level==4){
            player.getAvailablePlants().add(new SnowPea());
            player.getAvailablePlants().add(new Repeater());
            player.getAvailablePlants().add(new WallNut());
            player.getAvailablePlants().add(new CherryBomb());
            player.getAvailablePlants().add(new PuffShroom());
            player.getAvailablePlants().add(new BigSunShroom());
        }
        if(level==5){
            player.getAvailablePlants().add(new SnowPea());
            player.getAvailablePlants().add(new Repeater());
            player.getAvailablePlants().add(new WallNut());
            player.getAvailablePlants().add(new CherryBomb());
            player.getAvailablePlants().add(new PuffShroom());
            player.getAvailablePlants().add(new BigSunShroom());
            player.getAvailablePlants().add(new FumeShroom());
            player.getAvailablePlants().add(new IceShroom());
        }
        if(level==6){
            player.getAvailablePlants().add(new SnowPea());
            player.getAvailablePlants().add(new Repeater());
            player.getAvailablePlants().add(new WallNut());
            player.getAvailablePlants().add(new CherryBomb());
            player.getAvailablePlants().add(new PuffShroom());
            player.getAvailablePlants().add(new BigSunShroom());
            player.getAvailablePlants().add(new FumeShroom());
            player.getAvailablePlants().add(new IceShroom());
            player.getAvailablePlants().add(new DoomShroom());
            player.getAvailablePlants().add(new ScaredyShroom());
        }
    }

    public void showScoreTable(){

    }

    public void logout(){
        Login.player=null;
    }

    public void loseLevelOne(wave1 wave){

        new Thread(()->{
            boolean end=false;
            while (true){

                for (Zombie zombie: wave1.allZombies){
                    if(zombie.getZombieImageView().localToScene(0, 0).getX()<=0){
                        zombie.getZombieImageView().setVisible(true);
                        wave.setShouldContinue(false);
                        end=true;
                        break;
                    }
                }

                if(end)
                {


                    Login.player.setLostLevels(Login.player.getLostLevels() +1);
                    Login.player.setScore(Login.player.getScore()-(Login.player.getLevel()+1));

                    PlayerController.getInstance().changeInformation();

                    Platform.runLater(()->{
                        Parent root;
                        FXMLLoader fxmlLoader = new FXMLLoader(GameOver.class.getResource("GameOver.fxml"));
                        try {
                            root = fxmlLoader.load();
                        } catch (IOException e1) {
                            throw new RuntimeException(e1);
                        }
                        Scene gameOverScene = new Scene(root, 800, 500);
                        HelloApplication.getMainStage().setScene(gameOverScene);
                    });

                    break;
                }

                if(!wave.getShouldContinue())
                    break;

                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();
    }

    public void loseLevelTwo(wave2 wave){
        new Thread(() ->{
            boolean end=false;
            while(true){
                for (Zombie zombie: wave2.allZombies){
                    if(zombie.getZombieImageView().localToScene(0, 0).getX()<=0){
                        zombie.getZombieImageView().setVisible(true);
                        wave.setShouldContinue(false);
                        end=true;
                        break;
                    }
                }

                if(end){
                    Login.player.setLostLevels(Login.player.getLostLevels() +1);
                    Login.player.setScore(Login.player.getScore()-(Login.player.getLevel()+1));

                    PlayerController.getInstance().changeInformation();

                    Platform.runLater(()->{
                        Parent root;
                        FXMLLoader fxmlLoader = new FXMLLoader(GameOver.class.getResource("GameOver.fxml"));
                        try {
                            root = fxmlLoader.load();
                        } catch (IOException e1) {
                            throw new RuntimeException(e1);
                        }
                        Scene gameOverScene = new Scene(root, 800, 500);
                        HelloApplication.getMainStage().setScene(gameOverScene);
                    });

                    break;
                }

                if(!wave.getShouldContinue())
                    break;

                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }


        }).start();
    }

    public void loseLevelThree(wave3 wave){
        new Thread(() ->{
            boolean end=false;
            while(true){
                for (Zombie zombie: wave3.allZombies){
                    if(zombie.getZombieImageView().localToScene(0, 0).getX()<=0){
                        zombie.getZombieImageView().setVisible(true);
                        wave.setShouldContinue(false);
                        end=true;
                        break;
                    }
                }

                if(end){
                    Login.player.setLostLevels(Login.player.getLostLevels() +1);
                    Login.player.setScore(Login.player.getScore()-(Login.player.getLevel()+1));

                    PlayerController.getInstance().changeInformation();

                    Platform.runLater(()->{
                        Parent root;
                        FXMLLoader fxmlLoader = new FXMLLoader(GameOver.class.getResource("GameOver.fxml"));
                        try {
                            root = fxmlLoader.load();
                        } catch (IOException e1) {
                            throw new RuntimeException(e1);
                        }
                        Scene gameOverScene = new Scene(root, 800, 500);
                        HelloApplication.getMainStage().setScene(gameOverScene);
                    });

                    break;
                }

                if(!wave.getShouldContinue())
                    break;

                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }


        }).start();
    }

    public void loseLevelFour(wave4 wave){
        new Thread(() ->{
            boolean end=false;
            while(true){
                for (Zombie zombie: wave4.allZombies){
                    if(zombie.getZombieImageView().localToScene(0, 0).getX()<=0){
                        zombie.getZombieImageView().setVisible(true);
                        wave.setShouldContinue(false);
                        end=true;
                        break;
                    }
                }

                if(end){
                    Login.player.setLostLevels(Login.player.getLostLevels() +1);
                    Login.player.setScore(Login.player.getScore()-(Login.player.getLevel()+1));

                    PlayerController.getInstance().changeInformation();

                    Platform.runLater(()->{
                        Parent root;
                        FXMLLoader fxmlLoader = new FXMLLoader(GameOver.class.getResource("GameOver.fxml"));
                        try {
                            root = fxmlLoader.load();
                        } catch (IOException e1) {
                            throw new RuntimeException(e1);
                        }
                        Scene gameOverScene = new Scene(root, 800, 500);
                        HelloApplication.getMainStage().setScene(gameOverScene);
                    });

                    break;
                }

                if(!wave.getShouldContinue())
                    break;

                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }


        }).start();
    }

    public void loseLevelFive(wave5 wave){
        new Thread(() ->{
            boolean end=false;
            while(true){
                for (Zombie zombie: wave5.allZombies){
                    if(zombie.getZombieImageView().localToScene(0, 0).getX()<=0){
                        zombie.getZombieImageView().setVisible(true);
                        wave.setShouldContinue(false);
                        end=true;
                        break;
                    }
                }

                if(end){
                    Login.player.setLostLevels(Login.player.getLostLevels() +1);
                    Login.player.setScore(Login.player.getScore()-(Login.player.getLevel()+1));

                    PlayerController.getInstance().changeInformation();

                    Platform.runLater(()->{
                        Parent root;
                        FXMLLoader fxmlLoader = new FXMLLoader(GameOver.class.getResource("GameOver.fxml"));
                        try {
                            root = fxmlLoader.load();
                        } catch (IOException e1) {
                            throw new RuntimeException(e1);
                        }
                        Scene gameOverScene = new Scene(root, 800, 500);
                        HelloApplication.getMainStage().setScene(gameOverScene);
                    });

                    break;
                }

                if(!wave.getShouldContinue())
                    break;

                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }


        }).start();
    }

    public void loseLevelSix(wave6 wave){
        new Thread(() ->{
            boolean end=false;
            while(true){
                for (Zombie zombie: wave6.allZombies){
                    if(zombie.getZombieImageView().localToScene(0, 0).getX()<=0){
                        zombie.getZombieImageView().setVisible(true);
                        wave.setShouldContinue(false);
                        end=true;
                        break;
                    }
                }

                if(end){
                    Login.player.setLostLevels(Login.player.getLostLevels() +1);
                    Login.player.setScore(Login.player.getScore()-(Login.player.getLevel()+1));

                    PlayerController.getInstance().changeInformation();

                    Platform.runLater(()->{
                        Parent root;
                        FXMLLoader fxmlLoader = new FXMLLoader(GameOver.class.getResource("GameOver.fxml"));
                        try {
                            root = fxmlLoader.load();
                        } catch (IOException e1) {
                            throw new RuntimeException(e1);
                        }
                        Scene gameOverScene = new Scene(root, 800, 500);
                        HelloApplication.getMainStage().setScene(gameOverScene);
                    });

                    break;
                }

                if(!wave.getShouldContinue())
                    break;

                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }


        }).start();
    }

    public void changeInformation(){

        SQL.getInstance().changeInformation();
    }

    public ArrayList<Player> showScoreBoard(){
        ArrayList<Player> allPlayers=SQL.getInstance().showAllUsers();
        Collections.sort(allPlayers);
        return allPlayers;
    }
}
