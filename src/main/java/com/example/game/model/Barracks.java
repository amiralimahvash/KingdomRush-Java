package com.example.game.model;

import com.example.game.HelloApplication;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


public class Barracks extends Tower {
    String towerType = "barracks";
    int damage = 3;
    int level = 0;
    int range = 200;
    int price= 100;

    ImageView[] imgs;
    public Barracks() {
        imgs = new ImageView[1];
        Image hero1_1 = new Image(HelloApplication.class.getResource("/images/barracks.png").toString());
        imgs[0]=new ImageView(hero1_1);
        for (ImageView imageView : imgs){
            imageView.setFitHeight(100);
            imageView.setFitWidth(100);
        }
    }

    public ImageView getImg() {
        return imgs[Math.min(level, imgs.length - 1)];
    }
    public int getDamage() {
        return damage;
    }
    public String getType() {
        return towerType;
    }
    public void upgrade() {
        level++;
        damage+=3;
        range+=25;
    }
    public int getRange() {
        return range;
    }
    public int getLevel() {
        return level;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
