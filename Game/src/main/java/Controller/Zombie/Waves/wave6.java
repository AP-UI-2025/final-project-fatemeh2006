package Controller.Zombie.Waves;

import Controller.PlayerController;
import Model.Plant.ExplosivePlant.Night.DoomShroom;
import Model.Plant.ExplosivePlant.Night.IceShroom;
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

public class wave6 extends Thread{

    public static Set<Zombie> allZombies = new HashSet<>();
    private final Pane first;
    private final Pane second;
    private final Pane third;
    private final Pane forth;
    private final Pane fifth;
    private final ProgressBar progressBar;
    private boolean shouldContinue=true;

    public wave6(Pane first, Pane second, Pane third, Pane forth, Pane fifth, ProgressBar progressBar){
        this.first=first;
        this.second=second;
        this.third=third;
        this.forth=forth;
        this.fifth=fifth;
        this.progressBar=progressBar;
    }

    public boolean getShouldContinue() {
        return shouldContinue;
    }

    public void setShouldContinue(boolean shouldContinue) {
        this.shouldContinue = shouldContinue;
    }

    @Override
    public void run(){

        progressBar.setStyle("-fx-accent: #7CFC00;");
        progressBar.setProgress(0);

        Timeline suddenTimeline=new Timeline(new KeyFrame(Duration.seconds(200), actionEvent -> {
            if(shouldContinue){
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
            }

        }));
        suddenTimeline.setCycleCount(3);
        suddenTimeline.play();

        suddenTimeline.setOnFinished(actionEvent->{

            PauseTransition pauseTransition = new PauseTransition(Duration.seconds(45));
            pauseTransition.play();
            pauseTransition.setOnFinished(actionEvent1 -> {

                Platform.runLater(() -> {

                    if (shouldContinue) {

                        Login.player.setLevel(Login.player.getLevel()+1);
                        Login.player.setWonLevels(Login.player.getWonLevels()+1);
                        Login.player.setScore(Login.player.getScore()+(Login.player.getLevel()*2));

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

        for (int i = 0; i < 30; i++) {
            try {
                Thread.sleep(20000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            if(shouldContinue){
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

            else
                break;
        }
    }
}

