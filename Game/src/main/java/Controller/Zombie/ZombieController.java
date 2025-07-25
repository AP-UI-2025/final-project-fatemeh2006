package Controller.Zombie;

import Model.Plant.Plant;
import Model.Zombie.Zombie;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class ZombieController {
    private static ZombieController instance;

    private ZombieController(){

    }

    public static ZombieController getInstance(){
        if(instance==null)
            instance=new ZombieController();
        return instance;
    }

    public void eatPlant(Zombie zombie, Pane mainPane, ImageView peaShooter){
        zombie.getZombieTransition().stop();
        zombie.getZombieImageView().setImage(zombie.getEatingImage());

        PauseTransition pause=new PauseTransition(Duration.seconds(zombie.getPowerToDestroyPlant()));
        pause.play();

        pause.setOnFinished(actionEvent -> {
            mainPane.getChildren().remove(peaShooter);
            zombie.getZombieImageView().setImage(zombie.getWalkingImage());
            zombie.getZombieTransition().play();

        });
    }

    public void eatOtherPlants(Plant plant, Pane mainPane){
        new Thread(()->{


            while (true) {

                for (Zombie zombie: ZombieWaves.allZombies) {
                    double deltaX = Math.abs(zombie.getZombieImageView().localToScene(0, 0).getX() - plant.getPlantImageView().localToScene(0, 0).getX());
                    double deltaY = Math.abs(zombie.getZombieImageView().localToScene(0, 0).getY() - plant.getPlantImageView().localToScene(0, 0).getY());
                    if ((int) deltaX < 55 && (int) deltaY<10 ) {

                        Platform.runLater(() -> {
                            zombie.getZombieTransition().stop();
                            zombie.getZombieImageView().setImage(zombie.getEatingImage());

                            PauseTransition pause=new PauseTransition(Duration.seconds(zombie.getPowerToDestroyPlant()));
                            pause.play();

                            pause.setOnFinished(actionEvent -> {
                                mainPane.getChildren().remove(plant.getPlantImageView());
                                zombie.getZombieImageView().setImage(zombie.getWalkingImage());
                                zombie.getZombieTransition().play();

                            });
                        });

                    }
                }


                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    // این خط مهم است، می‌گوییم ترد توسط interrupt متوقف شده است
                    Thread.currentThread().interrupt(); // مجدداً علامت‌گذاری می‌کنیم
                    break; // حلقه را ترک می‌کنیم
                }
            }

        }).start();

    }

    public void killZombie(Pane mainPane,Zombie zombie,Plant peaShooter){
        mainPane.getChildren().remove(zombie.getZombieImageView());
        zombie.getZombieImageView().setVisible(false);
        zombie.getZombieTransition().stop();
        peaShooter.setIsAttacking(null);
        ZombieWaves.allZombies.remove(zombie);
    }

}
