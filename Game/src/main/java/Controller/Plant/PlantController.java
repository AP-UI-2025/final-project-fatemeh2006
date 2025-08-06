package Controller.Plant;

import Controller.Zombie.ZombieController;
import Controller.Zombie.ZombieWaves;
import Model.Plant.DefensivePlant.WallNut;
import Model.Plant.ExplosivePlant.Day.CherryBomb;
import Model.Plant.ExplosivePlant.Night.DoomShroom;
import Model.Plant.Plant;
import Model.Plant.SunMakerPlant.Day.Sunflower;
import Model.Plant.SunMakerPlant.ProductionSpeed;
import Model.Plant.SunMakerPlant.SunMakerPlant;
import Model.Plant.WarriorPlant.Night.ScaredyShroom;
import Model.Plant.WarriorPlant.WarriorPlant;
import Model.Sun.Sun;
import Model.Zombie.SpecialZombie.FirstNewspaperZombie;
import Model.Zombie.SpecialZombie.SecondNewspaperZombie;
import Model.Zombie.Zombie;
import javafx.animation.PauseTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.util.Duration;
import org.example.game.*;

import java.nio.file.Paths;
import java.util.Set;

public class PlantController {
    private static PlantController instance;

    private PlantController(){

    }

    public static PlantController getInstance(){
        if(instance==null){
            instance=new PlantController();
        }
        return instance;
    }

    public void produceSun(SunMakerPlant sunMakerPlant, Pane pane, int level){

            new Thread(() ->{

                while(true){

                    try {
                           Thread.sleep(sunMakerPlant.getProductionSpeed().getMilliDuration());
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    Platform.runLater(() -> {
                        try {
                            Image sunImage = new Image(Paths.get(new Sun().getImagePath()).toUri().toString());
                            ImageView sunImageView = new ImageView(sunImage);
                            sunImageView.setVisible(true);
                            pane.getChildren().add(sunImageView);
                            sunImageView.setX(sunMakerPlant.getPlantImageView().localToScene(0,0).getX()+30);
                            sunImageView.setY(sunMakerPlant.getPlantImageView().localToScene(0,0).getY());
                            sunImageView.setFitWidth(sunMakerPlant.getProductionSpeed().getSunSize());
                            sunImageView.setFitHeight(sunMakerPlant.getProductionSpeed().getSunSize());
                            sunImageView.setPreserveRatio(true);

                            sunImageView.setOnMouseClicked(mouseEvent -> {
                                sunImageView.setVisible(false);
                                if(level==1)
                                    Game1.sunScoreCount+=sunMakerPlant.getProductionRateInEveryCycle();
                                if(level==2)
                                    Game2.sunScoreCount+=sunMakerPlant.getProductionRateInEveryCycle();
                                if(level==3)
                                    Game3.sunScoreCount+=sunMakerPlant.getProductionRateInEveryCycle();
                                if(level==4)
                                    Game4.sunScoreCount+=sunMakerPlant.getProductionRateInEveryCycle();
                                if(level==5)
                                    Game5.sunScoreCount+=sunMakerPlant.getProductionRateInEveryCycle();
                                if(level==6)
                                    Game6.sunScoreCount+=sunMakerPlant.getProductionRateInEveryCycle();
                            });

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });
                }

            }).start();

        }

        public void attackZombie(Zombie zombie, Circle pea, TranslateTransition transition, Pane cell, Plant plant, WarriorPlant warriorPlant, boolean[] isStopped, Set<Zombie> allZombies){
            Thread threadUpper = new Thread(() -> {

                while (!Thread.currentThread().isInterrupted()) {

                    if(zombie instanceof FirstNewspaperZombie && zombie.getZombieHealthInteger()<=35){

                            SecondNewspaperZombie secondNewspaperZombie=new SecondNewspaperZombie();
                            zombie.setZombieSpeed(secondNewspaperZombie.getZombieSpeed());
                            zombie.setWalkingImage(secondNewspaperZombie.getWalkingImage());
                            zombie.setEatingImage(secondNewspaperZombie.getEatingImage());
                            zombie.getZombieImageView().setImage(secondNewspaperZombie.getWalkingImage());
                            break;

                    }

                    else{
                        double deltaX = Math.abs(zombie.getZombieImageView().localToScene(0, 0).getX() - plant.getPlantImageView().localToScene(0, 0).getX());
                        Platform.runLater(() -> {

                            zombie.setZombieHealthInteger(zombie.getZombieHealthInteger()-warriorPlant.getOffensePower().getPowerToDecreaseZombieHealth());
                            if(zombie.getZombieHealthInteger()<=0)
                            {
                                pea.setVisible(false);
                                transition.stop();

                                ZombieController.getInstance().killZombie(cell,zombie, plant,allZombies);

                                isStopped[0]=true;
                                return;
                            }

                            transition.stop();
                            transition.setByX(deltaX);
                            transition.play();


                        });

                        if(isStopped[0])
                            break;

                        if((int) deltaX <50 && plant instanceof ScaredyShroom scaredyShroom){
                            plant.getPlantImageView().setImage(scaredyShroom.getCryingImage());
                        }

                        if ((int) deltaX <25) {
                            pea.setVisible(false);
                            transition.stop();


                            ZombieController.getInstance().eatPlant(zombie, cell, plant);

                            break;
                        }

                        try {
                            Thread.sleep(warriorPlant.getOffenseSpeed().getMilliDuration()+150);
                        } catch (InterruptedException e) {
                            // این خط مهم است، می‌گوییم ترد توسط interrupt متوقف شده است
                            // Thread.currentThread().interrupt(); // مجدداً علامت‌گذاری می‌کنیم
                            break; // حلقه را ترک می‌کنیم
                        }
                    }

                }

                if(zombie instanceof FirstNewspaperZombie){

                    while (!Thread.currentThread().isInterrupted()) {

                        double deltaX = Math.abs(zombie.getZombieImageView().localToScene(0, 0).getX() - plant.getPlantImageView().localToScene(0, 0).getX());
                        Platform.runLater(() -> {

                            zombie.setZombieHealthInteger(zombie.getZombieHealthInteger()-warriorPlant.getOffensePower().getPowerToDecreaseZombieHealth());
                            if(zombie.getZombieHealthInteger()<=0)
                            {
                                pea.setVisible(false);
                                transition.stop();

                                ZombieController.getInstance().killZombie(cell,zombie, plant,allZombies);

                                isStopped[0]=true;
                                return;
                            }

                            transition.stop();
                            transition.setByX(deltaX);
                            transition.play();


                        });

                        if(isStopped[0])
                            break;

                        if((int) deltaX <50 && plant instanceof ScaredyShroom scaredyShroom){
                            plant.getPlantImageView().setImage(scaredyShroom.getCryingImage());
                        }

                        if ((int) deltaX <25) {
                            pea.setVisible(false);
                            transition.stop();


                            ZombieController.getInstance().eatPlant(zombie, cell, plant);

                            break;
                        }

                        try {
                            Thread.sleep(warriorPlant.getOffenseSpeed().getMilliDuration()+150);
                        } catch (InterruptedException e) {
                            // این خط مهم است، می‌گوییم ترد توسط interrupt متوقف شده است
                            // Thread.currentThread().interrupt(); // مجدداً علامت‌گذاری می‌کنیم
                            break; // حلقه را ترک می‌کنیم
                        }

                    }
                }
            });
            threadUpper.start();
        }

        public void blockZombie(Plant plant,Pane cell,Set<Zombie> allZombies){

            new Thread(() -> {
                while (true) {
                    for (Zombie zombie : allZombies) {
                        double deltaX = Math.abs(zombie.getZombieImageView().localToScene(0, 0).getX() - plant.getPlantImageView().localToScene(0, 0).getX());
                        double deltaY = Math.abs(zombie.getZombieImageView().localToScene(0, 0).getY() - plant.getPlantImageView().localToScene(0, 0).getY());

                        if ((int) deltaX < 25 && (int) deltaY < 40) {

                            Platform.runLater(() -> {
                                zombie.getZombieTransition().stop();
                                zombie.getZombieImageView().setImage(zombie.getEatingImage());

                                WallNut wallNut = (WallNut) plant;

                                PauseTransition pause1 = new PauseTransition(Duration.seconds(zombie.getPowerToDestroyPlant()));
                                pause1.setOnFinished(actionEvent -> {
                                    wallNut.getPlantImageView().setImage(wallNut.getCracked_1Image());

                                        PauseTransition pause2 = new PauseTransition(Duration.seconds(zombie.getPowerToDestroyPlant()*2));

                                        pause2.setOnFinished(actionEvent2 -> {
                                            cell.getChildren().remove(plant.getPlantImageView());
                                            zombie.getZombieImageView().setImage(zombie.getWalkingImage());
                                            zombie.getZombieTransition().play();
                                        });
                                        pause2.play();
                                });
                                pause1.play();
                            });
                        }
                    }

                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        //Thread.currentThread().interrupt(); // علامت‌گذاری ترد به عنوان متوقف شده
                        break; // خروج از حلقه
                    }
                }
            }).start();

        }

        public void explode(Pane mainPane,Plant plant,Zombie zombie,Set<Zombie> allZombies){

        if(plant instanceof CherryBomb){

            CherryBomb cherryBomb=(CherryBomb) plant;
            PauseTransition pauseTransition=new PauseTransition(Duration.millis(500));
            pauseTransition.play();


            pauseTransition.setOnFinished(e->{
                plant.getPlantImageView().setImage(cherryBomb.getBoomImage());

                zombie.getZombieImageView().setImage(zombie.getBoomDingImage());
                zombie.getZombieTransition().stop();

                PauseTransition newPause=new PauseTransition(Duration.seconds(3));
                newPause.play();

                newPause.setOnFinished(actionEvent -> {
                    mainPane.getChildren().remove(plant.getPlantImageView());
                    mainPane.getChildren().remove(zombie.getZombieImageView());
                    zombie.getZombieImageView().setVisible(false);
                    allZombies.remove(zombie);
                });
            });

        }

        else{
            DoomShroom doomShroom=(DoomShroom) plant;
            PauseTransition pauseTransition=new PauseTransition(Duration.millis(500));
            pauseTransition.play();


            pauseTransition.setOnFinished(e->{
                plant.getPlantImageView().setImage(doomShroom.getBoomImage());

                zombie.getZombieImageView().setImage(zombie.getBoomDingImage());
                zombie.getZombieTransition().stop();

                PauseTransition newPause=new PauseTransition(Duration.seconds(3));
                newPause.play();

                newPause.setOnFinished(actionEvent -> {
                    mainPane.getChildren().remove(plant.getPlantImageView());
                    mainPane.getChildren().remove(zombie.getZombieImageView());
                    zombie.getZombieImageView().setVisible(false);
                    allZombies.remove(zombie);
                });
            });
        }

        }

        public void disappearPlant(Pane cell,Plant plant){
            Platform.runLater(()->{
                PauseTransition pauseTransition=new PauseTransition(Duration.seconds(0.5));
                pauseTransition.play();
                pauseTransition.setOnFinished(event->{

                    cell.getChildren().remove(plant.getPlantImageView());
                });

            });
        }

        public void freezeZombies(Plant iceShroom,Pane cell,Set<Zombie> allZombies){

            ColorAdjust colorAdjust=new ColorAdjust();
            colorAdjust.setHue(1);
            colorAdjust.setSaturation(0.5);
            colorAdjust.setBrightness(-0.3);

            for (Zombie zombie: allZombies){

                zombie.getZombieTransition().stop();
                zombie.getZombieImageView().setEffect(colorAdjust);
            }

            PauseTransition pauseTransition=new PauseTransition(Duration.seconds(5));
            pauseTransition.play();

            pauseTransition.setOnFinished(mouseEvent1->{

                for (Zombie zombie: allZombies){

                    zombie.getZombieTransition().play();
                    zombie.getZombieImageView().setEffect(null);
                }

                cell.getChildren().remove(iceShroom.getPlantImageView());

            });

        }


}
