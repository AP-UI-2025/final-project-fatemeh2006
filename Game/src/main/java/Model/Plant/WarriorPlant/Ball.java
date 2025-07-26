package Model.Plant.WarriorPlant;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public enum Ball {
    NORMAL(Color.LAWNGREEN),SNOWY(Color.LIGHTSKYBLUE),FOGY(Color.VIOLET),doubleNORMAL(Color.FORESTGREEN);
    private final Circle pea;

    Ball(Color color){
        this.pea =new Circle();
        pea.setRadius(10);
        pea.setFill(color);
    }

    public Circle getPea(){
        return pea;
    }

}
