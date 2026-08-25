package com.example.game;

import com.example.game.controller.DataBase;
import com.example.game.model.Music;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import static com.example.game.HelloApplication.*;

public class SettingPage implements Initializable {

    @FXML
    private Label changeBut;

    @FXML
    private Label daimondL;

    @FXML
    private TextField lastPassT;

    @FXML
    private Label lavelL;

    @FXML
    private TextField newPassT;

    @FXML
    private Label usernameL;

    @FXML
    private Label backBut;

    @FXML
    private Label passMsgLabel;

    @FXML
    private Label logOutBut;

    @FXML
    private ImageView musicImage;

    @FXML
    private AnchorPane scean;

    @FXML
    void LogOut(MouseEvent event) throws IOException {
        mainPlayer = null;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("LoginPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);

    }

    @FXML
    void outEN(MouseEvent event) {
        logOutBut.setTextFill(Color.RED);
    }

    @FXML
    void outEX(MouseEvent event) {
        logOutBut.setTextFill(Color.WHITE);
    }

    @FXML
    void pussSong(MouseEvent event) throws IOException {
        Music.pause();
        scean.getChildren().remove(musicImage);
    }
    @FXML
    void playSong(MouseEvent event) {
        Music.play();
        scean.getChildren().add(musicImage);
    }

    @FXML
    void changeEN(MouseEvent event) {
        changeBut.setTextFill(Color.RED);
    }

    @FXML
    void changeEX(MouseEvent event) {
        changeBut.setTextFill(Color.WHITE);
    }

    @FXML
    void changePassWord(MouseEvent event) throws SQLException {
        if (newPassT.getText() == null || newPassT.getText().isEmpty()) {
            passMsgLabel.setTextFill(Color.RED);
            passMsgLabel.setText("Enter a new password.");
            return;
        }
        if (!lastPassT.getText().equals(mainPlayer.getPassWord())) {
            passMsgLabel.setTextFill(Color.RED);
            passMsgLabel.setText("Current password is incorrect.");
            return;
        }
        DataBase.getDataBase().updatePlayerPassword(statement, mainPlayer.getUserName(), newPassT.getText());
        mainPlayer = DataBase.getDataBase().getUserByUserName(mainPlayer.getUserName());
        lastPassT.clear();
        newPassT.clear();
        passMsgLabel.setTextFill(Color.LIGHTGREEN);
        passMsgLabel.setText("Password changed successfully.");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        usernameL.setText(mainPlayer.getUserName());
        try {
            lavelL.setText(String.valueOf(DataBase.getDataBase().showLevel(statement,mainPlayer.getUserName())));
            daimondL.setText(String.valueOf(DataBase.getDataBase().showdiamond(statement,mainPlayer.getUserName())));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void goBack(MouseEvent mouseEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("PlayerMap.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
    }

    public void backEN(MouseEvent mouseEvent) {
        backBut.setTextFill(Color.RED);
    }
    public void backEX(MouseEvent mouseEvent) {
        backBut.setTextFill(Color.WHITE);
    }
}
