package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.model.HurricaneReliefApplication;
import com.model.User;
import com.model.UserType;
import com.relief_system.App;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Tooltip;

/**
 * NavBarController runs the shared navigation bar (navBar.fxml) that is
 * included at the top of every page, so navigation works the same everywhere
 * @author Fantastic Four
 */
public class NavBarController implements Initializable {

    @FXML
    private Button btnHome;

    @FXML
    private Button btnGetHelp;

    @FXML
    private Button btnGiveHelp;

    @FXML
    private Button btnAccount;

    /**
     * initialize updates the account button and disables options
     * that don't apply to the logged-in user
     * @param url location used to resolve relative paths
     * @param rb resources used to localize the root object
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        User currentUser = HurricaneReliefApplication.getInstance().getCurrentUser();
        if (currentUser == null) {
            btnAccount.setText("Sign in");
            return;
        }
        btnAccount.setText("Sign out");
        if (currentUser.getUserType() == UserType.USER) {
            btnGiveHelp.setDisable(true);
            btnGiveHelp.setTooltip(new Tooltip("Create a volunteer account to give help."));
        }
    }

    /**
     * onHomeClicked goes to the home page
     * @throws IOException if the page cannot be loaded
     */
    @FXML
    private void onHomeClicked() throws IOException {
        App.setRoot("home");
    }

    /**
     * onGetHelpClicked sends the user to sign in, to their existing request,
     * or to the new request form
     * @throws IOException if the page cannot be loaded
     */
    @FXML
    private void onGetHelpClicked() throws IOException {
        goToGetHelp();
    }

    /**
     * goToGetHelp sends the user to sign in, to their existing request,
     * or to the new request form. Shared with other pages' "Get help" buttons.
     * @throws IOException if the page cannot be loaded
     */
    public static void goToGetHelp() throws IOException {
        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();
        User currentUser = app.getCurrentUser();
        if (currentUser == null) {
            App.setRoot("login");
        } else if (app.hasReliefRequest(currentUser)) {
            App.setRoot("userHome");
        } else {
            App.setRoot("makeRequest");
        }
    }

    /**
     * onGiveHelpClicked sends volunteers to their dashboard, or asks guests to sign in
     * @throws IOException if the page cannot be loaded
     */
    @FXML
    private void onGiveHelpClicked() throws IOException {
        goToGiveHelp();
    }

    /**
     * goToGiveHelp sends volunteers to their dashboard and asks guests to sign in.
     * Shared with other pages' "Give help" buttons.
     * @throws IOException if the page cannot be loaded
     */
    public static void goToGiveHelp() throws IOException {
        User currentUser = HurricaneReliefApplication.getInstance().getCurrentUser();
        if (currentUser == null) {
            App.setRoot("login");
        } else if (currentUser.getUserType() != UserType.USER) {
            App.setRoot("volunteerDashboard");
        }
    }

    /**
     * onAccountClicked signs the user in, or signs them out if already signed in
     * @throws IOException if the page cannot be loaded
     */
    @FXML
    private void onAccountClicked() throws IOException {
        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();
        if (app.getCurrentUser() == null) {
            App.setRoot("login");
        } else {
            app.logout();
            App.setRoot("home");
        }
    }
}
