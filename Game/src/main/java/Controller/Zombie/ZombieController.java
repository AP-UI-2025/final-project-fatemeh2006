package Controller.Zombie;

import Model.Zombie.SimpleZombie.Zombie;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

import java.util.ArrayList;

public class ZombieController extends Thread{

    public static ArrayList<Zombie> allZombie = new ArrayList<>();
    private Pane first;
    private Pane second;
    private Pane third;
    private Pane forth;
    private Pane fifth;
    private ProgressBar progressBar;

    public ZombieController( Pane first,Pane second, Pane third, Pane forth, Pane fifth,ProgressBar progressBar){
        this.first=first;
        this.second=second;
        this.third=third;
        this.forth=forth;
        this.fifth=fifth;
        this.progressBar=progressBar;
    }


    @Override
    public void run(){

        Timeline suddenTimeline=new Timeline(new KeyFrame(Duration.seconds(300), actionEvent -> {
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

                transition.setByX(-800);

                transition.play();
            }

            PauseTransition pause=new PauseTransition(Duration.seconds(20));

            pause.play();

            pause.setOnFinished(event->{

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

                    transition.setByX(-800);

                    transition.play();
                }

            });



        }));
        suddenTimeline.setCycleCount(2);
        suddenTimeline.play();

        for (int i = 0; i < 30; i++) {
            try {
                Thread.sleep(20000);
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

                transition.setByX(-800);

                transition.play();

                    progressBar.setProgress(progressBar.getProgress() + 1.0/ 30);
            });
        }



    }


}
