package com.example.game.model;

import com.example.game.controller.DataBase;
import javafx.scene.Group;
import javafx.scene.Node;

import java.util.Iterator;

public class BombSpell implements Spell{

    private final int price = 550;

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public void drop() {
        Iterator<Node> iterator = DataBase.getDataBase().getSence().getChildren().iterator();
        while (iterator.hasNext()){
            Node node = iterator.next();
            if (node instanceof Group){
                iterator.remove();
            }
        }
    }
}
