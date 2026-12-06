package com.controllers;
/**
 * SecondaryController class handles the secondary view of the application
 * @author Fantastic Four
 */
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.model.HurricaneReliefApplication;
import com.model.UserType;
import com.relief_system.App;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

/**
 * SecondaryController class handles the secondary view of the application
 * @author Fantastic Four
 */
public class LoginController implements Initializable {

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        DoubleBinding scale = (DoubleBinding) Bindings.min(windowContainer.widthProperty().divide(800.0), windowContainer.heightProperty().divide(600.0));
        designPane.scaleXProperty().bind(scale);
        designPane.scaleYProperty().bind(scale);
    }

    @FXML 
    private StackPane windowContainer;

    @FXML
    private Pane designPane;

    @FXML
    private TextField txt_username;

    @FXML
    private PasswordField txt_password;

    @FXML
    private Label lbl_error;
    
    /**@FXML 
    void login(ActionEvent event) {
        HurricaneReliefApplication app = new HurricaneReliefApplication();
        String username = txt_username.getText();
        String password = txt_password.getText();
        return app.login(username, password);
    }**/
    @FXML
    private void switchToHome() throws IOException {
        App.setRoot("home");
    }

    @FXML
    private void btnLoginClicked(MouseEvent event) throws IOException {
        String username = txt_username.getText();
        String password = txt_password.getText();
        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();

        if (!app.login(username, password)) {
            lbl_error.setText("Invalid login credentials.");
            return;
        }

        if (app.getCurrentUser().getUserType() == UserType.USER) {
            if (app.getReliefRequest(app.getCurrentUser()) != null)
                App.setRoot("userHome");
            else
                App.setRoot("makeRequest");
        }
        else
            App.setRoot("volunteerDashboard");
    }

    @FXML
    private void btnSignupClicked(MouseEvent event) throws IOException {
        App.setRoot("signup");
    }

}