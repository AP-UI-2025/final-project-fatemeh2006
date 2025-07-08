package Model;

import Model.Plant.Plant;
import Model.Plant.SunMakerPlant.Day.Sunflower;
import Model.Plant.WarriorPlant.Day.PeaShooter;

import java.util.ArrayList;

public class Player {

    private static int playerCount=0;
    private int uniqueCode;
    private String username;
    private String password;
    private ArrayList<Plant> availablePlants=new ArrayList<>();
    private int level;

    public Player( String username, String password) {
        this.uniqueCode = ++playerCount;
        this.username = username;
        this.password = password;
        this.level =0;
        availablePlants.add(new Sunflower());
        availablePlants.add(new PeaShooter());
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
            result.append(i + 1).append("_").append(availablePlants.get(i)).append("\n");
        }

        return result.toString();
    }
}
