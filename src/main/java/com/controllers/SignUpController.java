package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.beans.binding.DoubleBinding;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import com.model.HurricaneReliefApplication;
import com.relief_system.App;
import com.model.UserType;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

public class SignUpController implements Initializable {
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
    private TextField txt_firstName;

    @FXML
    private TextField txt_lastName;

    @FXML
    private TextField txt_email;

    @FXML
    private TextField txt_username;

    @FXML
    private PasswordField txt_password;

    @FXML
    private MenuButton accountTypeMenuButton;

    @FXML 
    private TextField txt_dateOfBirth;

    @FXML 
    private MenuButton languageMenuButton;

    @FXML
    private TextField txt_address;

    @FXML
    private TextField txt_city;

    @FXML
    private TextField txt_state;

    @FXML
    private TextField txt_zipCode;

    @FXML
    private Label lbl_error;

    @FXML
    private void selectVictim() {
        accountTypeMenuButton.setText("Victim");
    }

    @FXML 
    private void selectVolunteer() {
        accountTypeMenuButton.setText("Volunteer");
    }

    @FXML 
    private void selectAdministrator() {
        accountTypeMenuButton.setText("Administrator");
    }

    @FXML 
    private void selectEnglish() {
        languageMenuButton.setText("English");
    }

    @FXML 
    private void selectSpanish() {
        languageMenuButton.setText("Spanish");
    }

    @FXML 
    private void switchToLogin() throws IOException {
        App.setRoot("login");
    }

    @FXML
    private void btnCreateAccountClicked(MouseEvent event) throws IOException {
        String firstName = txt_firstName.getText();
        String lastName = txt_lastName.getText();
        String email = txt_email.getText();
        String username = txt_username.getText();
        String password = txt_password.getText();
        UserType accountType; 
        switch (accountTypeMenuButton.getText()) {
            case "Victim":
                accountType = UserType.USER;
                break;
            case "Volunteer":
                accountType = UserType.VOLUNTEER;
                break;
            case "Administrator":
                accountType = UserType.ADMIN;
                break;
            default:
                lbl_error.setText("Please select an account type.");
                return;
        }
        boolean isAdministrator = false;
        if (accountType == UserType.ADMIN) {
            isAdministrator = true;
        }
        String dateOfBirth = txt_dateOfBirth.getText();
        String address = txt_address.getText();
        String city = txt_city.getText();
        String state = txt_state.getText();
        String zipCode = txt_zipCode.getText();
        String language = languageMenuButton.getText();
        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || username.isEmpty() || password.isEmpty() || dateOfBirth.isEmpty() || address.isEmpty() || city.isEmpty() || state.isEmpty() || zipCode.isEmpty() || language.isEmpty()) {
            lbl_error.setText("Please fill in all required fields.");
            return;
        }
        if (!email.contains("@") || !email.contains(".")) {
            lbl_error.setText("Please enter a valid email address.");
            return;
        }
        if (password.length() < 6 || !password.matches(".*\\d.*") || !password.matches(".*[a-zA-Z].*")) {
            lbl_error.setText("Password must be over 6 characters with letters and numbers.");
            return;
        }
        if (language.isEmpty()) {
            lbl_error.setText("Please select a language.");
            return;
        }
        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();

        if (accountType == UserType.VOLUNTEER) {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("signUpVolunteer.fxml"));
            Parent volunteerScreen = loader.load();
            SignUpVolunteerController volunteerSignUpController = loader.getController();
            volunteerSignUpController.setUserInfo(firstName, lastName, email, username, password, dateOfBirth, address, city, state, zipCode, language, isAdministrator, accountType);
            txt_firstName.getScene().setRoot(volunteerScreen);
            return;
        }
        if (!app.createAccount(firstName, lastName, username, password, email, dateOfBirth, address, city, state, zipCode, language, isAdministrator, accountType)) {
            lbl_error.setText("Account creation failed. Please check your input.");
        }
        App.setRoot("login");
    }
}
