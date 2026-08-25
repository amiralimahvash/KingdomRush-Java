package com.example.game.model;

import javafx.animation.Timeline;
import javafx.scene.Group;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;


public class Hero extends ImageView{
    private int speed;
    private String name;
    private int attackPower;
    int ghanimat;
    Group walking;
    Group attacking;
    Timeline walkT;
    Timeline attackT;
    ImageView mainImage;
    ImageView[] heroWalkImageViews = new ImageView[12];
    ImageView[] heroFlyImageViews = new ImageView[18];
    int helth;
    private int maxHelth;

    private static final double HEALTH_BAR_WIDTH = 40;
    private static final double HEALTH_BAR_HEIGHT = 6;
    private Group healthBarGroup;
    private Rectangle healthBarFill;


    public Hero(int speed, String name, int attackPower,int helth, int ghanimat) {
        this.speed = speed;
        this.name = name;
        this.attackPower = attackPower;
        this.helth=helth;
        this.maxHelth=helth;
        this.ghanimat=ghanimat;

    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }


    public Group getWalking() {
        return walking;
    }

    public Group getAttacking() {
        return attacking;
    }

    public Timeline getWalkT() {
        return walkT;
    }

    public Timeline getAttackT() {
        return attackT;
    }

    public ImageView getMainImage() {
        return mainImage;
    }

    public ImageView[] getHeroWalkImageViews() {
        return heroWalkImageViews;
    }

    public int getHelth() {
        return helth;
    }

    public void setHelth(int helth) {
        this.helth = helth;
        updateHealthBar();
    }

    public int getGhanimat() {
        return ghanimat;
    }

    public void setGhanimat(int ghanimat) {
        this.ghanimat = ghanimat;
    }

    /**
     * Builds the floating health bar for this enemy. Must be called once, after
     * the subclass constructor has created {@code walking} (the on-screen sprite
     * group), so the bar can bind itself to that group's position and follow it
     * automatically as the enemy moves and its walk-animation swaps frames.
     */
    protected void initHealthBar() {
        Rectangle background = new Rectangle(HEALTH_BAR_WIDTH, HEALTH_BAR_HEIGHT, Color.rgb(40, 0, 0, 0.85));
        background.setLayoutX(0);
        background.setLayoutY(-20);

        healthBarFill = new Rectangle(HEALTH_BAR_WIDTH, HEALTH_BAR_HEIGHT, Color.LIMEGREEN);
        healthBarFill.setLayoutX(0);
        healthBarFill.setLayoutY(-20);

        healthBarGroup = new Group(background, healthBarFill);
        healthBarGroup.layoutXProperty().bind(walking.layoutXProperty());
        healthBarGroup.layoutYProperty().bind(walking.layoutYProperty());
        healthBarGroup.translateXProperty().bind(walking.translateXProperty());
        healthBarGroup.translateYProperty().bind(walking.translateYProperty());
    }

    public Group getHealthBarGroup() {
        return healthBarGroup;
    }

    private void updateHealthBar() {
        if (healthBarFill == null) {
            return;
        }
        double ratio = maxHelth <= 0 ? 0 : Math.max(0, Math.min(1.0, (double) helth / maxHelth));
        healthBarFill.setWidth(HEALTH_BAR_WIDTH * ratio);
        healthBarFill.setFill(ratio > 0.5 ? Color.LIMEGREEN : ratio > 0.25 ? Color.ORANGE : Color.RED);
    }
}
