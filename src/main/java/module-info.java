module com.example.game {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires sqlite.jdbc;
    requires javafx.media;


    opens com.example.game to javafx.fxml;
    exports com.example.game;
    exports com.example.game.view;
    opens com.example.game.view to javafx.fxml;
}