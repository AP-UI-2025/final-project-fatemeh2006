package SQL;

import Controller.PlayerController;
import Model.Player;

import java.sql.*;

public class SQL {

    private static SQL instance;


    String URL="jdbc:mysql://localhost/game";
    String username="root";
    String password="";
    Connection conncetion = null;


    private SQL()  {

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        try
        {
            conncetion=DriverManager.getConnection(URL,username,password);
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    public static SQL getInstance(){
        if(instance==null) {
            instance=new SQL();
        }
        return instance;

    }

//    public boolean check(){
//        if(conncetion==null)
//            return false;
//        else
//            return  true;
//    }

    public void addPlayer(Player player){

        String sqlCom=String.format("INSERT INTO players (ID, username, password, level, availablePlants, wonLevels, lostLevels, score) VALUES (%s, '%s', '%s', %s, '%s', %s, %s, %s)",player.getUniqueCode(),player.getUsername(),player.getPassword(),player.getLevel(),player.availablePlantsToString(),player.getWonLevels(),player.getLostLevels(),player.getScore());
        Statement s= null;
        try {
            s = conncetion.prepareStatement(sqlCom);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        try {
            s.execute(sqlCom);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        try {
            conncetion.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public int countPlayers() throws SQLException {

        String sqlCom="SELECT COUNT(*) AS total FROM players";
        Statement s= null;
        ResultSet resultSet=null;
        try {
            s = conncetion.prepareStatement(sqlCom);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        try {
            resultSet=s.executeQuery(sqlCom);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }


        if(resultSet.next()){
            int count=resultSet.getInt("total");

            try {
                conncetion.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }

            return count;
        }

        try {
            conncetion.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return 0;
    }

}
