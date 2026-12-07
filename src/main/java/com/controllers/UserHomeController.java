package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.model.HurricaneReliefApplication;
import com.model.ReliefRequest;
import com.model.ReliefRequestStatus;
import com.model.User;
import com.model.UserList;
import com.relief_system.App;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.NumberBinding;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;

/**
 * UserHomeController shows a user the progress of their relief request
 * @author Fantastic Four
 */
public class UserHomeController implements Initializable {

    private static final double DESIGN_WIDTH = 800.0;
    private static final double DESIGN_HEIGHT = 600.0;
    private static final Color DONE = Color.web("#087F78");

    @FXML
    private StackPane windowContainer;

    @FXML
    private Pane designPane;

    @FXML
    private Label lbl_message;

    @FXML 
    private Label user_name;

    @FXML
    private Label lbl_volunteer;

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

    @FXML
    private Line sub_to_vol_line;

    @FXML
    private Line assign_to_arr_line;

    /**
     * initialize scales the page and shows the user's request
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

        displayRequest(HurricaneReliefApplication.getInstance());
        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();
        user_name.setText(app.getCurrentUser().getFirstName() + " " + app.getCurrentUser().getLastName());
    }

    /**
     * displayRequest fills in the volunteer, arrival time, support and progress tracker
     * @param application the running application
     */
    private void displayRequest(HurricaneReliefApplication application) {
        User currentUser = application.getCurrentUser();
        ReliefRequest request = currentUser == null ? null : application.getReliefRequest(currentUser);
        if (request == null) {
            lbl_message.setText("No request yet");
            return;
        }

        if (request.getAssignedVolunteerID() == null) {
            lbl_volunteer.setText("Pending");
            lbl_arrival.setText("Waiting for a volunteer");
        } else {
            UserList userList = application.getUserList();
            User volunteer = userList.getUser(request.getAssignedVolunteerID());
            lbl_volunteer.setText(volunteer == null ? "Assigned" : volunteer.getFirstName() + " " + volunteer.getLastName());
            lbl_arrival.setText(request.getEstimatedArrivalMinutes() + " min");
        }
        lbl_support.setText(request.getSkillsNeed() == null ? "Not specified" : formatEnum(request.getSkillsNeed().str));

        circle_submitted.setFill(DONE);
        ReliefRequestStatus status = request.getStatus();
        lbl_message.setText("Submitted");
        if (status == ReliefRequestStatus.ASSIGNED
                || status == ReliefRequestStatus.IN_PROGRESS
                || status == ReliefRequestStatus.COMPLETED) {
            markStepDone(circle_assigned, sub_to_vol_line);
            lbl_message.setText("Volunteer on the way");
        }
        if (status == ReliefRequestStatus.IN_PROGRESS || status == ReliefRequestStatus.COMPLETED) {
            markStepDone(circle_completed, assign_to_arr_line);
            lbl_message.setText(status == ReliefRequestStatus.COMPLETED ? "Completed" : "Volunteer arrived");
        }
    }

    /**
     * markStepDone colors a step of the progress tracker as finished
     * @param circle the step's circle
     * @param line the line leading into the step
     */
    private void markStepDone(Circle circle, Line line) {
        circle.setFill(DONE);
        line.setStroke(DONE);
        line.setStrokeWidth(3);
    }

    /**
     * formatEnum turns an enum string like SEARCH_AND_RESCUE into "Search and rescue"
     * @param value the enum string
     * @return the readable version of the string
     */
    private String formatEnum(String value) {
        if (value == null || value.isEmpty()) {
            return "";
        }
        if (value.length() <= 3) {
            return value;
        }
        String words = value.replace('_', ' ').toLowerCase();
        return Character.toUpperCase(words.charAt(0)) + words.substring(1);
    }

    /**
     * btnViewSheltersClicked goes to the find shelters page
     * @throws IOException if the page cannot be loaded
     */
    @FXML
    private void btnViewSheltersClicked() throws IOException {
        App.setRoot("findShelters");
    }
}
