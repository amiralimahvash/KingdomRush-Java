package com.example.game.model;

import com.example.game.controller.DataBase;
import com.example.game.HelloApplication;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class HealthSpell implements Spell{

    private final int price = 400;

    static ImageView getImage(){
        Image image = new Image(HelloApplication.class.getResource("images/health-spell-icon.png").toString());
        ImageView imageView = new ImageView(image);
        return imageView;
    }

    @Override
    public int getPrice() {
        return 400;
    }

    @Override
    public void drop() {
        DataBase.getDataBase().setHeart(DataBase.getDataBase().getHeart()+5);
    }
}
