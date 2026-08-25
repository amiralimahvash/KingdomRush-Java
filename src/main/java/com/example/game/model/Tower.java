package com.example.game.model;

import com.example.game.HelloApplication;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;

import java.util.Timer;
import java.util.TimerTask;

public abstract class Tower {
    String towerType;
    int damage;
    int level;
    int range;
    int price;
    ImageView img;
    public Tower() {

    }

    public ImageView getImg() {
        return img;
    }
    public int getDamage() {
        return damage;
    }
    public String getType() {
        return towerType;
    }
    abstract public void upgrade();
    public int getRange() {
        return range;
    }
    public int getLevel() {
        return level;
    }
}