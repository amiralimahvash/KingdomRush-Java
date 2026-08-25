package com.example.game.model;

import com.example.game.HelloApplication;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;


public class Rider extends Hero {


    public Rider(int speed, String name, int attackPower, int health) {
        super(speed, name, attackPower,health,20);

        Image hero1_1 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_000.png").toString());
        Image hero1_2 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_001.png").toString());
        Image hero1_3 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_002.png").toString());
        Image hero1_4 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_003.png").toString());
        Image hero1_5 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_004.png").toString());
        Image hero1_6 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_005.png").toString());
        Image hero1_7 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_006.png").toString());
        Image hero1_8 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_007.png").toString());
        Image hero1_9 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_008.png").toString());
        Image hero1_10 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_009.png").toString());
        Image hero1_11 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_010.png").toString());
        Image hero1_12 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_011.png").toString());
        Image hero1_13 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_012.png").toString());
        Image hero1_14 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_013.png").toString());
        Image hero1_15 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_014.png").toString());
        Image hero1_16 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_015.png").toString());
        Image hero1_17 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_016.png").toString());
        Image hero1_18 = new Image(HelloApplication.class.getResource("/Walking/0_Monster_Fly_017.png").toString());


//-----------------------------------------------------------------------------------
        heroFlyImageViews[0] = new ImageView(hero1_1);
        heroFlyImageViews[1] = new ImageView(hero1_2);
        heroFlyImageViews[2] = new ImageView(hero1_3);
        heroFlyImageViews[3] = new ImageView(hero1_4);
        heroFlyImageViews[4] = new ImageView(hero1_5);
        heroFlyImageViews[5] = new ImageView(hero1_6);
        heroFlyImageViews[6] = new ImageView(hero1_7);
        heroFlyImageViews[7] = new ImageView(hero1_8);
        heroFlyImageViews[8] = new ImageView(hero1_9);
        heroFlyImageViews[9] = new ImageView(hero1_10);
        heroFlyImageViews[10] = new ImageView(hero1_11);
        heroFlyImageViews[11] = new ImageView(hero1_12);
        heroFlyImageViews[12] = new ImageView(hero1_13);
        heroFlyImageViews[13] = new ImageView(hero1_14);
        heroFlyImageViews[14] = new ImageView(hero1_15);
        heroFlyImageViews[15] = new ImageView(hero1_16);
        heroFlyImageViews[16] = new ImageView(hero1_17);
        heroFlyImageViews[17] = new ImageView(hero1_18);




        for (ImageView imageView : heroFlyImageViews) {
            imageView.setFitHeight(55);
            imageView.setFitWidth(65);
        }


        walking = new Group(heroFlyImageViews[0]);

        walkT = new Timeline();

        walkT.setCycleCount(Timeline.INDEFINITE);

        //-----------------------------------------------------
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(50),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[1]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(150),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[2]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(200),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[3]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(250),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[4]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(300),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[5]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(350),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[6]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(400),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[7]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(450),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[8]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(500),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[9]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(550),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[10]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(600),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[11]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(650),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[12]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(700),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[13]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(750),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[14]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(800),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[15]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(850),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[16]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(900),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroFlyImageViews[17]);
                }
        ));

        //----------------------------------------------------------
        mainImage = new ImageView(hero1_1);
        mainImage.setFitHeight(110);
        mainImage.setFitWidth(130);

        initHealthBar();
    }


    public Group getWalking() {
        return walking;
    }


    public Timeline getWalkT() {
        return walkT;
    }


    public ImageView getMainImage() {
        return mainImage;
    }

    public ImageView[] getHeroWalkImageViews() {
        return heroWalkImageViews;
    }

}

