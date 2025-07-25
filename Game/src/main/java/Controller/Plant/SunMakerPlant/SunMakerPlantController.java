package Controller.Plant.SunMakerPlant;

import Model.Plant.SunMakerPlant.Day.Sunflower;
import Model.Plant.SunMakerPlant.ProductionSpeed;
import Model.Plant.SunMakerPlant.SunMakerPlant;
import Model.Sun.Sun;
import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import org.example.game.Game1;

import java.nio.file.Paths;

public class SunMakerPlantController{
    private static SunMakerPlantController instance;

    private SunMakerPlantController(){

    }

    public static SunMakerPlantController getInstance(){
        if(instance==null){
            instance=new SunMakerPlantController();
        }
        return instance;
    }

    public void produceSun(ImageView sunflowerImageView, Pane pane){


            new Thread(() ->{

                while(true){

                    try {
                        if((new Sunflower()).getProductionSpeed().equals(ProductionSpeed.MID)){
                           Thread.sleep(18000);
                        }
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    Platform.runLater(() -> {
                        try {
                            Image sunImage = new Image(Paths.get(new Sun().getImagePath()).toUri().toString());
                            ImageView sunImageView = new ImageView(sunImage);
                            sunImageView.setVisible(true);
                            pane.getChildren().add(sunImageView);
                            sunImageView.setX(sunflowerImageView.localToScene(0,0).getX()+30);
                            sunImageView.setY(sunflowerImageView.localToScene(0,0).getY());
                            sunImageView.setFitWidth(78);
                            sunImageView.setFitHeight(79);
                            sunImageView.setPreserveRatio(true);

                            sunImageView.setOnMouseClicked(mouseEvent -> {
                                sunImageView.setVisible(false);
                                Game1.sunScoreCount+=25;
                            });

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });
                }

            }).start();

        }


}
