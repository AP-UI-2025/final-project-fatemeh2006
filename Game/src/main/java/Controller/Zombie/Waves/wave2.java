package Controller.Zombie.Waves;

import Controller.PlayerController;
import Model.Plant.DefensivePlant.WallNut;
import Model.Plant.ExplosivePlant.Day.CherryBomb;
import Model.Plant.WarriorPlant.Day.Repeater;
import Model.Plant.WarriorPlant.Day.SnowPea;
import Model.Zombie.ResistiveZombie.ConeheadZombie;
import Model.Zombie.SimpleZombie.WalkingZombie;
import Model.Zombie.Zombie;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import org.example.game.HelloApplication;
import org.example.game.Login;
import org.example.game.Win;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class wave2 extends Thread{

    public static Set<Zombie> allZombies = new HashSet<>();
    private final Pane first;
    private final Pane second;
    private final Pane third;
    private final Pane forth;
    private final Pane fifth;
    private final ProgressBar progressBar;
    private boolean shouldContinue=true;

    public wave2(Pane first, Pane second, Pane third, Pane forth, Pane fifth, ProgressBar progressBar){
        this.first=first;
        this.second=second;
        this.third=third;
        this.forth=forth;
        this.fifth=fifth;
        this.progressBar=progressBar;
    }

    public boolean getShouldContinue(){
        return  shouldContinue;
    }

    public void setShouldContinue(boolean shouldContinue) {
        this.shouldContinue = shouldContinue;
    }

    @Override
    public void run(){

        progressBar.setStyle("-fx-accent: #7CFC00;");
        progressBar.setProgress(0);

        Timeline suddenTimeline=new Timeline(new KeyFrame(Duration.seconds(100), actionEvent -> {
            if(shouldContinue){


                for (int i = 0; i < 2; i++) {
                    WalkingZombie newWalkingZombie = new WalkingZombie();

                    allZombies.add(newWalkingZombie);
                    if ((i % 5) == 1)
                        first.getChildren().add(newWalkingZombie.getZombieImageView());
                    if (i % 5 == 0)
                        fifth.getChildren().add(newWalkingZombie.getZombieImageView());

                    TranslateTransition transition=new TranslateTransition();
                    newWalkingZombie.setZombieTransition(transition);
                    transition.setDuration(Duration.millis(70000));
                    transition.setNode(newWalkingZombie.getZombieImageView());
                    transition.setByX(-800);
                    transition.play();


                }

                for (int i = 2; i < 5; i++) {
                    ConeheadZombie newConeheadZombie=new ConeheadZombie();

                    allZombies.add(newConeheadZombie);
                    if ((i % 5) == 2)
                        second.getChildren().add(newConeheadZombie.getZombieImageView());
                    if (i % 5 == 3)
                        third.getChildren().add(newConeheadZombie.getZombieImageView());
                    if (i % 5 == 4)
                        forth.getChildren().add(newConeheadZombie.getZombieImageView());

                    TranslateTransition transition=new TranslateTransition();
                    newConeheadZombie.setZombieTransition(transition);
                    transition.setDuration(Duration.millis(newConeheadZombie.getZombieSpeed().getMilliDuration()));
                    transition.setNode(newConeheadZombie.getZombieImageView());
                    transition.setByX(-800);
                    transition.play();
                }

                PauseTransition pause=new PauseTransition(Duration.seconds(20));
                pause.play();
                pause.setOnFinished(event->{

                    for (int i = 0; i < 5; i++) {
                        WalkingZombie newWalkingZombie = new WalkingZombie();
                        allZombies.add(newWalkingZombie);
                        if ((i % 5) == 1)
                            first.getChildren().add(newWalkingZombie.getZombieImageView());
                        if ((i % 5) == 2)
                            second.getChildren().add(newWalkingZombie.getZombieImageView());
                        if (i % 5 == 3)
                            third.getChildren().add(newWalkingZombie.getZombieImageView());
                        if (i % 5 == 4)
                            forth.getChildren().add(newWalkingZombie.getZombieImageView());
                        if (i % 5 == 0)
                            fifth.getChildren().add(newWalkingZombie.getZombieImageView());

                        TranslateTransition transition=new TranslateTransition();
                        newWalkingZombie.setZombieTransition(transition);
                        transition.setDuration(Duration.millis(newWalkingZombie.getZombieSpeed().getMilliDuration()));
                        transition.setNode(newWalkingZombie.getZombieImageView());
                        transition.setByX(-800);
                        transition.play();

                    }

                });

            }

        }));
        suddenTimeline.setCycleCount(2);
        suddenTimeline.play();

        suddenTimeline.setOnFinished(actionEvent -> {

            PauseTransition pauseTransition = new PauseTransition(Duration.seconds(45));
            pauseTransition.play();
            pauseTransition.setOnFinished(actionEvent1 -> {

                Platform.runLater(() -> {

                    if (shouldContinue) {

                        Login.player.setLevel(Login.player.getLevel()+1);
                        Login.player.setWonLevels(Login.player.getWonLevels()+1);
                        Login.player.setScore(Login.player.getScore()+(Login.player.getLevel()*2));
                        Login.player.getAvailablePlants().add(new WallNut());
                        Login.player.getAvailablePlants().add(new CherryBomb());

                        PlayerController.getInstance().changeInformation();

                        Parent root;
                        FXMLLoader fxmlLoader = new FXMLLoader(Win.class.getResource("Win.fxml"));

                        try {
                            root = fxmlLoader.load();
                        } catch (IOException e1) {
                            throw new RuntimeException(e1);
                        }

                        Scene winScene = new Scene(root, 800, 500);
                        HelloApplication.getMainStage().setScene(winScene);

                        shouldContinue=false;

                    }


                });

            });

        });

        for (int i = 0; i < 10; i++) {
            try {
                Thread.sleep(20000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            if(shouldContinue){

                WalkingZombie newWalkingZombie = new WalkingZombie();
                ConeheadZombie newConeheadZombie=new ConeheadZombie();

                int finalI = i;
                Platform.runLater(() -> {

                    TranslateTransition transition = new TranslateTransition();
                    transition.setByX(-800);

                    if ((finalI % 5) == 1) {
                        first.getChildren().add(newWalkingZombie.getZombieImageView());
                        allZombies.add(newWalkingZombie);
                        transition.setNode(newWalkingZombie.getZombieImageView());
                        newWalkingZombie.setZombieTransition(transition);
                        transition.setDuration(Duration.millis(newWalkingZombie.getZombieSpeed().getMilliDuration()));
                    }
                    if ((finalI % 5) == 2) {
                        second.getChildren().add(newWalkingZombie.getZombieImageView());
                        allZombies.add(newWalkingZombie);
                        transition.setNode(newWalkingZombie.getZombieImageView());
                        newWalkingZombie.setZombieTransition(transition);
                        transition.setDuration(Duration.millis(newWalkingZombie.getZombieSpeed().getMilliDuration()));
                    }
                    if (finalI % 5 == 3) {
                        third.getChildren().add(newConeheadZombie.getZombieImageView());
                        allZombies.add(newConeheadZombie);
                        transition.setNode(newConeheadZombie.getZombieImageView());
                        newConeheadZombie.setZombieTransition(transition);
                        transition.setDuration(Duration.millis(newConeheadZombie.getZombieSpeed().getMilliDuration()));
                    }
                    if (finalI % 5 == 4) {
                        forth.getChildren().add(newWalkingZombie.getZombieImageView());
                        allZombies.add(newWalkingZombie);
                        transition.setNode(newWalkingZombie.getZombieImageView());
                        newWalkingZombie.setZombieTransition(transition);
                        transition.setDuration(Duration.millis(newWalkingZombie.getZombieSpeed().getMilliDuration()));
                    }
                    if (finalI % 5 == 0) {
                        fifth.getChildren().add(newConeheadZombie.getZombieImageView());
                        allZombies.add(newConeheadZombie);
                        transition.setNode(newConeheadZombie.getZombieImageView());
                        newConeheadZombie.setZombieTransition(transition);
                        transition.setDuration(Duration.millis(newConeheadZombie.getZombieSpeed().getMilliDuration()));
                    }

                    transition.play();

                    progressBar.setProgress(progressBar.getProgress() + 1.0 / 10);
                });
            }
            else
                break;
        }
    }
}

