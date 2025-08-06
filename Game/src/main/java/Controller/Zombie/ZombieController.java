package Controller.Zombie;

import Model.Plant.DefensivePlant.WallNut;
import Model.Plant.Plant;
import Model.Zombie.Zombie;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

import java.util.Set;

public class ZombieController {
    private static ZombieController instance;

    private ZombieController(){

    }

    public static ZombieController getInstance(){
        if(instance==null)
            instance=new ZombieController();
        return instance;
    }

    public void eatPlant(Zombie zombie, Pane mainPane, Plant plant){


        zombie.getZombieTransition().stop();
        zombie.getZombieImageView().setImage(zombie.getEatingImage());

        PauseTransition pause=new PauseTransition(Duration.seconds(zombie.getPowerToDestroyPlant()));
        pause.play();

        pause.setOnFinished(actionEvent -> {
            mainPane.getChildren().remove(plant.getPlantImageView());
            plant.setKilled(true);
            zombie.getZombieImageView().setImage(zombie.getWalkingImage());
            zombie.getZombieTransition().play();

        });
    }

    public void eatOtherPlants(Plant plant, Pane cell, Set<Zombie> allZombies){
        new Thread(()->{
            while (true) {

                try{
                    for (Zombie zombie: allZombies) {
                        double deltaX = Math.abs(zombie.getZombieImageView().localToScene(0, 0).getX() - plant.getPlantImageView().localToScene(0, 0).getX());
                        double deltaY = Math.abs(zombie.getZombieImageView().localToScene(0, 0).getY() - plant.getPlantImageView().localToScene(0, 0).getY());

                        if ((int) deltaX < 25 && (int) deltaY<50 ) {

                            Platform.runLater(() -> {
                                zombie.getZombieTransition().stop();
                                zombie.getZombieImageView().setImage(zombie.getEatingImage());

                                PauseTransition pause=new PauseTransition(Duration.seconds(zombie.getPowerToDestroyPlant()));
                                pause.play();

                                pause.setOnFinished(actionEvent -> {
                                    cell.getChildren().remove(plant.getPlantImageView());
                                    plant.setKilled(true);
                                    zombie.getZombieImageView().setImage(zombie.getWalkingImage());
                                    zombie.getZombieTransition().play();

                                });
                            });

                        }
                    }
                }
                catch (Exception e){
                    System.out.println(e.getMessage());
                }

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    // این خط مهم است، می‌گوییم ترد توسط interrupt متوقف شده است
                    Thread.currentThread().interrupt(); // مجدداً علامت‌گذاری می‌کنیم
                    break; // حلقه را ترک می‌کنیم
                }
            }

        }).start();

    }

    public void killZombie(Pane mainPane,Zombie zombie,Plant peaShooter,Set<Zombie> allZombies){
        mainPane.getChildren().remove(zombie.getZombieImageView());
        zombie.getZombieImageView().setVisible(false);
        zombie.getZombieTransition().stop();
        peaShooter.setIsAttacking(null);
        allZombies.remove(zombie);
    }

}
