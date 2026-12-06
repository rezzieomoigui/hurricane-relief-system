package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.model.HurricaneReliefApplication;
import com.model.Skills;
import com.model.UserType;
import com.relief_system.App;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.RadioButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

public class SignUpVolunteerController implements Initializable {
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        DoubleBinding scale = (DoubleBinding) Bindings.min(windowContainer.widthProperty().divide(800.0), windowContainer.heightProperty().divide(600.0));
        designPane.scaleXProperty().bind(scale);
        designPane.scaleYProperty().bind(scale);
    }

    private String firstName;
    private String lastName;
    private String email;
    private String username;
    private String password;
    private String dateOfBirth;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String language;
    private boolean isAdmin;
    private UserType userType;

    public void setUserInfo(String firstName, String lastName, String email, String username, String password, String dateOfBirth, String address, String city, String state, String zipCode, String language, boolean isAdmin, UserType userType) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.username = username;
        this.password = password;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.language = language;
        this.isAdmin = isAdmin;
        this.userType = userType;
    }

    @FXML 
    private MenuButton skillsMenuButton;

    @FXML 
    private StackPane windowContainer;

    @FXML
    private Pane designPane;

    /*
    @FXML 
    private CheckMenuItem skillWoundCare;

    @FXML 
    private CheckMenuItem skillCPR;

    @FXML 
    private CheckMenuItem skillSearchAndRescue;

    @FXML 
    private CheckMenuItem skillFloodRescue;

    @FXML 
    private CheckMenuItem skillTransportation;
    */
 
    private Skills selectedSkill;

    @FXML 
    private RadioButton firstResponder_yes;

    @FXML 
    private RadioButton firstResponder_no;

    @FXML 
    private RadioButton canSwim_yes;

    @FXML 
    private RadioButton canSwim_no;

    @FXML 
    private RadioButton isShelterOwner_yes;

    @FXML 
    private RadioButton isShelterOwner_no;

    @FXML 
    private Button btnCreateAccount;

    @FXML 
    private Label lbl_error;

    @FXML 
    private void selectCPR() {
        selectedSkill = Skills.CPR;
        skillsMenuButton.setText("CPR");
    }

    @FXML 
    private void selectWoundCare() {
        selectedSkill = Skills.WOUND_CARE;
        skillsMenuButton.setText("Wound Care");
    }

    @FXML 
    private void selectSearchAndRescue() {
        selectedSkill = Skills.SEARCH_AND_RESCUE;
        skillsMenuButton.setText("Search and Rescue");
    }

    @FXML 
    private void selectFloodRescue() {
        selectedSkill = Skills.FLOOD_RESCUE;
        skillsMenuButton.setText("Flood Rescue");
    }

    @FXML 
    private void selectTransportation() {
        selectedSkill = Skills.TRANSPORTATION;
        skillsMenuButton.setText("Transportation");
    }

    @FXML 
    public void btnSubmitClicked(MouseEvent event) throws IOException {
        /* 
        ArrayList<Skills> selectedSkills = new ArrayList<>();
        switch (skillsMenuButton.getText()) {
            case "Wound Care":
                selectedSkills.add(Skills.WOUND_CARE);
                break;
            case "CPR":
                selectedSkills.add(Skills.CPR);
                break;
            case "Transportation":
                selectedSkills.add(Skills.TRANSPORTATION);
                break;
            default:
                lbl_error.setText("Please select a valid skill.");
                return;
        }
        */
       lbl_error.setText("");
       if (selectedSkill == null) {
            lbl_error.setText("Please select your top skill.");
            return;
        }
        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();
        
        if (skillsMenuButton.getText().equals("Select Skill")) {
            lbl_error.setText("Please select a skill.");
            return;
        }
        if (!firstResponder_yes.isSelected() && !firstResponder_no.isSelected() && !canSwim_yes.isSelected() && !canSwim_no.isSelected() && !isShelterOwner_yes.isSelected() && !isShelterOwner_no.isSelected()) {
            lbl_error.setText("Please fill out all fields.");
            return;
        }
        boolean firstResponder = false;
        if (firstResponder_yes.isSelected()) {
            app.setFirstResponder(true);
            firstResponder = true;
        } else if (firstResponder_no.isSelected()) {
            app.setFirstResponder(false);
        } else {
            lbl_error.setText("Please select if you are a first responder.");
            return;
        }

        boolean canSwim = false;
        if (canSwim_yes.isSelected()) {
            app.setCanSwim(true);
            canSwim = true;
        } else if (canSwim_no.isSelected()) {
            app.setCanSwim(false);
        } else {
            lbl_error.setText("Please select if you can swim.");
            return;
        }

        boolean isShelterOwner = false;
        if(isShelterOwner_yes.isSelected()) {
            app.setShelterOwner(true);
            isShelterOwner = true;
        } else if (isShelterOwner_no.isSelected()) {
            app.setShelterOwner(false);
        } else {
            lbl_error.setText("Please select if you are a shelter owner.");
            return;
        }

        if (!app.createVolunteerAccount(firstName, lastName, username, password, email, dateOfBirth, address, city, state, zipCode, language, isAdmin, userType, selectedSkill, firstResponder, canSwim, isShelterOwner)) {
            lbl_error.setText("Failed to create volunteer account. Please look back at your inputs.");
        } else {
            app.login(username, password);
            App.setRoot("volunteerDashboard");
        }
    }

    /**
     * switchToLogin goes to the sign in page
     * @throws IOException if the page cannot be loaded
     */
    @FXML
    private void switchToLogin() throws IOException {
        App.setRoot("login");
    }
}
