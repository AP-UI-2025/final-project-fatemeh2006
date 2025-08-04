package Controller.Zombie.Waves;

import Model.Zombie.ResistiveZombie.ConeheadZombie;
import Model.Zombie.ResistiveZombie.ScreenDoorZombie;
import Model.Zombie.SimpleZombie.WalkingZombie;
import Model.Zombie.SpecialZombie.FirstNewspaperZombie;
import Model.Zombie.SpecialZombie.FlagZombie;
import Model.Zombie.Zombie;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

import java.util.HashSet;
import java.util.Set;

public class wave6 extends Thread{

    public static Set<Zombie> allZombies = new HashSet<>();
    private final Pane first;
    private final Pane second;
    private final Pane third;
    private final Pane forth;
    private final Pane fifth;
    private final ProgressBar progressBar;

    public wave6(Pane first, Pane second, Pane third, Pane forth, Pane fifth, ProgressBar progressBar){
        this.first=first;
        this.second=second;
        this.third=third;
        this.forth=forth;
        this.fifth=fifth;
        this.progressBar=progressBar;
    }


    @Override
    public void run(){

        progressBar.setStyle("-fx-accent: #7CFC00;");
        progressBar.setProgress(0);

        Timeline suddenTimeline=new Timeline(new KeyFrame(Duration.seconds(300), actionEvent -> {
            for (int i = 0; i < 2; i++) {
                FlagZombie newFlagZombie = new FlagZombie();

                allZombies.add(newFlagZombie);
                if ((i % 5) == 1)
                    first.getChildren().add(newFlagZombie.getZombieImageView());
                if (i % 5 == 0)
                    fifth.getChildren().add(newFlagZombie.getZombieImageView());

                TranslateTransition transition=new TranslateTransition();
                newFlagZombie.setZombieTransition(transition);
                transition.setDuration(Duration.millis(70000));
                transition.setNode(newFlagZombie.getZombieImageView());
                transition.setByX(-800);
                transition.play();


            }

            for (int i = 2; i < 5; i++) {
                ScreenDoorZombie newScreenDoorZombie=new ScreenDoorZombie();

                allZombies.add(newScreenDoorZombie);
                if ((i % 5) == 2)
                    second.getChildren().add(newScreenDoorZombie.getZombieImageView());
                if (i % 5 == 3)
                    third.getChildren().add(newScreenDoorZombie.getZombieImageView());
                if (i % 5 == 4)
                    forth.getChildren().add(newScreenDoorZombie.getZombieImageView());

                TranslateTransition transition=new TranslateTransition();
                newScreenDoorZombie.setZombieTransition(transition);
                transition.setDuration(Duration.millis(newScreenDoorZombie.getZombieSpeed().getMilliDuration()));
                transition.setNode(newScreenDoorZombie.getZombieImageView());
                transition.setByX(-800);
                transition.play();
            }

            PauseTransition pause=new PauseTransition(Duration.seconds(20));
            pause.play();
            pause.setOnFinished(event->{

                for (int i = 0; i < 5; i++) {
                    FirstNewspaperZombie newNewspaperZombie = new FirstNewspaperZombie();
                    allZombies.add(newNewspaperZombie);
                    if ((i % 5) == 1)
                        first.getChildren().add(newNewspaperZombie.getZombieImageView());
                    if ((i % 5) == 2)
                        second.getChildren().add(newNewspaperZombie.getZombieImageView());
                    if (i % 5 == 3)
                        third.getChildren().add(newNewspaperZombie.getZombieImageView());
                    if (i % 5 == 4)
                        forth.getChildren().add(newNewspaperZombie.getZombieImageView());
                    if (i % 5 == 0)
                        fifth.getChildren().add(newNewspaperZombie.getZombieImageView());

                    TranslateTransition transition=new TranslateTransition();
                    newNewspaperZombie.setZombieTransition(transition);
                    transition.setDuration(Duration.millis(newNewspaperZombie.getZombieSpeed().getMilliDuration()));
                    transition.setNode(newNewspaperZombie.getZombieImageView());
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

            FlagZombie newFlagZombie = new FlagZombie();
            ConeheadZombie newConeheadZombie=new ConeheadZombie();

            int finalI = i;
            Platform.runLater(() -> {

                TranslateTransition transition=new TranslateTransition();
                transition.setByX(-800);

                if ((finalI % 5) == 1)
                {
                    first.getChildren().add(newFlagZombie.getZombieImageView());
                    allZombies.add(newFlagZombie);
                    transition.setNode(newFlagZombie.getZombieImageView());
                    newFlagZombie.setZombieTransition(transition);
                    transition.setDuration(Duration.millis(newFlagZombie.getZombieSpeed().getMilliDuration()));
                }
                if ((finalI % 5) == 2)
                {
                    second.getChildren().add(newFlagZombie.getZombieImageView());
                    allZombies.add(newFlagZombie);
                    transition.setNode(newFlagZombie.getZombieImageView());
                    newFlagZombie.setZombieTransition(transition);
                    transition.setDuration(Duration.millis(newFlagZombie.getZombieSpeed().getMilliDuration()));
                }
                if (finalI % 5 == 3)
                {
                    third.getChildren().add(newConeheadZombie.getZombieImageView());
                    allZombies.add(newConeheadZombie);
                    transition.setNode(newConeheadZombie.getZombieImageView());
                    newConeheadZombie.setZombieTransition(transition);
                    transition.setDuration(Duration.millis(newConeheadZombie.getZombieSpeed().getMilliDuration()));
                }
                if (finalI % 5 == 4)
                {
                    forth.getChildren().add(newFlagZombie.getZombieImageView());
                    allZombies.add(newFlagZombie);
                    transition.setNode(newFlagZombie.getZombieImageView());
                    newFlagZombie.setZombieTransition(transition);
                    transition.setDuration(Duration.millis(newFlagZombie.getZombieSpeed().getMilliDuration()));
                }
                if (finalI % 5 == 0)
                {
                    fifth.getChildren().add(newConeheadZombie.getZombieImageView());
                    allZombies.add(newConeheadZombie);
                    transition.setNode(newConeheadZombie.getZombieImageView());
                    newConeheadZombie.setZombieTransition(transition);
                    transition.setDuration(Duration.millis(newConeheadZombie.getZombieSpeed().getMilliDuration()));
                }

                transition.play();

                progressBar.setProgress(progressBar.getProgress() + 1.0/ 30);
            });
        }
    }
}

