package Controller.Plant.SunMakerPlant;

import Model.Sun.Sun;
import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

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
                        Thread.sleep(10000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    Platform.runLater(() -> {
                        try {
                            Image sunImage = new Image(Paths.get(new Sun().getImagePath()).toUri().toString());
                            ImageView sunImageView = new ImageView(sunImage);
                            pane.getChildren().add(sunImageView);
                            sunImageView.setX(sunflowerImageView.getLayoutX()-30);
                            sunImageView.setY(sunflowerImageView.getLayoutY()-30);
                            sunImageView.setFitWidth(78);
                            sunImageView.setFitHeight(79);
                            sunImageView.setPreserveRatio(true);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });
                }

            }).start();

        }


}
