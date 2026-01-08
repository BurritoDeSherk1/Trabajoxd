package com.mycompany.mavenproject1;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class PrimaryController {

    @FXML
    private Label timeLabel;

    @FXML
    private Button startBtn, pauseBtn, resetBtn;

    private Timeline timeline;
    private int seconds = 0;

    @FXML
    public void initialize() {
        updateLabel();

        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    seconds++;
                    updateLabel();
                })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
    }

    @FXML
    private void start() {
        timeline.play();
    }

    @FXML
    private void pause() {
        timeline.pause();
    }

    @FXML
    private void reset() {
        timeline.stop();
        seconds = 0;
        updateLabel();
    }

    private void updateLabel() {
        int min = seconds / 60;
        int sec = seconds % 60;
        timeLabel.setText(
                String.format("%02d:%02d", min, sec)
        );
    }
}
