package com.example.game.view;

import com.example.game.HelloApplication;
import com.example.game.controller.DataBase;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import static com.example.game.HelloApplication.*;

public class ShopPage implements Initializable {

    @FXML
    private Label backBut;

    @FXML
    private Label gems;

    @FXML
    void addAtomTo(MouseEvent event) throws SQLException {
        if (DataBase.getDataBase().showdiamond(statement,mainPlayer.getUserName())>=300) {
            System.out.println("Atom added");
            DataBase.getDataBase().updateKidSpell(statement, mainPlayer.getUserName());
            DataBase.getDataBase().updateDiamond(statement, mainPlayer.getUserName(), 300);
            gems.setText(String.valueOf(DataBase.getDataBase().showdiamond(statement, mainPlayer.getUserName())));
        }else
            System.out.println("you dont have money");
    }

    @FXML
    void addFrezeTo(MouseEvent event)throws SQLException {
        if (DataBase.getDataBase().showdiamond(statement,mainPlayer.getUserName())>=100) {
            System.out.println("Atom added");
            DataBase.getDataBase().updateFreezeSpell(statement, mainPlayer.getUserName());
            DataBase.getDataBase().updateDiamond(statement, mainPlayer.getUserName(), 100);
            gems.setText(String.valueOf(DataBase.getDataBase().showdiamond(statement, mainPlayer.getUserName())));
        }else
            System.out.println("you dont have money");
    }

    @FXML
    void addGetPrice(MouseEvent event)throws SQLException {
        if (DataBase.getDataBase().showdiamond(statement,mainPlayer.getUserName())>=200) {
            System.out.println("Atom added");
            DataBase.getDataBase().updateCoinSpell(statement, mainPlayer.getUserName());
            DataBase.getDataBase().updateDiamond(statement, mainPlayer.getUserName(), 200);
            gems.setText(String.valueOf(DataBase.getDataBase().showdiamond(statement, mainPlayer.getUserName())));
        }else
            System.out.println("you dont have money");
    }

    @FXML
    void addHealthTo(MouseEvent event)throws SQLException {
        if (DataBase.getDataBase().showdiamond(statement,mainPlayer.getUserName())>=150) {
            System.out.println("Atom added");
            DataBase.getDataBase().updateHealthSpell(statement, mainPlayer.getUserName());
            DataBase.getDataBase().updateDiamond(statement, mainPlayer.getUserName(), 150);
            gems.setText(String.valueOf(DataBase.getDataBase().showdiamond(statement, mainPlayer.getUserName())));
        }else
            System.out.println("you dont have money");
    }

    @FXML
    void backEN(MouseEvent event) {
        backBut.setTextFill(Color.RED);
    }

    @FXML
    void backEX(MouseEvent event) {
        backBut.setTextFill(Color.WHITE);
    }

    @FXML
    void goBack(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("PlayerMap.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            gems.setText("GEMS :" + DataBase.getDataBase().showdiamond(statement, mainPlayer.getUserName()));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
