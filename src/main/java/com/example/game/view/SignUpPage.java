package com.example.game.view;

import com.example.game.HelloApplication;
import com.example.game.controller.DataBase;
import com.example.game.model.Player;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import static com.example.game.HelloApplication.stage;
import static com.example.game.HelloApplication.statement;

public class SignUpPage implements Initializable {

    @FXML
    private TextField PassFild;

    @FXML
    private TextField efild;

    @FXML
    private TextField pnFild;

    @FXML
    private TextField userNameFild;

    @FXML
    private Label accLabel;

    @FXML
    private Label errorLabel;

    public void logAcc(MouseEvent mouseEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("LoginPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
    }


    public void signUpBut(ActionEvent actionEvent) throws IOException {
        String username = userNameFild.getText() == null ? "" : userNameFild.getText().trim();
        String password = PassFild.getText() == null ? "" : PassFild.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Please enter a username and password.");
            return;
        }

        try {
            DataBase.getDataBase().addPlayerToDataBase(statement, username, password);
        } catch (SQLException e) {
            errorLabel.setText("That username is already taken.");
            return;
        }

        System.out.println("Player sign up: " + username);
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("LoginPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
    }

    @FXML
    void accEN(MouseEvent event) {
        accLabel.setTextFill(Color.RED);
    }

    @FXML
    void accEX(MouseEvent event) {
        accLabel.setTextFill(Color.BLACK);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
