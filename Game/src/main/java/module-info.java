module org.example.game {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.java;
    requires org.jetbrains.annotations;
    requires java.desktop;
    requires javafx.media;


    opens Model to javafx.base, javafx.fxml, javafx.controls;


    opens org.example.game to javafx.fxml;
    exports org.example.game;
    exports org.example.game.Beginning;
    opens org.example.game.Beginning to javafx.fxml;
}