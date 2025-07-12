package Model.Sun;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.nio.file.Paths;

public class Sun {
    private String imagePath;
    private Image sunImage;

    public Sun(){
        imagePath= Paths.get( "src/main/resources/Images/Sun_PvZ2.png").toAbsolutePath().toString();
        sunImage=new Image(imagePath);
    }

    public String getImagePath() {
        return imagePath;
    }

    public Image getSunImage() {
        return sunImage;
    }

}
