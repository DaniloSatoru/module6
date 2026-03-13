package com.example.csc325_firebase_webview_auth.view;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.util.Duration;

public class SplashController {

    @FXML private ProgressBar progressBar;
    @FXML private Label statusLabel;

    private static final String[] MESSAGES = {
        "Initializing…",
        "Loading resources…",
        "Preparing interface…",
        "Almost ready…",
        "Welcome!"
    };

    @FXML
    public void initialize() {
        animateSplash();
    }

    private void animateSplash() {
        final double totalMs = 3200;
        Timeline timeline = new Timeline();

        KeyValue kv0 = new KeyValue(progressBar.progressProperty(), 0.0);
        KeyValue kv1 = new KeyValue(progressBar.progressProperty(), 1.0);
        timeline.getKeyFrames().addAll(
            new KeyFrame(Duration.ZERO, kv0),
            new KeyFrame(Duration.millis(totalMs), kv1)
        );

        int count = MESSAGES.length;
        for (int i = 0; i < count; i++) {
            final String msg = MESSAGES[i];
            double delay = (totalMs / (count - 1)) * i;
            timeline.getKeyFrames().add(
                new KeyFrame(Duration.millis(delay), e -> statusLabel.setText(msg))
            );
        }

        timeline.setOnFinished(e -> {
            try {
                App.setRoot("/files/AccessFBView.fxml");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        timeline.play();
    }
}
