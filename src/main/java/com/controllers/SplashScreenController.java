package com.controllers;

import java.io.IOException;

import com.relief_system.App;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.util.Duration;

/**
 * SplashScreenController shows the splash screen briefly,
 * then moves the user to the home screen
 * @author Fantastic Four
 */
public class SplashScreenController {

    /**
     * initialize starts a short timer that switches to the home screen
     */
    @FXML
    private void initialize() {
        PauseTransition delay = new PauseTransition(Duration.seconds(2.5));
        delay.setOnFinished(event -> goHome());
        delay.play();
    }

    /**
     * goHome switches the scene to the home screen
     */
    private void goHome() {
        try {
            App.setRoot("home");
        } catch (IOException e) {
            System.err.println("Home screen could not be loaded: " + e.getMessage());
        }
    }
}
