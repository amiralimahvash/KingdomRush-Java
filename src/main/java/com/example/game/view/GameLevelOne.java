package com.example.game.view;

import com.example.game.controller.DataBase;
import com.example.game.HelloApplication;
import com.example.game.model.*;
import javafx.animation.*;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.*;

import static com.example.game.HelloApplication.*;

public class GameLevelOne implements Initializable {

    ArrayList<Hero> heroes = new ArrayList<>();

    Timeline timeline;
    Timeline timeline2;
    Timeline timeline3;
    Timeline timeline4;
    boolean isLose;


    @FXML
    private ImageView backImag;

    @FXML
    private ImageView towe3;

    @FXML
    private ImageView tower1;

    @FXML
    private ImageView tower2;

    @FXML
    private ImageView tower4;

    @FXML
    private ImageView towerB1;

    @FXML
    private ImageView towerB2;

    @FXML
    private ImageView towerB3;

    @FXML
    private ImageView towerB4;


    @FXML
    private Label backBut;

    @FXML
    private Label coinL;

    @FXML
    private Label updeteT;

    @FXML
    private ImageView updeteTB;


    @FXML
    private Label dieL;

    int die = 0;

    @FXML
    private Label countdownLabel;

    @FXML
    private Label heartL;

    @FXML
    private AnchorPane sence;

    private boolean gameWon = false;

    @FXML
    private ImageView bombBImage;

    @FXML
    private ImageView bombImage;

    @FXML
    private ImageView coinImage;

    @FXML
    private ImageView coinBIMage;

    @FXML
    private ImageView healthBImage;

    @FXML
    private ImageView healthImage;

    @FXML
    private ImageView iceBIMage;

    @FXML
    private ImageView iceImage;

    @FXML
    private ImageView j1;

    @FXML
    private ImageView j2;

    @FXML
    private ImageView j3;

    @FXML
    private ImageView j4;

    @FXML
    private ImageView j5;

    @FXML
    private ImageView j6;

    @FXML
    private ImageView j7;

    @FXML
    private ImageView j8;

    @FXML
    private Label startBut1;

    @FXML
    private Label waveLabal;

    @FXML
    private ImageView startImage;

    private ImageView selectedPlase;

    private ImageView selectedTower;
    private Tower selectTower;
    private Timer selectedTimer;

    boolean isAttackOne = false;
    boolean isAttackTwo = false;
    boolean isAttackThree = false;
    boolean isAttackFour = false;


    @FXML
    void startGame(MouseEvent event) {
        timeline.play();
        waveLabal.setText("WAVE 1/4");
        sence.getChildren().remove(startBut1);
        sence.getChildren().remove(startImage);
        sence.getChildren().remove(backBut);
        sence.getChildren().remove(backImag);
        isAttackOne = true;
    }

    @FXML
    void dropBomb(MouseEvent event) throws SQLException {
        BombSpell bombSpell = new BombSpell();
        bombSpell.drop();
        System.out.println(heroes.size());
        die = die + heroes.size();
        dieL.setText(String.valueOf(die));
        for (Hero hero : new ArrayList<>(heroes)) {
            DataBase.getDataBase().setCoin(DataBase.getDataBase().getCoin() + hero.getGhanimat());
            coinL.setText(String.valueOf(DataBase.getDataBase().getCoin()));
            sence.getChildren().remove(hero.getWalking());
            sence.getChildren().remove(hero.getHealthBarGroup());
        }
        heroes.clear();
        if (isAttackFour) {
            System.out.println("you win");
            showWinMessage();
            sence.getChildren().add(backImag);
            sence.getChildren().add(backBut);

            try {
                if (DataBase.getDataBase().showLevel(statement, mainPlayer.getUserName()) == 1) {
                    DataBase.getDataBase().updateLevel(statement, mainPlayer.getUserName());
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            isAttackFour = false;
        }
        if (isAttackThree) {
            startCountdown3();
            isAttackThree = false;
        }
        if (isAttackTwo) {
            startCountdow2();
            isAttackTwo = false;
        }
        if (isAttackOne) {
            startCountdown1();
            isAttackOne = false;
        }
        DataBase.getDataBase().useKidSpell(statement, mainPlayer.getUserName());
        if (DataBase.getDataBase().showKid(statement, mainPlayer.getUserName()) <= 0) {
            sence.getChildren().remove(bombImage);
            sence.getChildren().remove(bombBImage);
        }

    }

    @FXML
    void dropCoin(MouseEvent event) throws SQLException {
        CoinSpell coinSpell = new CoinSpell();
        coinSpell.drop();
        coinL.setText(String.valueOf(DataBase.getDataBase().getCoin()));
        DataBase.getDataBase().useCoinSpell(statement, mainPlayer.getUserName());
        if (DataBase.getDataBase().showCoin(statement, mainPlayer.getUserName()) <= 0) {
            sence.getChildren().remove(coinImage);
            sence.getChildren().remove(coinBIMage);
        }
    }

    @FXML
    void dropHealth(MouseEvent event) throws SQLException {
        HealthSpell healthSpell = new HealthSpell();
        healthSpell.drop();
        heartL.setText(String.valueOf(DataBase.getDataBase().getHeart()));
        DataBase.getDataBase().useHealthSpell(statement, mainPlayer.getUserName());
        if (DataBase.getDataBase().showHealth(statement, mainPlayer.getUserName()) <= 0) {
            sence.getChildren().remove(healthImage);
            sence.getChildren().remove(healthBImage);
        }
    }

    ArrayList<Transition> heroTransitions = new ArrayList<>();

    @FXML
    @FXML
    void dropIce(MouseEvent event) throws SQLException {
        FreezeSpell freezeSpell = new FreezeSpell();
        freezeSpell.drop();
        for (Transition t : heroTransitions) {
            t.pause();
        }
        PauseTransition resumeMovement = new PauseTransition(Duration.seconds(3));
        resumeMovement.setOnFinished(e -> {
            for (Transition t : heroTransitions) {
                t.play();
            }
        });
        resumeMovement.play();

        DataBase.getDataBase().useFreezeSpell(statement, mainPlayer.getUserName());
        if (DataBase.getDataBase().showFreeze(statement, mainPlayer.getUserName()) <= 0) {
            sence.getChildren().remove(iceImage);
            sence.getChildren().remove(iceBIMage);
        }
    }

    @FXML
    void putT1(MouseEvent event) {
        Archer archer = new Archer();
        if (archer.getPrice() < DataBase.getDataBase().getCoin()) {
            DataBase.getDataBase().setCoin(DataBase.getDataBase().getCoin() - archer.getPrice());
            coinL.setText(String.valueOf(DataBase.getDataBase().getCoin()));
            archer.getImg().setLayoutX(selectedPlase.getLayoutX() - 20);
            archer.getImg().setLayoutY(selectedPlase.getLayoutY() - 40);
            sence.getChildren().add(archer.getImg());
            Timer timer = new Timer();
            archer.getImg().setOnMouseClicked(mouseEvent -> {
                selectedTower = archer.getImg();
                selectTower = archer;
                selectedTimer = timer;
                selectedPlase.setLayoutY(archer.getImg().getLayoutY() + 40);
                selectedPlase.setLayoutX(archer.getImg().getLayoutX() + 20);
                addUpdateSell();
            });
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    Platform.runLater(() -> {
                        for (Hero hero : new ArrayList<>(heroes)) {
                            Point2D archerPosition = archer.getImg().localToScene(archer.getImg().getLayoutBounds().getMinX(), archer.getImg().getLayoutBounds().getMinY());
                            Point2D heroPosition = hero.getWalking().localToScene(hero.getWalking().getLayoutBounds().getMinX(), hero.getWalking().getLayoutBounds().getMinY());

                            double distance = Math.sqrt(Math.pow((archerPosition.getX() - heroPosition.getX()), 2) + Math.pow((archerPosition.getY() - heroPosition.getY()), 2));

                            if (hero.getHelth() > 0 && distance < archer.getRange()) {
                                Point2D shotStart = sence.sceneToLocal(archerPosition);
                                Point2D shotEnd = sence.sceneToLocal(heroPosition);
                                Line arrowShot = new Line(shotStart.getX(), shotStart.getY(), shotEnd.getX(), shotEnd.getY());
                                arrowShot.setStroke(Color.SADDLEBROWN);
                                arrowShot.setStrokeWidth(3);
                                sence.getChildren().add(arrowShot);
                                PauseTransition removeArrowShot = new PauseTransition(Duration.millis(150));
                                removeArrowShot.setOnFinished(shotEv -> sence.getChildren().remove(arrowShot));
                                removeArrowShot.play();
                                hero.setHelth(hero.getHelth() - archer.getDamage());
                                if (hero.getHelth() <= 0) {
                                    Platform.runLater(() -> sence.getChildren().remove(hero.getWalking()));
                                    Platform.runLater(() -> sence.getChildren().remove(hero.getHealthBarGroup()));
                                    heroes.remove(hero);
                                    DataBase.getDataBase().setCoin(DataBase.getDataBase().getCoin() + hero.getGhanimat());
                                    coinL.setText(String.valueOf(DataBase.getDataBase().getCoin()));
                                    die++;
                                    dieL.setText(String.valueOf(die));
                                    if (heroes.isEmpty()) {
                                        if (isAttackFour) {
                                            System.out.println("you win");
            showWinMessage();
                                            sence.getChildren().add(backImag);
                                            sence.getChildren().add(backBut);
                                            try {
                                                if (DataBase.getDataBase().showLevel(statement, mainPlayer.getUserName()) == 1) {
                                                    DataBase.getDataBase().updateLevel(statement, mainPlayer.getUserName());
                                                }
                                            } catch (SQLException e) {
                                                throw new RuntimeException(e);
                                            }
                                            isAttackFour = false;
                                        }
                                        if (isAttackThree) {
                                            startCountdown3();
                                            isAttackThree = false;
                                        }
                                        if (isAttackTwo) {
                                            startCountdow2();
                                            isAttackTwo = false;
                                        }
                                        if (isAttackOne) {
                                            startCountdown1();
                                            isAttackOne = false;
                                        }
                                    }
                                }
                            }
                        }
                    });
                }
            }, 0, 1000);
        }
        removeTower();

    }

    @FXML
    void putT2(MouseEvent event) {
        Artillery artillery = new Artillery();
        if (artillery.getPrice() < DataBase.getDataBase().getCoin()) {
            DataBase.getDataBase().setCoin(DataBase.getDataBase().getCoin() - artillery.getPrice());
            coinL.setText(String.valueOf(DataBase.getDataBase().getCoin()));
            artillery.getImg().setLayoutX(selectedPlase.getLayoutX() - 20);
            artillery.getImg().setLayoutY(selectedPlase.getLayoutY() - 40);
            sence.getChildren().add(artillery.getImg());
            Timer timer = new Timer();
            artillery.getImg().setOnMouseClicked(mouseEvent -> {
                selectedTower = artillery.getImg();
                selectTower = artillery;
                selectedTimer = timer;
                selectedPlase.setLayoutY(artillery.getImg().getLayoutY() + 40);
                selectedPlase.setLayoutX(artillery.getImg().getLayoutX() + 20);
                addUpdateSell();
            });
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    Platform.runLater(() -> {
                        for (Hero hero : new ArrayList<>(heroes)) {
                            Point2D archerPosition = artillery.getImg().localToScene(artillery.getImg().getLayoutBounds().getMinX(), artillery.getImg().getLayoutBounds().getMinY());
                            Point2D heroPosition = hero.getWalking().localToScene(hero.getWalking().getLayoutBounds().getMinX(), hero.getWalking().getLayoutBounds().getMinY());

                            double distance = Math.sqrt(Math.pow((archerPosition.getX() - heroPosition.getX()), 2) + Math.pow((archerPosition.getY() - heroPosition.getY()), 2));

                            if (hero.getHelth() > 0 && distance < artillery.getRange() &&!(hero instanceof Rider)) {
                                Point2D shotStart = sence.sceneToLocal(archerPosition);
                                Point2D shotEnd = sence.sceneToLocal(heroPosition);
                                Line arrowShot = new Line(shotStart.getX(), shotStart.getY(), shotEnd.getX(), shotEnd.getY());
                                arrowShot.setStroke(Color.SADDLEBROWN);
                                arrowShot.setStrokeWidth(3);
                                sence.getChildren().add(arrowShot);
                                PauseTransition removeArrowShot = new PauseTransition(Duration.millis(150));
                                removeArrowShot.setOnFinished(shotEv -> sence.getChildren().remove(arrowShot));
                                removeArrowShot.play();
                                hero.setHelth(hero.getHelth() - artillery.getDamage());
                                if (hero.getHelth() <= 0) {
                                    Platform.runLater(() -> sence.getChildren().remove(hero.getWalking()));
                                    Platform.runLater(() -> sence.getChildren().remove(hero.getHealthBarGroup()));
                                    heroes.remove(hero);
                                    DataBase.getDataBase().setCoin(DataBase.getDataBase().getCoin() + hero.getGhanimat());
                                    coinL.setText(String.valueOf(DataBase.getDataBase().getCoin()));
                                    die++;
                                    dieL.setText(String.valueOf(die));
                                    if (heroes.isEmpty()) {
                                        if (isAttackFour) {
                                            System.out.println("you win");
            showWinMessage();
                                            sence.getChildren().add(backImag);
                                            sence.getChildren().add(backBut);
                                            try {
                                                if (DataBase.getDataBase().showLevel(statement, mainPlayer.getUserName()) == 1) {
                                                    DataBase.getDataBase().updateLevel(statement, mainPlayer.getUserName());
                                                }
                                            } catch (SQLException e) {
                                                throw new RuntimeException(e);
                                            }
                                            isAttackFour = false;
                                        }
                                        if (isAttackThree) {
                                            startCountdown3();
                                            isAttackThree = false;
                                        }
                                        if (isAttackTwo) {
                                            startCountdow2();
                                            isAttackTwo = false;
                                        }
                                        if (isAttackOne) {
                                            startCountdown1();
                                            isAttackOne = false;
                                        }
                                    }
                                }
                            }
                        }
                    });
                }
            }, 0, 1000);

        }
        removeTower();

    }

    @FXML
    void putT3(MouseEvent event) {
        Wizard wizard = new Wizard();
        if (wizard.getPrice() < DataBase.getDataBase().getCoin()) {
            DataBase.getDataBase().setCoin(DataBase.getDataBase().getCoin() - wizard.getPrice());
            coinL.setText(String.valueOf(DataBase.getDataBase().getCoin()));
            wizard.getImg().setLayoutX(selectedPlase.getLayoutX() - 20);
            wizard.getImg().setLayoutY(selectedPlase.getLayoutY() - 40);
            sence.getChildren().add(wizard.getImg());
            Timer timer = new Timer();
            wizard.getImg().setOnMouseClicked(mouseEvent -> {
                selectedTower = wizard.getImg();
                selectTower = wizard;
                selectedTimer = timer;
                selectedPlase.setLayoutY(wizard.getImg().getLayoutY() + 40);
                selectedPlase.setLayoutX(wizard.getImg().getLayoutX() + 20);
                addUpdateSell();
            });
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    Platform.runLater(() -> {
                        for (Hero hero : new ArrayList<>(heroes)) {
                            Point2D archerPosition = wizard.getImg().localToScene(wizard.getImg().getLayoutBounds().getMinX(), wizard.getImg().getLayoutBounds().getMinY());
                            Point2D heroPosition = hero.getWalking().localToScene(hero.getWalking().getLayoutBounds().getMinX(), hero.getWalking().getLayoutBounds().getMinY());

                            double distance = Math.sqrt(Math.pow((archerPosition.getX() - heroPosition.getX()), 2) + Math.pow((archerPosition.getY() - heroPosition.getY()), 2));

                            if (hero.getHelth() > 0 && distance < wizard.getRange()) {
                                Point2D shotStart = sence.sceneToLocal(archerPosition);
                                Point2D shotEnd = sence.sceneToLocal(heroPosition);
                                Line arrowShot = new Line(shotStart.getX(), shotStart.getY(), shotEnd.getX(), shotEnd.getY());
                                arrowShot.setStroke(Color.SADDLEBROWN);
                                arrowShot.setStrokeWidth(3);
                                sence.getChildren().add(arrowShot);
                                PauseTransition removeArrowShot = new PauseTransition(Duration.millis(150));
                                removeArrowShot.setOnFinished(shotEv -> sence.getChildren().remove(arrowShot));
                                removeArrowShot.play();
                                hero.setHelth(hero.getHelth() - wizard.getDamage());
                                if (hero.getHelth() <= 0) {
                                    Platform.runLater(() -> sence.getChildren().remove(hero.getWalking()));
                                    Platform.runLater(() -> sence.getChildren().remove(hero.getHealthBarGroup()));
                                    heroes.remove(hero);
                                    DataBase.getDataBase().setCoin(DataBase.getDataBase().getCoin() + hero.getGhanimat());
                                    coinL.setText(String.valueOf(DataBase.getDataBase().getCoin()));
                                    die++;
                                    dieL.setText(String.valueOf(die));
                                    if (heroes.size() == 0) {
                                        if (isAttackFour) {
                                            System.out.println("you win");
            showWinMessage();
                                            sence.getChildren().add(backImag);
                                            sence.getChildren().add(backBut);
                                            try {
                                                if (DataBase.getDataBase().showLevel(statement, mainPlayer.getUserName()) == 1) {
                                                    DataBase.getDataBase().updateLevel(statement, mainPlayer.getUserName());
                                                }
                                            } catch (SQLException e) {
                                                throw new RuntimeException(e);
                                            }
                                            isAttackFour = false;
                                        }
                                        if (isAttackThree) {
                                            startCountdown3();
                                            isAttackThree = false;
                                        }
                                        if (isAttackTwo) {
                                            startCountdow2();
                                            isAttackTwo = false;
                                        }
                                        if (isAttackOne) {
                                            startCountdown1();
                                            isAttackOne = false;
                                        }
                                    }
                                }
                            }
                        }
                    });
                }
            }, 0, 1000);

        }
        removeTower();
    }

    @FXML
    void putT4(MouseEvent event) {
        Barracks barracks = new Barracks();
        if (barracks.getPrice() < DataBase.getDataBase().getCoin()) {
            DataBase.getDataBase().setCoin(DataBase.getDataBase().getCoin() - barracks.getPrice());
            coinL.setText(String.valueOf(DataBase.getDataBase().getCoin()));
            barracks.getImg().setLayoutX(selectedPlase.getLayoutX() - 20);
            barracks.getImg().setLayoutY(selectedPlase.getLayoutY() - 40);
            sence.getChildren().add(barracks.getImg());
        }
        removeTower();
    }


    @FXML
    void j1tower(MouseEvent event) {
        selectedPlase = j1;
        addTower();

    }

    @FXML
    void j2tower(MouseEvent event) {
        selectedPlase = j2;
        addTower();
    }

    @FXML
    void j3tower(MouseEvent event) {
        selectedPlase = j3;
        addTower();
    }

    @FXML
    void j4tower(MouseEvent event) {
        selectedPlase = j4;
        addTower();
    }

    @FXML
    void j5tower(MouseEvent event) {
        selectedPlase = j5;
        addTower();
    }

    @FXML
    void j6tower(MouseEvent event) {
        selectedPlase = j6;
        addTower();
    }

    @FXML
    void j7tower(MouseEvent event) {
        selectedPlase = j7;
        addTower();
    }

    @FXML
    void j8tower(MouseEvent event) {
        selectedPlase = j8;
        addTower();
    }


    @FXML
    void updateTower(MouseEvent event) {
        if (selectTower instanceof Archer) {
            sence.getChildren().remove(selectTower.getImg());
            selectTower.upgrade();
            sence.getChildren().add(selectTower.getImg());
            selectTower.getImg().setLayoutX(selectedPlase.getLayoutX() - 20);
            selectTower.getImg().setLayoutY(selectedPlase.getLayoutY() - 40);
            DataBase.getDataBase().setCoin(DataBase.getDataBase().getCoin() - ((Archer) selectTower).getPrice());
            coinL.setText(String.valueOf(DataBase.getDataBase().getCoin()));
        }
        if (selectTower instanceof Artillery) {
            sence.getChildren().remove(selectTower.getImg());
            selectTower.upgrade();
            sence.getChildren().add(selectTower.getImg());
            selectTower.getImg().setLayoutX(selectedPlase.getLayoutX() - 20);
            selectTower.getImg().setLayoutY(selectedPlase.getLayoutY() - 40);
            DataBase.getDataBase().setCoin(DataBase.getDataBase().getCoin() - ((Artillery) selectTower).getPrice());
            coinL.setText(String.valueOf(DataBase.getDataBase().getCoin()));
        }
        if (selectTower instanceof Wizard) {
            sence.getChildren().remove(selectTower.getImg());
            selectTower.upgrade();
            sence.getChildren().add(selectTower.getImg());
            selectTower.getImg().setLayoutX(selectedPlase.getLayoutX() - 20);
            selectTower.getImg().setLayoutY(selectedPlase.getLayoutY() - 40);
            DataBase.getDataBase().setCoin(DataBase.getDataBase().getCoin() - ((Wizard) selectTower).getPrice());
            coinL.setText(String.valueOf(DataBase.getDataBase().getCoin()));
        }
        if (selectTower instanceof Barracks) {
            sence.getChildren().remove(selectTower.getImg());
            selectTower.upgrade();
            sence.getChildren().add(selectTower.getImg());
            selectTower.getImg().setLayoutX(selectedPlase.getLayoutX() - 20);
            selectTower.getImg().setLayoutY(selectedPlase.getLayoutY() - 40);
            DataBase.getDataBase().setCoin(DataBase.getDataBase().getCoin() - ((Barracks) selectTower).getPrice());
            coinL.setText(String.valueOf(DataBase.getDataBase().getCoin()));
        }
        removeUpdateSell();
    }

    @FXML
    void BackEX(MouseEvent event) {
        backBut.setTextFill(Color.WHITE);
    }

    @FXML
    void backEN(MouseEvent event) {
        backBut.setTextFill(Color.RED);
    }

    @FXML
    void startEN(MouseEvent event) {
        startBut1.setTextFill(Color.RED);
    }

    @FXML
    void startEX(MouseEvent event) {
        startBut1.setTextFill(Color.WHITE);
    }

    @FXML
    void goBack(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("PlayerMap.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        isLose = false;

        isAttackOne = false;
        isAttackTwo = false;
        isAttackThree = false;

        removeTower();

        removeUpdateSell();


        dieL.setText(String.valueOf(die));

        DataBase.getDataBase().setHeart(20);
        DataBase.getDataBase().setCoin(200);
        coinL.setText(String.valueOf(DataBase.getDataBase().getCoin()));
        heartL.setText(String.valueOf(DataBase.getDataBase().getHeart()));
        DataBase.getDataBase().setSence(sence);

        removeSpell();

        try {
            if (DataBase.getDataBase().showCoin(statement, mainPlayer.getUserName()) > 0) {
                sence.getChildren().add(coinBIMage);
                sence.getChildren().add(coinImage);
            }

            if (DataBase.getDataBase().showKid(statement, mainPlayer.getUserName()) > 0) {
                sence.getChildren().add(bombBImage);
                sence.getChildren().add(bombImage);
            }
            if (DataBase.getDataBase().showHealth(statement, mainPlayer.getUserName()) > 0) {
                sence.getChildren().add(healthBImage);
                sence.getChildren().add(healthImage);
            }
            if (DataBase.getDataBase().showFreeze(statement, mainPlayer.getUserName()) > 0) {
                sence.getChildren().add(iceBIMage);
                sence.getChildren().add(iceImage);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        timeline = new Timeline(new KeyFrame(Duration.seconds(0.5), event -> {

            isAttackOne = true;
            if (DataBase.getDataBase().getHeart() <= 0) {
                timeline.stop();
                return;
            }

            Rider rider = new Rider(50, "aa", 1, 15);
            heroes.add(rider);
            rider.getWalkT().play();
            rider.getWalking().setTranslateX(-50);
            rider.getWalking().setTranslateY(420);
            sence.getChildren().add(rider.getWalking());
            sence.getChildren().add(rider.getHealthBarGroup());


            TranslateTransition transition = createTransition(rider, 260, 380, (int) (Math.sqrt(Math.pow((-50 - 260), 2) + Math.pow((420 - 380), 2))) / rider.getSpeed());
            TranslateTransition transition2 = createTransition(rider, 300, 280, (int) (Math.sqrt(Math.pow((260 - 300), 2) + Math.pow((280 - 380), 2))) / rider.getSpeed());
            TranslateTransition transition3 = createTransition(rider, 400, 290, (int) (Math.sqrt(Math.pow((400 - 300), 2) + Math.pow((280 - 290), 2))) / rider.getSpeed());
            TranslateTransition transition4 = createTransition(rider, 450, 360, (int) (Math.sqrt(Math.pow((400 - 450), 2) + Math.pow((360 - 290), 2))) / rider.getSpeed());
            TranslateTransition transition5 = createTransition(rider, 600, 360, (int) (Math.sqrt(Math.pow((400 - 600), 2) + Math.pow((360 - 360), 2))) / rider.getSpeed());
            TranslateTransition transition6 = createTransition(rider, 650, 200, (int) (Math.sqrt(Math.pow((650 - 600), 2) + Math.pow((360 - 200), 2))) / rider.getSpeed());
            TranslateTransition transition7 = createTransition(rider, 800, 110, (int) (Math.sqrt(Math.pow((800 - 650), 2) + Math.pow((110 - 200), 2))) / rider.getSpeed());
            TranslateTransition transition8 = createTransition(rider, 1000, 110, (int) (Math.sqrt(Math.pow((1000 - 800), 2) + Math.pow((110 - 110), 2))) / rider.getSpeed());

            heroTransitions.add(transition);
            heroTransitions.add(transition2);
            heroTransitions.add(transition3);
            heroTransitions.add(transition4);
            heroTransitions.add(transition5);
            heroTransitions.add(transition6);
            heroTransitions.add(transition7);
            heroTransitions.add(transition8);

            transition.play();
            transition.setOnFinished(actionEvent -> transition2.play());
            transition2.setOnFinished(actionEvent -> transition3.play());
            transition3.setOnFinished(actionEvent -> transition4.play());
            transition4.setOnFinished(actionEvent -> transition5.play());
            transition5.setOnFinished(actionEvent -> transition6.play());
            transition6.setOnFinished(actionEvent -> transition7.play());
            transition7.setOnFinished(actionEvent -> transition8.play());

            transition8.setOnFinished(actionEvent -> {
                if (sence.getChildren().contains(rider.getWalking()) && rider.getWalking().getTranslateX() == 1000) {
                    sence.getChildren().remove(rider.getWalking());
                    sence.getChildren().remove(rider.getHealthBarGroup());
                    heroes.remove(rider);
                    DataBase.getDataBase().setHeart(DataBase.getDataBase().getHeart() - rider.getAttackPower());
                    ;
                    if (DataBase.getDataBase().getHeart() <= 0) {
                        heartL.setText("0");
                        DataBase.getDataBase().setHeart(0);
                        if (!isLose) {
                            System.out.println("You lose the game");
                            showLoseMessage();
                            sence.getChildren().add(backImag);
                            sence.getChildren().add(backBut);
                        }
                        isLose = true;

                    } else {
                        heartL.setText(String.valueOf(DataBase.getDataBase().getHeart()));
                    }
                }
                if (heroes.isEmpty() && DataBase.getDataBase().getHeart() > 0 && isAttackOne) {
                    startCountdown1();
                    isAttackOne = false;
                }
            });


        }));
        timeline.setCycleCount(5);


        timeline2 = new Timeline(new KeyFrame(Duration.seconds(1), event -> {

            isAttackTwo = true;

            GolemRunner golemRunner = new GolemRunner();
            heroes.add(golemRunner);
            golemRunner.getWalkT().play();
            golemRunner.getWalking().setTranslateX(-50);
            golemRunner.getWalking().setTranslateY(140);
            sence.getChildren().add(golemRunner.getWalking());
            sence.getChildren().add(golemRunner.getHealthBarGroup());

            TranslateTransition transition = createTransition(golemRunner, 260, 170, (int) (Math.sqrt(Math.pow((-50 - 260), 2) + Math.pow((140 - 170), 2))) / golemRunner.getSpeed());
            TranslateTransition transition2 = createTransition(golemRunner, 300, 280, (int) (Math.sqrt(Math.pow((300 - 260), 2) + Math.pow((170 - 280), 2))) / golemRunner.getSpeed());
            TranslateTransition transition3 = createTransition(golemRunner, 400, 290, (int) (Math.sqrt(Math.pow((400 - 300), 2) + Math.pow((290 - 280), 2))) / golemRunner.getSpeed());
            TranslateTransition transition4 = createTransition(golemRunner, 450, 360, (int) (Math.sqrt(Math.pow((450 - 400), 2) + Math.pow((360 - 290), 2))) / golemRunner.getSpeed());
            TranslateTransition transition5 = createTransition(golemRunner, 600, 360, (int) (Math.sqrt(Math.pow((600 - 450), 2) + Math.pow((360 - 360), 2))) / golemRunner.getSpeed());
            TranslateTransition transition6 = createTransition(golemRunner, 650, 200, (int) (Math.sqrt(Math.pow((650 - 600), 2) + Math.pow((360 - 200), 2))) / golemRunner.getSpeed());
            TranslateTransition transition7 = createTransition(golemRunner, 800, 110, (int) (Math.sqrt(Math.pow((800 - 650), 2) + Math.pow((200 - 110), 2))) / golemRunner.getSpeed());
            TranslateTransition transition8 = createTransition(golemRunner, 1000, 110, (int) (Math.sqrt(Math.pow((1000 - 800), 2) + Math.pow((110 - 110), 2))) / golemRunner.getSpeed());


            transition.play();
            transition.setOnFinished(actionEvent1 -> transition2.play());
            transition2.setOnFinished(actionEvent1 -> transition3.play());
            transition3.setOnFinished(actionEvent1 -> transition4.play());
            transition4.setOnFinished(actionEvent1 -> transition5.play());
            transition5.setOnFinished(actionEvent1 -> transition6.play());
            transition6.setOnFinished(actionEvent1 -> transition7.play());
            transition7.setOnFinished(actionEvent1 -> transition8.play());

            transition8.setOnFinished(actionEvent -> {
                if (sence.getChildren().contains(golemRunner.getWalking()) && golemRunner.getWalking().getTranslateX() == 1000) {
                    sence.getChildren().remove(golemRunner.getWalking());
                    sence.getChildren().remove(golemRunner.getHealthBarGroup());
                    heroes.remove(golemRunner);
                    DataBase.getDataBase().setHeart(DataBase.getDataBase().getHeart() - golemRunner.getAttackPower());
                    ;
                    if (DataBase.getDataBase().getHeart() <= 0) {
                        heartL.setText("0");
                        DataBase.getDataBase().setHeart(0);
                        if (!isLose) {
                            System.out.println("You lose the game");
                            showLoseMessage();
                            sence.getChildren().add(backImag);
                            sence.getChildren().add(backBut);
                        }
                        isLose = true;

                    } else {
                        heartL.setText(String.valueOf(DataBase.getDataBase().getHeart()));
                    }

                    if (heroes.isEmpty() && DataBase.getDataBase().getHeart() > 0 && isAttackTwo) {
                        startCountdow2();
                        isAttackTwo = false;
                    }
                }
            });


        }));
        timeline2.setCycleCount(3);

        timeline3 = new Timeline(new KeyFrame(Duration.seconds(0.5), event -> {

            isAttackThree = true;

            GolemThrower golemThrower = new GolemThrower(100, "aa", 2, 30);
            heroes.add(golemThrower);
            golemThrower.getWalkT().play();
            golemThrower.getWalking().setTranslateX(-50);
            golemThrower.getWalking().setTranslateY(140);
            sence.getChildren().add(golemThrower.getWalking());
            sence.getChildren().add(golemThrower.getHealthBarGroup());

            TranslateTransition transition = createTransition(golemThrower, 260, 170, (int) (Math.sqrt(Math.pow((-50 - 260), 2) + Math.pow((140 - 170), 2))) / golemThrower.getSpeed());
            TranslateTransition transition2 = createTransition(golemThrower, 300, 280, (int) (Math.sqrt(Math.pow((300 - 260), 2) + Math.pow((170 - 280), 2))) / golemThrower.getSpeed());
            TranslateTransition transition3 = createTransition(golemThrower, 400, 290, (int) (Math.sqrt(Math.pow((400 - 300), 2) + Math.pow((290 - 280), 2))) / golemThrower.getSpeed());
            TranslateTransition transition4 = createTransition(golemThrower, 450, 360, (int) (Math.sqrt(Math.pow((450 - 400), 2) + Math.pow((360 - 290), 2))) / golemThrower.getSpeed());
            TranslateTransition transition5 = createTransition(golemThrower, 600, 360, (int) (Math.sqrt(Math.pow((600 - 450), 2) + Math.pow((360 - 360), 2))) / golemThrower.getSpeed());
            TranslateTransition transition6 = createTransition(golemThrower, 650, 200, (int) (Math.sqrt(Math.pow((650 - 600), 2) + Math.pow((360 - 200), 2))) / golemThrower.getSpeed());
            TranslateTransition transition7 = createTransition(golemThrower, 800, 110, (int) (Math.sqrt(Math.pow((800 - 650), 2) + Math.pow((200 - 110), 2))) / golemThrower.getSpeed());
            TranslateTransition transition8 = createTransition(golemThrower, 1000, 110, (int) (Math.sqrt(Math.pow((1000 - 800), 2) + Math.pow((110 - 110), 2))) / golemThrower.getSpeed());


            transition.play();
            transition.setOnFinished(actionEvent1 -> transition2.play());
            transition2.setOnFinished(actionEvent1 -> transition3.play());
            transition3.setOnFinished(actionEvent1 -> transition4.play());
            transition4.setOnFinished(actionEvent1 -> transition5.play());
            transition5.setOnFinished(actionEvent1 -> transition6.play());
            transition6.setOnFinished(actionEvent1 -> transition7.play());
            transition7.setOnFinished(actionEvent1 -> transition8.play());

            transition8.setOnFinished(actionEvent -> {
                if (sence.getChildren().contains(golemThrower.getWalking()) && golemThrower.getWalking().getTranslateX() == 1000) {
                    sence.getChildren().remove(golemThrower.getWalking());
                    sence.getChildren().remove(golemThrower.getHealthBarGroup());
                    heroes.remove(golemThrower);
                    DataBase.getDataBase().setHeart(DataBase.getDataBase().getHeart() - golemThrower.getAttackPower());
                    ;
                    if (DataBase.getDataBase().getHeart() <= 0) {
                        heartL.setText("0");
                        DataBase.getDataBase().setHeart(0);
                        if (!isLose) {
                            System.out.println("You lose the game");
                            showLoseMessage();
                            sence.getChildren().add(bombImage);
                            sence.getChildren().add(backBut);
                        }
                        isLose = true;

                    } else {
                        heartL.setText(String.valueOf(DataBase.getDataBase().getHeart()));
                    }

                    if (heroes.isEmpty() && DataBase.getDataBase().getHeart() > 0 && isAttackThree) {
                        startCountdown3();
                        isAttackThree = false;
                    }
                }
            });

        }));
        timeline3.setCycleCount(6);

        timeline4 = new Timeline(new KeyFrame(Duration.seconds(0.5), event -> {

            isAttackFour = true;

            GolemBrute golemBrute = new GolemBrute(80, "aa", 2, 40);
            heroes.add(golemBrute);
            golemBrute.getWalkT().play();
            golemBrute.getWalking().setTranslateX(-50);
            golemBrute.getWalking().setTranslateY(420);
            sence.getChildren().add(golemBrute.getWalking());
            sence.getChildren().add(golemBrute.getHealthBarGroup());

            TranslateTransition transition = createTransition(golemBrute, 260, 380, (int) (Math.sqrt(Math.pow((-50 - 260), 2) + Math.pow((420 - 380), 2))) / golemBrute.getSpeed());
            TranslateTransition transition2 = createTransition(golemBrute, 300, 280, (int) (Math.sqrt(Math.pow((260 - 300), 2) + Math.pow((280 - 380), 2))) / golemBrute.getSpeed());
            TranslateTransition transition3 = createTransition(golemBrute, 400, 290, (int) (Math.sqrt(Math.pow((400 - 300), 2) + Math.pow((280 - 290), 2))) / golemBrute.getSpeed());
            TranslateTransition transition4 = createTransition(golemBrute, 450, 360, (int) (Math.sqrt(Math.pow((400 - 450), 2) + Math.pow((360 - 290), 2))) / golemBrute.getSpeed());
            TranslateTransition transition5 = createTransition(golemBrute, 600, 360, (int) (Math.sqrt(Math.pow((400 - 600), 2) + Math.pow((360 - 360), 2))) / golemBrute.getSpeed());
            TranslateTransition transition6 = createTransition(golemBrute, 650, 200, (int) (Math.sqrt(Math.pow((650 - 600), 2) + Math.pow((360 - 200), 2))) / golemBrute.getSpeed());
            TranslateTransition transition7 = createTransition(golemBrute, 800, 110, (int) (Math.sqrt(Math.pow((800 - 650), 2) + Math.pow((110 - 200), 2))) / golemBrute.getSpeed());
            TranslateTransition transition8 = createTransition(golemBrute, 1000, 110, (int) (Math.sqrt(Math.pow((1000 - 800), 2) + Math.pow((110 - 110), 2))) / golemBrute.getSpeed());


            transition.play();
            transition.setOnFinished(actionEvent1 -> transition2.play());
            transition2.setOnFinished(actionEvent1 -> transition3.play());
            transition3.setOnFinished(actionEvent1 -> transition4.play());
            transition4.setOnFinished(actionEvent1 -> transition5.play());
            transition5.setOnFinished(actionEvent1 -> transition6.play());
            transition6.setOnFinished(actionEvent1 -> transition7.play());
            transition7.setOnFinished(actionEvent1 -> transition8.play());

            transition8.setOnFinished(actionEvent1 -> {
                if (sence.getChildren().contains(golemBrute.getWalking()) && golemBrute.getWalking().getTranslateX() == 1000) {
                    sence.getChildren().remove(golemBrute.getWalking());
                    sence.getChildren().remove(golemBrute.getHealthBarGroup());
                    heroes.remove(golemBrute);
                    DataBase.getDataBase().setHeart(DataBase.getDataBase().getHeart() - golemBrute.getAttackPower());
                    if (DataBase.getDataBase().getHeart() <= 0) {
                        heartL.setText("0");
                        DataBase.getDataBase().setHeart(0);
                        if (!isLose) {
                            System.out.println("You lose the game");
                            showLoseMessage();
                            sence.getChildren().add(backImag);
                            sence.getChildren().add(backBut);
                        }
                        isLose = true;

                    } else {
                        heartL.setText(String.valueOf(DataBase.getDataBase().getHeart()));
                    }

                    if (heroes.isEmpty() && DataBase.getDataBase().getHeart() > 0 && isAttackFour) {
                        System.out.println("you win");
            showWinMessage();
                        try {
                            if (DataBase.getDataBase().showLevel(statement, mainPlayer.getUserName()) == 1) {
                                DataBase.getDataBase().updateLevel(statement, mainPlayer.getUserName());
                            }
                        } catch (SQLException e) {
                            throw new RuntimeException(e);
                        }
                        isAttackFour = false;
                    }
                }
            });

        }));
        timeline4.setCycleCount(6);


    }

    private void startCountdown1() {
        final int[] secondsRemaining = {5};
        countdownLabel.setText("5");
        Timeline countdownTimeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            secondsRemaining[0]--;
            countdownLabel.setText(String.valueOf(secondsRemaining[0]));
            if (secondsRemaining[0] <= 0) {
                countdownLabel.setText("");
                waveLabal.setText("WAVE 2/4");
                timeline2.play();
            }
        }));
        countdownTimeline.setCycleCount(5);
        countdownTimeline.play();
    }

    private void startCountdow2() {
        final int[] secondsRemaining = {5};
        countdownLabel.setText("5");

        Timeline countdownTimeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            secondsRemaining[0]--;
            countdownLabel.setText(String.valueOf(secondsRemaining[0]));
            if (secondsRemaining[0] <= 0) {
                countdownLabel.setText("");
                waveLabal.setText("WAVE 3/4");
                timeline3.play();
            }
        }));
        countdownTimeline.setCycleCount(5);
        countdownTimeline.play();
    }

    private void startCountdown3() {
        final int[] secondsRemaining = {5};
        countdownLabel.setText("5");
        countdownLabel.setLayoutY(430);

        Timeline countdownTimeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            secondsRemaining[0]--;
            countdownLabel.setText(String.valueOf(secondsRemaining[0]));
            if (secondsRemaining[0] <= 0) {
                countdownLabel.setText("");
                waveLabal.setText("WAVE 4/4");
                timeline4.play();
            }
        }));
        countdownTimeline.setCycleCount(5);
        countdownTimeline.play();
    }


    private TranslateTransition createTransition(Hero hero, double toX, double toY, int time) {
        TranslateTransition transition = new TranslateTransition(Duration.seconds(time), hero.getWalking());
        transition.setToX(toX);
        transition.setToY(toY);
        return transition;
    }

    private void addTower() {
        sence.getChildren().add(towerB1);
        sence.getChildren().add(towerB2);
        sence.getChildren().add(towerB3);
        sence.getChildren().add(towerB4);
        sence.getChildren().add(tower1);
        sence.getChildren().add(tower2);
        sence.getChildren().add(towe3);
        sence.getChildren().add(tower4);
    }

    private void removeTower() {
        sence.getChildren().remove(tower1);
        sence.getChildren().remove(towerB1);
        sence.getChildren().remove(tower2);
        sence.getChildren().remove(towerB2);
        sence.getChildren().remove(towe3);
        sence.getChildren().remove(towerB3);
        sence.getChildren().remove(tower4);
        sence.getChildren().remove(towerB4);
    }

    private void addUpdateSell() {
        removeUpdateSell();
        sence.getChildren().add(updeteTB);
        sence.getChildren().add(updeteT);
    }

    private void removeUpdateSell() {
        sence.getChildren().remove(updeteTB);
        sence.getChildren().remove(updeteT);
    }

    private void removeSpell() {
        sence.getChildren().remove(coinImage);
        sence.getChildren().remove(coinBIMage);
        sence.getChildren().remove(bombImage);
        sence.getChildren().remove(bombBImage);
        sence.getChildren().remove(iceImage);
        sence.getChildren().remove(iceBIMage);
        sence.getChildren().remove(healthImage);
        sence.getChildren().remove(healthBImage);
    }

    private void showWinMessage() {
        if (gameWon) {
            return;
        }
        gameWon = true;

        VBox winBox = new VBox(10);
        winBox.setAlignment(Pos.CENTER);
        winBox.setPrefSize(400, 160);
        winBox.setLayoutX(300);
        winBox.setLayoutY(220);
        winBox.setStyle("-fx-background-color: rgba(0,0,0,0.85); -fx-background-radius: 12; -fx-border-color: gold; -fx-border-width: 3; -fx-border-radius: 12;");

        Label title = new Label("VICTORY!");
        title.setStyle("-fx-font-size: 36px; -fx-font-weight: bold; -fx-text-fill: gold;");

        Label subtitle = new Label("You defended the kingdom!");
        subtitle.setStyle("-fx-font-size: 16px; -fx-text-fill: white;");

        winBox.getChildren().addAll(title, subtitle);
        sence.getChildren().add(winBox);
        winBox.toFront();
    }

    private void showLoseMessage() {
        VBox loseBox = new VBox(10);
        loseBox.setAlignment(Pos.CENTER);
        loseBox.setPrefSize(400, 160);
        loseBox.setLayoutX(300);
        loseBox.setLayoutY(220);
        loseBox.setStyle("-fx-background-color: rgba(0,0,0,0.85); -fx-background-radius: 12; -fx-border-color: darkred; -fx-border-width: 3; -fx-border-radius: 12;");

        Label title = new Label("DEFEAT");
        title.setStyle("-fx-font-size: 36px; -fx-font-weight: bold; -fx-text-fill: red;");

        Label subtitle = new Label("The kingdom has fallen. Try again!");
        subtitle.setStyle("-fx-font-size: 16px; -fx-text-fill: white;");

        loseBox.getChildren().addAll(title, subtitle);
        sence.getChildren().add(loseBox);
        loseBox.toFront();
    }
}
