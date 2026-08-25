package com.example.game.model;

import com.example.game.controller.DataBase;
import com.example.game.HelloApplication;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class CoinSpell implements Spell{

    private final int price = 400;

    static ImageView getImage(){
        Image image = new Image(HelloApplication.class.getResource("images/coin-spell-icon.png").toString());
        ImageView imageView = new ImageView(image);
        return imageView;
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public void drop() {
        DataBase.getDataBase().setCoin(DataBase.getDataBase().getCoin()+200);
    }
}
