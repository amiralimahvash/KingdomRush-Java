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

import static com.example.game.HelloApplication.mainPlayer;
import static com.example.game.HelloApplication.stage;

public class LoginPage implements Initializable {

    @FXML
    private TextField passWordFild;

    @FXML
    private TextField userNameFild;

    @FXML
    private Label accLabel;

    @FXML
    private Label errorLabel;

    @FXML
    void creatAcc(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("SignUpPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
    }

    @FXML
    void logInBut(ActionEvent event) throws IOException, SQLException {
        if (userNameFild.getText() == null || userNameFild.getText().isEmpty()) {
            errorLabel.setText("Please enter a username.");
            return;
        }
        if (passWordFild.getText() == null || passWordFild.getText().isEmpty()) {
            errorLabel.setText("Please enter a password.");
            return;
        }

        Player player = DataBase.getDataBase().getUserByUserName(userNameFild.getText());
        if (player == null) {
            errorLabel.setText("No account found with that username.");
            return;
        }
        if (!player.getPassWord().equals(passWordFild.getText())) {
            errorLabel.setText("Incorrect password.");
            return;
        }

        mainPlayer = player;
        System.out.println("Log in " + player);
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("PlayerMap.fxml"));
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
