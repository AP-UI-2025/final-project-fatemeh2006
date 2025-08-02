package Controller.Zombie;


import Model.Zombie.ResistiveZombie.ConeheadZombie;
import Model.Zombie.SimpleZombie.WalkingZombie;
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

public class ZombieWaves extends Thread{

//    public static Set<Zombie> allZombies = new HashSet<>();
//    private final Pane first;
//    private final Pane second;
//    private final Pane third;
//    private final Pane forth;
//    private final Pane fifth;
//    private final ProgressBar progressBar;
//
//    public ZombieWaves(Pane first, Pane second, Pane third, Pane forth, Pane fifth, ProgressBar progressBar){
//        this.first=first;
//        this.second=second;
//        this.third=third;
//        this.forth=forth;
//        this.fifth=fifth;
//        this.progressBar=progressBar;
//    }
//
//
//    @Override
//    public void run(){
//
//        progressBar.setStyle("-fx-accent: #7CFC00;");
//        progressBar.setProgress(0);
//
//        Timeline suddenTimeline=new Timeline(new KeyFrame(Duration.seconds(300), actionEvent -> {
//            for (int i = 0; i < 2; i++) {
//                WalkingZombie newWalkingZombie = new WalkingZombie();
//
//                allZombies.add(newWalkingZombie);
//                if ((i % 5) == 1)
//                    first.getChildren().add(newWalkingZombie.getZombieImageView());
//                if (i % 5 == 0)
//                    fifth.getChildren().add(newWalkingZombie.getZombieImageView());
//
//                TranslateTransition transition=new TranslateTransition();
//                newWalkingZombie.setZombieTransition(transition);
//                transition.setDuration(Duration.millis(70000));
//                transition.setNode(newWalkingZombie.getZombieImageView());
//                transition.setByX(-800);
//                transition.play();
//
//
//            }
//
//            for (int i = 2; i < 5; i++) {
//                ConeheadZombie newConeheadZombie=new ConeheadZombie();
//
//                allZombies.add(newConeheadZombie);
//                if ((i % 5) == 2)
//                    second.getChildren().add(newConeheadZombie.getZombieImageView());
//                if (i % 5 == 3)
//                    third.getChildren().add(newConeheadZombie.getZombieImageView());
//                if (i % 5 == 4)
//                    forth.getChildren().add(newConeheadZombie.getZombieImageView());
//
//                TranslateTransition transition=new TranslateTransition();
//                newConeheadZombie.setZombieTransition(transition);
//                transition.setDuration(Duration.millis(newConeheadZombie.getZombieSpeed().getMilliDuration()));
//                transition.setNode(newConeheadZombie.getZombieImageView());
//                transition.setByX(-800);
//                transition.play();
//            }
//
//            PauseTransition pause=new PauseTransition(Duration.seconds(20));
//            pause.play();
//            pause.setOnFinished(event->{
//
//                for (int i = 0; i < 5; i++) {
//                    WalkingZombie newWalkingZombie = new WalkingZombie();
//                    allZombies.add(newWalkingZombie);
//                    if ((i % 5) == 1)
//                        first.getChildren().add(newWalkingZombie.getZombieImageView());
//                    if ((i % 5) == 2)
//                        second.getChildren().add(newWalkingZombie.getZombieImageView());
//                    if (i % 5 == 3)
//                        third.getChildren().add(newWalkingZombie.getZombieImageView());
//                    if (i % 5 == 4)
//                        forth.getChildren().add(newWalkingZombie.getZombieImageView());
//                    if (i % 5 == 0)
//                        fifth.getChildren().add(newWalkingZombie.getZombieImageView());
//
//                    TranslateTransition transition=new TranslateTransition();
//                    newWalkingZombie.setZombieTransition(transition);
//                    transition.setDuration(Duration.millis(newWalkingZombie.getZombieSpeed().getMilliDuration()));
//                    transition.setNode(newWalkingZombie.getZombieImageView());
//                    transition.setByX(-800);
//                    transition.play();
//
//                }
//
//            });
//
//
//
//        }));
//        suddenTimeline.setCycleCount(2);
//        suddenTimeline.play();
//
//        for (int i = 0; i < 30; i++) {
//            try {
//                Thread.sleep(20000);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//
//            WalkingZombie newWalkingZombie = new WalkingZombie();
//            ConeheadZombie newConeheadZombie=new ConeheadZombie();
//
//            int finalI = i;
//            Platform.runLater(() -> {
//
//                TranslateTransition transition=new TranslateTransition();
//                transition.setByX(-800);
//
//                if ((finalI % 5) == 1)
//                {
//                    first.getChildren().add(newWalkingZombie.getZombieImageView());
//                    allZombies.add(newWalkingZombie);
//                    transition.setNode(newWalkingZombie.getZombieImageView());
//                    newWalkingZombie.setZombieTransition(transition);
//                    transition.setDuration(Duration.millis(newWalkingZombie.getZombieSpeed().getMilliDuration()));
//                }
//                if ((finalI % 5) == 2)
//                {
//                    second.getChildren().add(newWalkingZombie.getZombieImageView());
//                    allZombies.add(newWalkingZombie);
//                    transition.setNode(newWalkingZombie.getZombieImageView());
//                    newWalkingZombie.setZombieTransition(transition);
//                    transition.setDuration(Duration.millis(newWalkingZombie.getZombieSpeed().getMilliDuration()));
//                }
//                if (finalI % 5 == 3)
//                {
//                    third.getChildren().add(newConeheadZombie.getZombieImageView());
//                    allZombies.add(newConeheadZombie);
//                    transition.setNode(newConeheadZombie.getZombieImageView());
//                    newConeheadZombie.setZombieTransition(transition);
//                    transition.setDuration(Duration.millis(newConeheadZombie.getZombieSpeed().getMilliDuration()));
//                }
//                if (finalI % 5 == 4)
//                {
//                    forth.getChildren().add(newWalkingZombie.getZombieImageView());
//                    allZombies.add(newWalkingZombie);
//                    transition.setNode(newWalkingZombie.getZombieImageView());
//                    newWalkingZombie.setZombieTransition(transition);
//                    transition.setDuration(Duration.millis(newWalkingZombie.getZombieSpeed().getMilliDuration()));
//                }
//                if (finalI % 5 == 0)
//                {
//                    fifth.getChildren().add(newConeheadZombie.getZombieImageView());
//                    allZombies.add(newConeheadZombie);
//                    transition.setNode(newConeheadZombie.getZombieImageView());
//                    newConeheadZombie.setZombieTransition(transition);
//                    transition.setDuration(Duration.millis(newConeheadZombie.getZombieSpeed().getMilliDuration()));
//                }
//
//                transition.play();
//
//                progressBar.setProgress(progressBar.getProgress() + 1.0/ 30);
//            });
//        }
//    }
}
