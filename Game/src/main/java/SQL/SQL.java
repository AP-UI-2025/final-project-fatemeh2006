package SQL;

import Model.Plant.DefensivePlant.WallNut;
import Model.Plant.ExplosivePlant.Day.CherryBomb;
import Model.Plant.ExplosivePlant.Night.DoomShroom;
import Model.Plant.ExplosivePlant.Night.IceShroom;
import Model.Plant.Plant;
import Model.Plant.SunMakerPlant.Night.BigSunShroom;
import Model.Plant.WarriorPlant.Day.Repeater;
import Model.Plant.WarriorPlant.Day.SnowPea;
import Model.Plant.WarriorPlant.Night.FumeShroom;
import Model.Plant.WarriorPlant.Night.PuffShroom;
import Model.Plant.WarriorPlant.Night.ScaredyShroom;
import Model.Player;
import org.example.game.Login;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;

public class SQL {

    private static SQL instance;

    String URL = "jdbc:mysql://localhost/game";
    String username = "root";
    String password = "";

    private SQL() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }


    }

    public static SQL getInstance() {
        if (instance == null) {
            instance = new SQL();
        }
        return instance;

    }

    public int countPlayers() {

        Connection connection = null;

        try {
            connection = DriverManager.getConnection(URL, username, password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        String sqlCom = "SELECT COUNT(*) AS total FROM players";
        Statement s = null;
        ResultSet resultSet = null;
        try {
            s = connection.prepareStatement(sqlCom);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            resultSet = s.executeQuery(sqlCom);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


        try {
            if (resultSet.next()) {
                int count = resultSet.getInt("total");

                try {
                    connection.close();
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }

                return count;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            connection.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return 0;
    }

    public String addPlayer(Player player) {


        Connection connection = null;

        try {
            connection = DriverManager.getConnection(URL, username, password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }


        String sqlCom = String.format("INSERT INTO players (ID, username, password, level, availablePlants, wonLevels, lostLevels, score) VALUES (%s, '%s', '%s', %s, '%s', %s, %s, %s)", player.getUniqueCode(), player.getUsername(), player.getPassword(), player.getLevel(), player.availablePlantsToString(), player.getWonLevels(), player.getLostLevels(), player.getScore());
        Statement s = null;
        try {
            s = connection.prepareStatement(sqlCom);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            s.execute(sqlCom);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return "This username is already taken";
        }
        try {
            connection.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return "It is done successfully!";
    }

    public ResultSet login(String userName) {

        Connection connection = null;

        try {
            connection = DriverManager.getConnection(URL, username, password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        String sqlCom = String.format("Select * from players WHERE username='%s'", userName);
        Statement s = null;
        ResultSet resultSet = null;
        try {
            s = connection.prepareStatement(sqlCom);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            resultSet = s.executeQuery(sqlCom);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

//        try {
//            connection.close();
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }

        return resultSet;
    }

    public void changeInformation(){
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(URL, username, password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        String sqlCom = String.format("UPDATE players SET level=%s WHERE username='%s'", Login.player.getLevel(),Login.player.getUsername());
        Statement s = null;
        try {
            s = connection.prepareStatement(sqlCom);
            s.execute(sqlCom);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        String sqlCom1 = String.format("UPDATE players SET wonLevels=%s WHERE username='%s'", Login.player.getWonLevels(),Login.player.getUsername());
        Statement s1 = null;
        try {
            s1 = connection.prepareStatement(sqlCom1);
            s1.execute(sqlCom1);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        String sqlCom2 = String.format("UPDATE players SET lostLevels=%s WHERE username='%s'", Login.player.getLostLevels(),Login.player.getUsername());
        Statement s2 = null;
        try {
            s2 = connection.prepareStatement(sqlCom2);
            s2.execute(sqlCom2);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        String sqlCom3 = String.format("UPDATE players SET score=%s WHERE username='%s'", Login.player.getScore(),Login.player.getUsername());
        Statement s3 = null;
        try {
            s3 = connection.prepareStatement(sqlCom3);
            s3.execute(sqlCom3);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        String sqlCom4 = String.format("UPDATE players SET availablePlants='%s' WHERE username='%s'", Login.player.availablePlantsToString(),Login.player.getUsername());
        Statement s4 = null;
        try {
            s4 = connection.prepareStatement(sqlCom4);
            s4.execute(sqlCom4);
            connection.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public ArrayList<Player> showAllUsers(){

        Connection connection = null;

        try {
            connection = DriverManager.getConnection(URL, username, password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        String sqlCom = "Select * from players";
        Statement s = null;
        ResultSet resultSet = null;
        try {
            s = connection.prepareStatement(sqlCom);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            resultSet = s.executeQuery(sqlCom);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        ArrayList<Player> allPlayers=new ArrayList<>();

        while (true){
            try {
                if (!resultSet.next()) break;
                else{


                    String username=resultSet.getString("username");
                    String password=resultSet.getString("password");
                    int level=resultSet.getInt("level");
                    int lostLevels=resultSet.getInt("lostLevels");
                    int wonLevels=resultSet.getInt("wonLevels");
                    int score=resultSet.getInt("score");

                    Player player=new Player(username,password);
                    player.setLevel(level);
                    player.setLostLevels(lostLevels);
                    player.setWonLevels(wonLevels);
                    player.setScore(score);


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


                    allPlayers.add(player);
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        }

        return allPlayers;

    }

    public void changeUsernameAndPassword(String newUsername,String newPassword){

        Connection connection = null;

        try {
            connection = DriverManager.getConnection(URL, username, password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        String sqlCom = String.format("UPDATE players SET username='%s' WHERE username='%s'", newUsername,Login.player.getUsername());
        Statement s = null;
        try {
            s = connection.prepareStatement(sqlCom);
            s.execute(sqlCom);
            Login.player.setUsername(newUsername);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


        String sqlCom1 = String.format("UPDATE players SET password='%s' WHERE username='%s'", newPassword,Login.player.getUsername());
        Statement s1 = null;
        try {
            s1 = connection.prepareStatement(sqlCom1);
            s1.execute(sqlCom1);
            Login.player.setPassword(newPassword);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}


