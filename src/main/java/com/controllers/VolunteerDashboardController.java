package com.controllers;

import java.net.URL;
import java.util.ResourceBundle;
import java.io.IOException;
import javafx.scene.input.MouseEvent;

import com.model.HurricaneReliefApplication;
import com.model.ReliefRequest;
import com.relief_system.App;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;

import javafx.fxml.Initializable;

public class VolunteerDashboardController implements Initializable {

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();
        ReliefRequest request = app.getAssignedRequest(app.getCurrentUser());
        //people_helped.setText(String.valueOf(app.getPeopleHelped()));
        volunteer_name.setText(app.getCurrentUser().getFirstName() + " " + app.getCurrentUser().getLastName());
        status.setText(String.valueOf(request.getStatus()));
        //requests_completed.setText(String.valueOf(app.getRequestsCompleted()));
        //open_requests.setText(String.valueOf(app.getOpenRequests()));
        victim.setText("No current assignment");
        help_needed.setText("N/A");
        address.setText("N/A");
        notes.setText("Requests will appear here once assigned.");
        if (request != null) {
            victim.setText(request.getPartyMembers().get(0).getName());
            help_needed.setText(String.valueOf(request.getSkillsNeed()));
            address.setText(request.getAddress() + ", " + request.getCity() + ", " + request.getState() + " " + request.getZipCode());
            String pet = request.getHasPet() ? "Has Pets" : "No Pets";
            String home = request.getIsStayingHome() ? "Staying Home" : "Not Staying Home";
            String indoors = request.getIsIndoors() ? "Indoors" : "Outdoors";
            String mobile = request.getIsMobile() ? "Mobile" : "Not Mobile";
            String medicalAssistance = request.getNeedsMedicalAssistance() ? "Needs Medical Assistance" : "No Medical Assistance";
            notes.setText(pet + ", " + home + ", " + indoors + ",");
            notes2.setText(mobile + ", " + medicalAssistance);
        }
        app.matchingSkillReliefRequest(app.getCurrentUser().getSkills().get(0));
    }

    @FXML
    private void btnViewDetailsClicked(MouseEvent event) throws IOException {
        App.setRoot("assignedRequest");
    }

    @FXML 
    private void btnLogoutClicked(MouseEvent event) throws IOException {
        App.setRoot("login");
    }

    @FXML
    private void btnViewRequestsClicked(MouseEvent event) throws IOException {
        App.setRoot("viewRequests");
    }

    @FXML 
    private Label volunteer_name;

    @FXML 
    private Label status;

    @FXML 
    private Label people_helped;

    @FXML 
    private Label requests_completed;

    @FXML 
    private Label open_requests;

    @FXML 
    private Label victim;

    @FXML 
    private Label help_needed;

    @FXML 
    private Label address;

    @FXML 
    private Label notes;

    @FXML 
    private Label notes2;

    @FXML 
    private Label request_type_R1;

    @FXML 
    private Label request_type_R2;

    @FXML 
    private Label request_type_R3;

    @FXML 
    private Label address_R1;

    @FXML 
    private Label address_R2;

    @FXML 
    private Label address_R3;

    @FXML 
    private Label number_of_party_members_R1;

    @FXML 
    private Label number_of_party_members_R2;

    @FXML 
    private Label number_of_party_members_R3;

    @FXML 
    private Button btn_select_request;

    @FXML 
    private CheckBox select_R1;

    @FXML 
    private CheckBox select_R2;

    @FXML 
    private CheckBox select_R3;

    @FXML 
    private Label lbl_error;
}
