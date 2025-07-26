package Model.Plant.WarriorPlant;

import javafx.scene.paint.Color;

public enum Ball {
    NORMAL(Color.LAWNGREEN),SNOWY(Color.LIGHTSKYBLUE),FOGY(Color.VIOLET),doubleNORMAL(Color.FORESTGREEN);
    private final Color color;

    Ball(Color color){
        this.color=color;
    }

    public Color getColor(){

        return color;
    }

}
