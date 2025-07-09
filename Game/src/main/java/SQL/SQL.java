package SQL;

import Controller.PlayerController;
import Model.Player;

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
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        try {
            resultSet = s.executeQuery(sqlCom);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }


        try {
            if (resultSet.next()) {
                int count = resultSet.getInt("total");

                try {
                    connection.close();
                } catch (SQLException e) {
                    System.out.println(e.getMessage());
                }

                return count;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        try {
            connection.close();
        } catch (SQLException e) {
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
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        try {
            s.execute(sqlCom);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return "This username is already taken";
        }
        try {
            connection.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return "It is done successfully!";
    }

    public String login(String userName) {

        String passWord = "";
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
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        try {
            resultSet = s.executeQuery(sqlCom);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        try {
            if (resultSet.next()) {
                passWord = resultSet.getString("password");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        try {
            connection.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }


        return passWord;


    }
}


