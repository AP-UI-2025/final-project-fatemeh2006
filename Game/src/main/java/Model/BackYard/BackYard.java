package Model.BackYard;

import javafx.scene.image.Image;

import java.nio.file.Paths;

public class BackYard {
    private String dayGifPath;
    private final Image nightImage;
    private Image dayImage;

    public BackYard() {
        String nightGifPath = Paths.get("src/main/resources/Images/BackYard/night.jpg").toAbsolutePath().toString();
        nightImage=new Image(nightGifPath);
    }

    public Image getNightImage() {
        return nightImage;
    }

    public Image getDayImage() {
        return dayImage;
    }

}
