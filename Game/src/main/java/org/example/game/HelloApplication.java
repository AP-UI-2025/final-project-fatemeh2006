package org.example.game;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    private static Scene mainScene;
    private static Stage mainStage;

    public static Stage getMainStage() {
        return mainStage;
    }

    public static Scene getMainScene() {
        return mainScene;
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Start.class.getResource("Start.fxml"));
//        try {

        Scene mainScene = new Scene(fxmlLoader.load(), 885, 680);
//        }
//        catch(Exception e){
//            System.out.println(e.getMessage());
//           System.out.println(e.getCause());
//        }
        mainStage=new Stage();
        mainStage.setTitle("Hello!");
        mainStage.setScene(mainScene);
        mainStage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}