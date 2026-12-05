package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.model.HurricaneReliefApplication;
import com.model.ReliefRequest;
import com.model.User;
import com.model.UserList;
import com.model.Volunteer;
import com.relief_system.App;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Pane;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.NumberBinding;

public class UserHomeController implements Initializable {
// volunteer needs to be able to mark as submitted
    @FXML 
    private Label lbl_volunteer; 

    @FXML 
    private StackPane windowContainer;

    @FXML 
    private Pane designPane;

    @FXML 
    private Label lbl_arrival; 

    @FXML
    private Label lbl_support; 

    @FXML
    private Circle circle_submitted;

    @FXML
    private Circle circle_assigned;

    @FXML
    private Circle circle_completed;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        NumberBinding scale = Bindings.min(windowContainer.widthProperty().divide(760.0), windowContainer.heightProperty().divide(630.0));
        designPane.scaleXProperty().bind(scale);
        designPane.scaleYProperty().bind(scale);

        HurricaneReliefApplication application = HurricaneReliefApplication.getInstance();
        displayRequest(application);
    }

    private void displayRequest(HurricaneReliefApplication application) {
        // what to do if user does not already have a request?
        User currentUser = application.getCurrentUser();
        System.out.println(currentUser.getUsername());
        ReliefRequest request = application.getReliefRequest(currentUser);
        UserList userList = application.getUserList();
        if (request == null) {
            return;
        }
        if (request.getAssignedVolunteerID() == null) {
            lbl_volunteer.setText("Pending");
            lbl_arrival.setText(".....");
        }
        else {
            Volunteer volunteer = (Volunteer)userList.getUser(request.getAssignedVolunteerID());
            lbl_volunteer.setText(volunteer.getFirstName() + " " + volunteer.getLastName());
            lbl_arrival.setText(Integer.toString(request.getEstimatedArrivalMinutes()));
        }
        lbl_support.setText(request.getSkillsNeed().str.toLowerCase());
        circle_submitted.setFill(Color.BLACK); //black for now; need to coordinate w/ style sheet
        if (request.getStatus().str.equals("Assigned")) {
            circle_assigned.setFill(Color.BLACK);
        }
        else if(request.getStatus().str.equals("Completed")) {
            circle_assigned.setFill(Color.BLACK);
            circle_completed.setFill(Color.BLACK);
        }
    }

    @FXML
    private void btnGetHelpClicked(MouseEvent event) throws IOException {
        App.setRoot("makeRequest");
    }

    @FXML
    private void btnViewSheltersClicked(MouseEvent event) throws IOException {
        App.setRoot("findShelters");
    }
}
