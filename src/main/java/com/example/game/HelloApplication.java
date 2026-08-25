package com.example.game;

import com.example.game.model.Music;
import com.example.game.model.Player;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class HelloApplication extends Application {

    private static final String DB_FOLDER = "data";
    private static final String DB_FILE = "kingdomrush.db";

    public static Statement statement;

    public static Stage stage;
    public static Player mainPlayer;

    @Override
    public void start(Stage stage1) throws IOException, SQLException, ClassNotFoundException {

        Path dbFolder = Path.of(DB_FOLDER);
        Files.createDirectories(dbFolder);
        String url = "jdbc:sqlite:" + dbFolder.resolve(DB_FILE);

        Class.forName("org.sqlite.JDBC");
        Connection connection = DriverManager.getConnection(url);

        System.out.println("Connected to " + url);

        statement = connection.createStatement();
        createSchemaIfMissing(statement);

        Music.play();

        stage=stage1;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("LoginPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private static void createSchemaIfMissing(Statement statement) throws SQLException {
        statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS player (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    username TEXT NOT NULL UNIQUE,
                    password TEXT NOT NULL,
                    level INTEGER DEFAULT 1,
                    diamond INTEGER DEFAULT 2000,
                    coinspell INTEGER DEFAULT 0,
                    bombspell INTEGER DEFAULT 0,
                    frezespell INTEGER DEFAULT 0,
                    healthspell INTEGER DEFAULT 0
                )
                """);
        // Self-heal any rows created before this fix (level used to default to 0,
        // which the game's level-unlock logic never expected).
        statement.executeUpdate("UPDATE player SET level = 1 WHERE level = 0");
    }

    public static void main(String[] args) {
        launch();
    }
}