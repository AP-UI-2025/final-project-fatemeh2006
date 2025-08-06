package org.example.game;

import Controller.PlayerController;
import Model.Player;
import SQL.SQL;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class ScoreBoard implements Initializable {


    @FXML
    private TableColumn<Player, Integer> levelColumn;

    @FXML
    private TableColumn<Player, Integer> lostLevelsColumn;

    @FXML
    private Button mainMenuButton;

    @FXML
    private TableColumn<Player, Integer> scoreColumn;

    @FXML
    private TableColumn<Player, String > usernameColumn;

    @FXML
    private TableColumn<Player, Integer> wonLevelsColumn;

    @FXML
    private TableView<Player> tableView;

        ObservableList<Player> data= FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        levelColumn.setCellValueFactory(new PropertyValueFactory<>("level"));
        wonLevelsColumn.setCellValueFactory(new PropertyValueFactory<>("wonLevels"));
        lostLevelsColumn.setCellValueFactory(new PropertyValueFactory<>("lostLevels"));
        scoreColumn.setCellValueFactory(new PropertyValueFactory<>("score"));


        data.addAll(PlayerController.getInstance().showScoreBoard());

        tableView.setItems(data);

        mainMenuButton.setOnMouseClicked(mouseEvent -> {
            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(Home.class.getResource("Home.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene homeScene=new Scene(root,800, 500);
            HelloApplication.getMainStage().setScene(homeScene);
        });
    }
}
