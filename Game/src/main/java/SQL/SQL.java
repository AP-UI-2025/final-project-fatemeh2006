package SQL;

import Model.Player;
import org.example.game.Login;

import java.sql.*;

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
}


