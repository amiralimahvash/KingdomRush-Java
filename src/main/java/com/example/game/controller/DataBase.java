package com.example.game.controller;

import com.example.game.model.Player;
import javafx.scene.layout.AnchorPane;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import static com.example.game.HelloApplication.statement;

public class DataBase {

    private static DataBase dataBase;

    int heart;
    int coin;
    private AnchorPane sence;


    public DataBase() {
    }

    public static DataBase getDataBase() {
        if (dataBase == null)
            dataBase = new DataBase();
        return dataBase;
    }

    public void addPlayerToDataBase(Statement statement, String username, String password) throws SQLException {
        String sql = String.format("INSERT INTO player (username, password) VALUES ('%s','%s')", username, password);
        statement.executeUpdate(sql);
    }

    public ArrayList<Player> getAllUsers(Statement statement) throws SQLException {
        ArrayList<Player> players1 = new ArrayList<>();
        String sql = "SELECT * FROM player";
        ResultSet resultSet = statement.executeQuery(sql);

        while (resultSet.next()) {
            int id = resultSet.getInt("id");
            String username = resultSet.getString("username");
            String password = resultSet.getString("password");
            int level = resultSet.getInt("level");
            int diamond = resultSet.getInt("diamond");
            int coinspell = resultSet.getInt("coinspell");
            int bombspell = resultSet.getInt("bombspell");
            int frezespell = resultSet.getInt("frezespell");
            int healthspell = resultSet.getInt("healthspell");

            players1.add(new Player(id,username, password,level,diamond,coinspell,bombspell,frezespell,healthspell));
        }

        return players1;
    }

    public static void setDataBase(DataBase dataBase) {
        DataBase.dataBase = dataBase;
    }


    public int getHeart() {
        return heart;
    }

    public void setHeart(int heart) {
        this.heart = heart;
    }

    public int getCoin() {
        return coin;
    }

    public void setCoin(int coin) {
        this.coin = coin;
    }


    public Player getUserByUserName(String username) throws SQLException {
        for (Player player : DataBase.getDataBase().getAllUsers(statement)) {
            if (player.getUserName().equals(username))
                return player;
        }
        return null;
    }

    public AnchorPane getSence() {
        return sence;
    }

    public void setSence(AnchorPane sence) {
        this.sence = sence;
    }


    public int showdiamond(Statement statement, String username) throws SQLException {
        String sql = String.format("SELECT diamond FROM player WHERE username = '%s'", username);
        ResultSet resultSet = statement.executeQuery(sql);
        if (resultSet.next()) {
            return resultSet.getInt("diamond");
        }
        return 0;
    }

    public int showLevel(Statement statement, String username) throws SQLException {
        String sql = String.format("SELECT level FROM player WHERE username = '%s'", username);
        ResultSet resultSet = statement.executeQuery(sql);
        if (resultSet.next()) {
            return resultSet.getInt("level");
        }
        return 0;
    }


    public void updatePlayerPassword(Statement statement, String username, String password) throws SQLException {
        String sql = String.format("UPDATE player SET password = '%s' WHERE username = '%s'", password, username);
        statement.executeUpdate(sql);
    }

    public void updateDiamond(Statement statement, String username , int amount) throws SQLException {
        String sql = String.format("UPDATE player SET diamond = diamond - %s WHERE username = '%s'", amount, username);
        statement.executeUpdate(sql);
    }

    public void updateCoinSpell(Statement statement, String username) throws SQLException {
        String sql = String.format("UPDATE player SET coinspell = coinspell + 1 WHERE username = '%s'", username);
        statement.executeUpdate(sql);
    }

    public void updateFreezeSpell(Statement statement, String username) throws SQLException {
        String sql = String.format("UPDATE player SET frezespell = frezespell + 1 WHERE username = '%s'", username);
        statement.executeUpdate(sql);
    }
    public void updateKidSpell(Statement statement, String username) throws SQLException {
        String sql = String.format("UPDATE player SET bombspell = bombspell + 1 WHERE username = '%s'", username);
        statement.executeUpdate(sql);
    }
    public void updateHealthSpell(Statement statement, String username) throws SQLException {
        String sql = String.format("UPDATE player SET healthspell = healthspell + 1 WHERE username = '%s'", username);
        statement.executeUpdate(sql);
    }
    public void useCoinSpell(Statement statement, String username) throws SQLException {
        String sql = String.format("UPDATE player SET coinspell = coinspell - 1 WHERE username = '%s'", username);
        statement.executeUpdate(sql);
    }
    public void useFreezeSpell(Statement statement, String username) throws SQLException {
        String sql = String.format("UPDATE player SET frezespell = frezespell - 1 WHERE username = '%s'", username);
        statement.executeUpdate(sql);
    }
    public void useKidSpell(Statement statement, String username) throws SQLException {
        String sql = String.format("UPDATE player SET bombspell = bombspell - 1 WHERE username = '%s'", username);
        statement.executeUpdate(sql);
    }
    public void useHealthSpell(Statement statement, String username) throws SQLException {
        String sql = String.format("UPDATE player SET healthspell = healthspell - 1 WHERE username = '%s'", username);
        statement.executeUpdate(sql);
    }

    public int showCoin(Statement statement, String username) throws SQLException {
        String sql = String.format("SELECT coinspell FROM player WHERE username = '%s'", username);
        ResultSet resultSet = statement.executeQuery(sql);
        if (resultSet.next()) {
            return resultSet.getInt("coinspell");
        }
        return 0;
    }

    public int showFreeze(Statement statement, String username) throws SQLException {
        String sql = String.format("SELECT frezespell FROM player WHERE username = '%s'", username);
        ResultSet resultSet = statement.executeQuery(sql);
        if (resultSet.next()) {
            return resultSet.getInt("frezespell");
        }
        return 0;
    }

    public int showKid(Statement statement, String username) throws SQLException {
        String sql = String.format("SELECT bombspell FROM player WHERE username = '%s'", username);
        ResultSet resultSet = statement.executeQuery(sql);
        if (resultSet.next()) {
            return resultSet.getInt("bombspell");
        }
        return 0;
    }

    public int showHealth(Statement statement, String username) throws SQLException {
        String sql = String.format("SELECT healthspell FROM player WHERE username = '%s'", username);
        ResultSet resultSet = statement.executeQuery(sql);
        if (resultSet.next()) {
            return resultSet.getInt("healthspell");
        }
        return 0;
    }

    public void updateLevel(Statement statement, String username) throws SQLException {
        String sql = String.format("UPDATE player SET level = level + 1 WHERE username = '%s'", username);
        statement.executeUpdate(sql);
    }
}
