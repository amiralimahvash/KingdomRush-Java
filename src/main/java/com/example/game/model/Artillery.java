package com.example.game.model;

import com.example.game.HelloApplication;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


public class Artillery extends Tower {
    String towerType = "artillery";
    int damage = 3;
    int level = 0;
    int range = 200;
    int price = 80;

    ImageView[] imgs;
    public Artillery() {
        imgs = new ImageView[2];
        Image hero1_1 = new Image(HelloApplication.class.getResource("/images/artillery.png").toString());
        Image hero1_2 = new Image(HelloApplication.class.getResource("/images/BigBertha.png").toString());
        imgs[0]=new ImageView(hero1_1);
        imgs[1]=new ImageView(hero1_2);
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
