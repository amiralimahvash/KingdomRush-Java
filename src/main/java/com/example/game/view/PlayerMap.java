package com.example.game.view;

import com.example.game.HelloApplication;
import com.example.game.controller.DataBase;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import static com.example.game.HelloApplication.*;

public class PlayerMap implements Initializable {

    @FXML
    private Label gemsLabel;

    @FXML
    private Label settLabel;

    @FXML
    private Label shopLabel;

    @FXML
    private Label level1But;

    @FXML
    private Label level2But;

    @FXML
    private Label level3But;

    @FXML
    private Label level4But;

    @FXML
    private AnchorPane scean;

    @FXML
    void b1EN(MouseEvent event) {
        level1But.setTextFill(Color.RED);
    }

    @FXML
    void b1EX(MouseEvent event) {
        level1But.setTextFill(Color.WHITE);
    }

    @FXML
    void b2EN(MouseEvent event) {
        level2But.setTextFill(Color.RED);
    }

    @FXML
    void b2EX(MouseEvent event) {
        level2But.setTextFill(Color.WHITE);
    }

    @FXML
    void b3EN(MouseEvent event) {
        level3But.setTextFill(Color.RED);
    }

    @FXML
    void b3EX(MouseEvent event) {
        level3But.setTextFill(Color.WHITE);
    }

    @FXML
    void b4EN(MouseEvent event) {
        level4But.setTextFill(Color.RED);
    }

    @FXML
    void b4EX(MouseEvent event) {
        level4But.setTextFill(Color.WHITE);
    }

    @FXML
    void gotoLevel1(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("GameLevelOne.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
    }

    @FXML
    void gotoLevel2(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("GameLevelTwo.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
    }

    @FXML
    void gotoLevel3(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("GameLevelThree.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
    }

    @FXML
    void gotoLevel4(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("GameLevelFour.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
    }


    @FXML
    void settEN(MouseEvent event) {
        settLabel.setTextFill(Color.RED);
    }

    @FXML
    void settEx(MouseEvent event) {
        settLabel.setTextFill(Color.WHITE);
    }

    @FXML
    void settingBut(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("SettingPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
    }

    @FXML
    void shopBut(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ShopPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
    }

    @FXML
    void shopEN(MouseEvent event) {
        shopLabel.setTextFill(Color.RED);
    }

    @FXML
    void shopEX(MouseEvent event) {
        shopLabel.setTextFill(Color.WHITE);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        scean.getChildren().remove(level1But);
        scean.getChildren().remove(level2But);
        scean.getChildren().remove(level3But);
        scean.getChildren().remove(level4But);

        try {
            gemsLabel.setText("GEMS : " + DataBase.getDataBase().showdiamond(statement,mainPlayer.getUserName()));
            int level = DataBase.getDataBase().showLevel(statement,mainPlayer.getUserName());
            // level = number of levels the player has already completed.
            // A brand-new player has level 0, and should still see Level 1 unlocked.
            if (level>=1){
                scean.getChildren().add(level1But);
            }
            if (level>=2){
                scean.getChildren().add(level2But);
            }
            if (level>=3){
                scean.getChildren().add(level3But);
            }
            if (level>=4){
                scean.getChildren().add(level4But);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
