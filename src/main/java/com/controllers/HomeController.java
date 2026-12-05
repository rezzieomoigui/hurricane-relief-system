package com.controllers;
/**
 * PrimaryController class handles the primary view of the application
 * @author Fantastic Four
 */
import java.io.IOException;

import com.model.HurricaneReliefApplication;
import com.relief_system.App;

import javafx.fxml.FXML;
/**
 * PrimaryController class handles the primary view of the application
 * @author Fantastic Four
 */
public class HomeController {

    @FXML
    private void switchToLogin() throws IOException {
        App.setRoot("login");
    }

    @FXML
    private void onBtnClickedGetHelp() throws IOException {
        HurricaneReliefApplication application = HurricaneReliefApplication.getInstance();
        if (application.getCurrentUser() == null)
            App.setRoot("login");
        if (application.hasReliefRequest(application.getCurrentUser())) {
            App.setRoot("userHome");
        }
        App.setRoot("makeRequest");
    }

    @FXML
    private void onBtnClickedGiveHelp() throws IOException {
        HurricaneReliefApplication application = HurricaneReliefApplication.getInstance();
        if (application.getCurrentUser() == null)
            App.setRoot("login");
        App.setRoot("volunteerDashboard");
    }

    
}
