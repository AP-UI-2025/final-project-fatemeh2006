package Model.Temp;

import javafx.scene.image.Image;

import java.nio.file.Paths;

public class Temp {
    private String dayGifPath;
    private final Image nightImage;
    private Image dayImage;
    private final Image barImage;

    public Temp() {
        String nightGifPath = Paths.get("src/main/resources/Images/BackYard/night.jpg").toAbsolutePath().toString();
        nightImage=new Image(nightGifPath);
        String barGif=Paths.get("src/main/resources/Images/bar.jpg").toAbsolutePath().toString();
        barImage=new Image(barGif);
    }

    public Image getNightImage() {
        return nightImage;
    }

    public Image getDayImage() {
        return dayImage;
    }

    public Image getBarImage() {
        return barImage;
    }
}
