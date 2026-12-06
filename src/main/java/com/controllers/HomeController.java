package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.NumberBinding;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

/**
 * HomeController handles the home page of the application
 * @author Fantastic Four
 */
public class HomeController implements Initializable {

    private static final double DESIGN_WIDTH = 800.0;
    private static final double DESIGN_HEIGHT = 600.0;

    @FXML
    private StackPane windowContainer;

    @FXML
    private Pane designPane;

    /**
     * initialize scales the page to fit the window
     * @param url location used to resolve relative paths
     * @param rb resources used to localize the root object
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        NumberBinding scale = Bindings.min(
                windowContainer.widthProperty().divide(DESIGN_WIDTH),
                windowContainer.heightProperty().divide(DESIGN_HEIGHT));
        designPane.scaleXProperty().bind(scale);
        designPane.scaleYProperty().bind(scale);
    }

    /**
     * onBtnClickedGetHelp handles the "Get help" button on the home page
     * @throws IOException if the next page cannot be loaded
     */
    @FXML
    private void onBtnClickedGetHelp() throws IOException {
        NavBarController.goToGetHelp();
    }

    /**
     * onBtnClickedGiveHelp handles the "Give help" button on the home page
     * @throws IOException if the next page cannot be loaded
     */
    @FXML
    private void onBtnClickedGiveHelp() throws IOException {
        NavBarController.goToGiveHelp();
    }
}
