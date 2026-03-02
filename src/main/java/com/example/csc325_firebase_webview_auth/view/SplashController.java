package com.example.csc325_firebase_webview_auth.view;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ProgressBar;
import javafx.util.Duration;
import java.net.URL;
import java.util.ResourceBundle;

public class SplashController implements Initializable {

    @FXML
    private ProgressBar progressBar;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Timeline timeline = new Timeline();

        // Move progress bar from 0 to 1 over 2 seconds
        for (int i = 0; i <= 20; i++) {
            double value = i / 20.0;
            KeyFrame frame = new KeyFrame(Duration.millis(i * 100), e -> {
                progressBar.setProgress(value);
            });
            timeline.getKeyFrames().add(frame);
        }

        // After 2 seconds, go to the login screen
        timeline.getKeyFrames().add(new KeyFrame(Duration.millis(2200), e -> {
            try {
                App.setRoot("/files/login.fxml");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }));

        timeline.play();
    }
}