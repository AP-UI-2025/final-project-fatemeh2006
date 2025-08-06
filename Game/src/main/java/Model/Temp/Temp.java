package Model.Temp;

import Controller.Zombie.Waves.wave1;
import Model.Zombie.Zombie;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Bounds;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import org.example.game.GameOver;
import org.example.game.HelloApplication;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.Set;

public class Temp {
    private final Image nightImage;
    private final Image dayImage;
    private final Image barImage;
    private final Image sunflowerImage;
    private final Image peaShooterImage;
    private final Image sonwPeaImage;
    private final Image repeaterImage;
    private final Image wallNutImage;
    private final Image cherryBombImage;
    private final Image puffShroomImage;
    private final Image sunShroomImage;
    private final Image fumeShroomImage;
    private final Image iceShroomImage;
    private final Image doomShroomImage;
    private final Image scaredyShroomImage;
    private final Image flag;

    public Temp() {
        String flagGifPath=Paths.get("src/main/resources/Images/FlagMeterParts2.png").toAbsolutePath().toString();
        flag=new Image(flagGifPath);

        String dayGifPath=Paths.get("src/main/resources/Images/BackYard/day.jpg").toAbsolutePath().toString();
        dayImage=new Image(dayGifPath);

        String nightGifPath = Paths.get("src/main/resources/Images/BackYard/night.jpg").toAbsolutePath().toString();
        nightImage=new Image(nightGifPath);

        String barGif=Paths.get("src/main/resources/Images/bar.jpg").toAbsolutePath().toString();
        barImage=new Image(barGif);

        String sunflowerGifPath=Paths.get("src/main/resources/Images/Plants/SunFlower/sunflowerCard.jpg").toAbsolutePath().toString();
        sunflowerImage=new Image(sunflowerGifPath);

        String peaShooterGifPath=Paths.get("src/main/resources/Images/Plants/Peashooter/PeaShooterCard.jpg").toAbsolutePath().toString();
        peaShooterImage=new Image(peaShooterGifPath);

        String snowPeaGifPath=Paths.get("src/main/resources/Images/Plants/SnowPea/snowPeaCard.jpg").toAbsolutePath().toString();
        sonwPeaImage=new Image(snowPeaGifPath);

        String repeaterGifPath=Paths.get("src/main/resources/Images/Plants/Repeater/RepeaterCard.jpg").toAbsolutePath().toString();
        repeaterImage=new Image(repeaterGifPath);

        String wallNutGifPath=Paths.get("src/main/resources/Images/Plants/WallNut/WallNutCard.jpg").toAbsolutePath().toString();
        wallNutImage=new Image(wallNutGifPath);

        String cherryBombGifPath=Paths.get("src/main/resources/Images/Plants/CherryBomb/CherryBomb.jpg").toAbsolutePath().toString();
        cherryBombImage=new Image(cherryBombGifPath);

        String puffShroomGifPath=Paths.get("src/main/resources/Images/Plants/PuffShroom/PuffShroomCard.jpg").toAbsolutePath().toString();
        puffShroomImage=new Image(puffShroomGifPath);

        String sunShroomGifPath=Paths.get("src/main/resources/Images/Plants/SunShroom/SunShroomCard.jpg").toAbsolutePath().toString();
        sunShroomImage=new Image(sunShroomGifPath);

        String fumeShroomGifPath=Paths.get("src/main/resources/Images/Plants/FumeShroom/FumeShroomCard.jpg").toAbsolutePath().toString();
        fumeShroomImage=new Image(fumeShroomGifPath);

        String iceShroomGifPath=Paths.get("src/main/resources/Images/Plants/IceShroom/IceShroomCard.jpg").toAbsolutePath().toString();
        iceShroomImage=new Image(iceShroomGifPath);

        String doomShroomGifPath=Paths.get("src/main/resources/Images/Plants/DoomShroom/DoomShroomCard.jpg").toAbsolutePath().toString();
        doomShroomImage=new Image(doomShroomGifPath);

        String scaredyShroomGifPath=Paths.get("src/main/resources/Images/Plants/ScaredyShroom/ScaredyShroomCard.jpg").toAbsolutePath().toString();
        scaredyShroomImage=new Image(scaredyShroomGifPath);
    }

    public void gameOver(Rectangle lostGame, Set<Zombie> allZombies) {
        new Thread(() -> {
             boolean end = false; // یا می‌توانید به سادگی بدون volatile چون در همان thread است
            while (!end) {
                synchronized (allZombies) { // اگر `allZombies` همگام نشده باشد
                    for (Zombie zombie : allZombies) {
                        Bounds lostGameBounds = lostGame.localToScene(lostGame.getBoundsInLocal());
                        Bounds zombieBounds = zombie.getZombieImageView().localToScene(zombie.getZombieImageView().getBoundsInLocal());

                        if (lostGameBounds.intersects(zombieBounds)) {
                            end = true; // برخورد رخ داده است
                            Platform.runLater(() -> {
                                Parent root;
                                FXMLLoader fxmlLoader = new FXMLLoader(GameOver.class.getResource("GameOver.fxml"));
                                try {
                                    root = fxmlLoader.load();
                                } catch (IOException e1) {
                                    throw new RuntimeException(e1);
                                }
                                Scene gameOverScene = new Scene(root, 800, 600);
                                HelloApplication.getMainStage().setScene(gameOverScene);
                            });
                            break; // از حلقه for خارج شو چون برخورد رخ داده است
                        }
                    }
                }
                if (end) break; // اگر برخورد شد، حلقه while را هم ترک کن

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    break; // در صورت interrupt هم حلقه متوقف شود
                }
            }
        }).start();
    }

    public Image getFlag() {
        return flag;
    }

    public Image getDoomShroomImage() {
        return doomShroomImage;
    }

    public Image getScaredyShroomImage() {
        return scaredyShroomImage;
    }

    public Image getFumeShroomImage() {
        return fumeShroomImage;
    }

    public Image getIceShroomImage() {
        return iceShroomImage;
    }

    public Image getNightImage() {
        return nightImage;
    }

    public Image getDayImage() {
        return dayImage;
    }

    public Image getSunflowerImage() {
        return sunflowerImage;
    }

    public Image getPeaShooterImage() {
        return peaShooterImage;
    }

    public Image getSonwPeaImage() {
        return sonwPeaImage;
    }

    public Image getRepeaterImage() {
        return repeaterImage;
    }

    public Image getWallNutImage() {
        return wallNutImage;
    }

    public Image getCherryBombImage() {
        return cherryBombImage;
    }

    public Image getPuffShroomImage() {
        return puffShroomImage;
    }

    public Image getSunShroomImage() {
        return sunShroomImage;
    }

    public Image getBarImage() {
        return barImage;
    }
}
