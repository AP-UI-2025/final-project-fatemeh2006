module org.example.game {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;
    requires mysql.connector.java;


    opens org.example.game to javafx.fxml;
    exports org.example.game;
    exports org.example.game.Beginning;
    opens org.example.game.Beginning to javafx.fxml;
}