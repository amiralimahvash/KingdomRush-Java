package com.example.game.model;

import java.util.ArrayList;

public class Player {
    private int ID;
    private String userName;
    private String passWord;
    private int level;
    private int diamond;
    int coinspell;
    int bombspell;
    int frezespell;
    int healthspell;

    public Player(int ID, String userName, String passWord, int level, int diamond, int coinspell, int bombspell, int frezespell, int healthspell) {
        this.ID = ID;
        this.userName = userName;
        this.passWord = passWord;
        this.level = level;
        this.diamond = diamond;
        this.coinspell = coinspell;
        this.bombspell = bombspell;
        this.frezespell = frezespell;
        this.healthspell = healthspell;
    }


    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassWord() {
        return passWord;
    }

    public void setPassWord(String passWord) {
        this.passWord = passWord;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getDiamond() {
        return diamond;
    }

    public void setDiamond(int diamond) {
        this.diamond = diamond;
    }


    @Override
    public String toString() {
        return "Player{" +
                "ID=" + ID +
                ", userName='" + userName + '\'' +
                ", passWord='" + passWord + '\'' +
                ", level=" + level +
                ", diamond=" + diamond +
                ", coinspell=" + coinspell +
                ", bombspell=" + bombspell +
                ", frezespell=" + frezespell +
                ", healthspell=" + healthspell +
                '}';
    }

    public int getCoinspell() {
        return coinspell;
    }

    public void setCoinspell(int coinspell) {
        this.coinspell = coinspell;
    }

    public int getBombspell() {
        return bombspell;
    }

    public void setBombspell(int bombspell) {
        this.bombspell = bombspell;
    }

    public int getFrezespell() {
        return frezespell;
    }

    public void setFrezespell(int frezespell) {
        this.frezespell = frezespell;
    }

    public int getHealthspell() {
        return healthspell;
    }

    public void setHealthspell(int healthspell) {
        this.healthspell = healthspell;
    }
}
