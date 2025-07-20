package Controller.Zombie;

import Model.Zombie.SimpleZombie.Zombie;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

import java.util.ArrayList;

public class ZombieController extends Thread{

    private static ArrayList<Zombie> allZombie = new ArrayList<>();
    private Pane first;
    private Pane second;
    private Pane third;
    private Pane forth;
    private Pane fifth;

    public ZombieController( Pane first,Pane second, Pane third, Pane forth, Pane fifth){
        this.first=first;
        this.second=second;
        this.third=third;
        this.forth=forth;
        this.fifth=fifth;
    }


    @Override
    public void run(){

        Timeline suddenTimeline=new Timeline(new KeyFrame(Duration.seconds(30), actionEvent -> {
            for (int i = 0; i < 5; i++) {
                Zombie newZombie = new Zombie();
                allZombie.add(newZombie);
                int finalI = i;
                if ((finalI % 5) == 1)
                    first.getChildren().add(newZombie.getWalkingImageView());
                if ((finalI % 5) == 2)
                    second.getChildren().add(newZombie.getWalkingImageView());
                if (finalI % 5 == 3)
                    third.getChildren().add(newZombie.getWalkingImageView());
                if (finalI % 5 == 4)
                    forth.getChildren().add(newZombie.getWalkingImageView());
                if (finalI % 5 == 0)
                    fifth.getChildren().add(newZombie.getWalkingImageView());

                TranslateTransition transition=new TranslateTransition();
                transition.setDuration(Duration.millis(70000));
                transition.setNode(newZombie.getWalkingImageView());

                transition.setByX(-600);

                transition.play();
            }
        }));
        suddenTimeline.setCycleCount(2);
        suddenTimeline.play();

        for (int i = 0; i < 10; i++) {
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            Zombie newZombie = new Zombie();
            allZombie.add(newZombie);
            int finalI = i;
            Platform.runLater(() -> {
                if ((finalI % 5) == 1)
                    first.getChildren().add(newZombie.getWalkingImageView());
                if ((finalI % 5) == 2)
                    second.getChildren().add(newZombie.getWalkingImageView());
                if (finalI % 5 == 3)
                    third.getChildren().add(newZombie.getWalkingImageView());
                if (finalI % 5 == 4)
                    forth.getChildren().add(newZombie.getWalkingImageView());
                if (finalI % 5 == 0)
                    fifth.getChildren().add(newZombie.getWalkingImageView());

                TranslateTransition transition=new TranslateTransition();
                transition.setDuration(Duration.millis(70000));
                transition.setNode(newZombie.getWalkingImageView());

                transition.setByX(-600);

                transition.play();
            });
        }



    }


}
