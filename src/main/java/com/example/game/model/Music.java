package com.example.game.model;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class Music {
    private static final Media media = new Media(
            Music.class.getResource("/images/kr4_main_music.mp3").toString());
    public final static MediaPlayer mediaPlayer = new MediaPlayer(media);


    public static void  play() {
        mediaPlayer.setOnEndOfMedia(() -> {
            mediaPlayer.seek(mediaPlayer.getStartTime());
            mediaPlayer.play();
        });
        mediaPlayer.play();
    }

    public static void pause() {
        mediaPlayer.stop();
    }
}