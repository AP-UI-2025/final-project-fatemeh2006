package Model;

import Model.Plant.Plant;
import Model.Plant.SunMakerPlant.Day.Sunflower;
import Model.Plant.WarriorPlant.Day.PeaShooter;
import SQL.SQL;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class Player implements Comparable<Player> {

    private final int uniqueCode;
    private String username;
    private String password;
    private ArrayList<Plant> availablePlants=new ArrayList<>();
    private int level;
    private int wonLevels;
    private int lostLevels;
    private int score;

    public Player( String username, String password) {
        this.uniqueCode = SQL.getInstance().countPlayers()+1;
        this.username = username;
        this.password = password;
        this.level =0;
        availablePlants.add(new Sunflower());
        availablePlants.add(new PeaShooter());
        this.wonLevels=0;
        this.lostLevels=0;
        this.score=0;
    }

    public int getUniqueCode() {
        return uniqueCode;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public ArrayList<Plant> getAvailablePlants() {
        return availablePlants;
    }

    public void setAvailablePlants(ArrayList<Plant> availablePlants) {
        this.availablePlants = availablePlants;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String availablePlantsToString(){
        StringBuilder result= new StringBuilder();

        for (int i = 0; i < availablePlants.size(); i++) {
            result.append(i + 1).append("_").append(availablePlants.get(i).getPlantName()).append("\n");
        }

        return result.toString();
    }

    public int getWonLevels() {
        return wonLevels;
    }

    public void setWonLevels(int wonLevels) {
        this.wonLevels = wonLevels;
    }

    public int getLostLevels() {
        return lostLevels;
    }

    public void setLostLevels(int lostLevels) {
        this.lostLevels = lostLevels;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }


    @Override
    public int compareTo(@NotNull Player o) {
        return Integer.compare(o.score,this.score);
    }
}
