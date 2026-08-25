package com.example.game.model;

import com.example.game.HelloApplication;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;


public class GolemThrower extends Hero {


    public GolemThrower(int speed, String name, int attackPower , int health) {
        super(speed, name, attackPower,health,30);

        Image hero1_1 = new Image(HelloApplication.class.getResource("/Walking/0_Golem_Run_Throwing_000.png").toString());
        Image hero1_2 = new Image(HelloApplication.class.getResource("/Walking/0_Golem_Run_Throwing_001.png").toString());
        Image hero1_3 = new Image(HelloApplication.class.getResource("/Walking/0_Golem_Run_Throwing_002.png").toString());
        Image hero1_4 = new Image(HelloApplication.class.getResource("/Walking/0_Golem_Run_Throwing_003.png").toString());
        Image hero1_5 = new Image(HelloApplication.class.getResource("/Walking/0_Golem_Run_Throwing_004.png").toString());
        Image hero1_6 = new Image(HelloApplication.class.getResource("/Walking/0_Golem_Run_Throwing_005.png").toString());
        Image hero1_7 = new Image(HelloApplication.class.getResource("/Walking/0_Golem_Run_Throwing_006.png").toString());
        Image hero1_8 = new Image(HelloApplication.class.getResource("/Walking/0_Golem_Run_Throwing_007.png").toString());
        Image hero1_9 = new Image(HelloApplication.class.getResource("/Walking/0_Golem_Run_Throwing_008.png").toString());
        Image hero1_10 = new Image(HelloApplication.class.getResource("/Walking/0_Golem_Run_Throwing_009.png").toString());
        Image hero1_11 = new Image(HelloApplication.class.getResource("/Walking/0_Golem_Run_Throwing_010.png").toString());
        Image hero1_12 = new Image(HelloApplication.class.getResource("/Walking/0_Golem_Run_Throwing_011.png").toString());


//-----------------------------------------------------------------------------------
        heroWalkImageViews[0] = new ImageView(hero1_1);
        heroWalkImageViews[1] = new ImageView(hero1_2);
        heroWalkImageViews[2] = new ImageView(hero1_3);
        heroWalkImageViews[3] = new ImageView(hero1_4);
        heroWalkImageViews[4] = new ImageView(hero1_5);
        heroWalkImageViews[5] = new ImageView(hero1_6);
        heroWalkImageViews[6] = new ImageView(hero1_7);
        heroWalkImageViews[7] = new ImageView(hero1_8);
        heroWalkImageViews[8] = new ImageView(hero1_9);
        heroWalkImageViews[9] = new ImageView(hero1_10);
        heroWalkImageViews[10] = new ImageView(hero1_11);
        heroWalkImageViews[11] = new ImageView(hero1_12);

        for (ImageView imageView : heroWalkImageViews) {
            imageView.setFitHeight(55);
            imageView.setFitWidth(65);
        }


        walking = new Group(heroWalkImageViews[0]);

        walkT = new Timeline();
        attackT = new Timeline();

        walkT.setCycleCount(Timeline.INDEFINITE);


        //-----------------------------------------------------
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(50),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroWalkImageViews[1]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(150),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroWalkImageViews[2]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(200),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroWalkImageViews[3]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(250),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroWalkImageViews[4]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(300),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroWalkImageViews[5]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(350),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroWalkImageViews[6]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(400),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroWalkImageViews[7]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(450),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroWalkImageViews[8]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(500),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroWalkImageViews[9]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(550),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroWalkImageViews[10]);
                }
        ));
        walkT.getKeyFrames().add(new KeyFrame(
                Duration.millis(600),
                (ActionEvent e) -> {
                    walking.getChildren().setAll(heroWalkImageViews[11]);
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

}

