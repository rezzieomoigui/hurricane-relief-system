package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import com.model.HurricaneReliefApplication;
import com.model.ReliefRequest;
import com.model.ReliefRequestStatus;
import com.model.User;
import com.model.Volunteer;
import com.relief_system.App;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

public class VolunteerDashboardController implements Initializable {

    private ReliefRequest suggestedRequest1;
    private ReliefRequest suggestedRequest2;
    private ReliefRequest suggestedRequest3;
    private ArrayList<ReliefRequest> reliefRequests;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        DoubleBinding scale = (DoubleBinding) Bindings.min(windowContainer.widthProperty().divide(800.0), windowContainer.heightProperty().divide(600.0));
        designPane.scaleXProperty().bind(scale);
        designPane.scaleYProperty().bind(scale);

        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();
        ReliefRequest request = app.getAssignedRequest(app.getCurrentUser());
        //people_helped.setText(String.valueOf(app.getPeopleHelped()));
        volunteer_name.setText(app.getCurrentUser().getFirstName() + " " + app.getCurrentUser().getLastName());
        //requests_completed.setText(String.valueOf(app.getRequestsCompleted()));
        //open_requests.setText(String.valueOf(app.getOpenRequests()));
        User currentUser1 = app.getCurrentUser();
        if (currentUser1 instanceof Volunteer) {
            Volunteer volunteer1 = (Volunteer) currentUser1;
        requests_completed.setText(String.valueOf(app.getReliefRequestsComplete(ReliefRequestStatus.COMPLETED, volunteer1)));
        open_requests.setText(String.valueOf(app.getReliefRequestsOpen(ReliefRequestStatus.SUBMITTED)));
        }
        victim.setText("");
        help_needed.setText("");
        address.setText("");
        notes.setText("Requests will appear here once assigned.");
        notes2.setText("Please check back later.");
        status.setText("No current assignment");
        btn_view_details.setDisable(request == null);
        if (request != null) {
            status.setText(String.valueOf(request.getStatus()));
            if (request.getPartyMembers() != null && !request.getPartyMembers().isEmpty()) {
                victim.setText(request.getPartyMembers().get(0).getName());
            }
            else {
                victim.setText("Name unavailable");
            }
            //victim.setText(request.getPartyMembers().get(0).getName());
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
        request_type_R1.setText("No matching requests.");
        address_R1.setText("");
        number_of_party_members_R1.setText("");
        request_type_R2.setText("");
        address_R2.setText("");
        number_of_party_members_R2.setText("");
        request_type_R3.setText("");
        address_R3.setText("");
        number_of_party_members_R3.setText("");
        User currentUser = app.getCurrentUser();
        if (currentUser instanceof Volunteer) {
            Volunteer volunteer = (Volunteer) currentUser;
            ArrayList<ReliefRequest> suggestedRequests = app.matchingSkillReliefRequest(volunteer.getSkills());
            /*try {
                ReliefRequest closest = app.getSuggestedRequest(volunteer);
                if (closest != null) {
                    suggestedRequests.remove(closest);
                    suggestedRequests.add(0, closest);
                }
            } catch (IOException e) {
                lbl_error.setText("Unable to find suggested requests. Please try again.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }*/
           for (ReliefRequest otherRequest : app.getReliefRequests()) {
                if (suggestedRequests.size() < 3) {
                     if (otherRequest.getStatus() == ReliefRequestStatus.SUBMITTED && !suggestedRequests.contains(otherRequest)) {
                        suggestedRequests.add(otherRequest);
                     }
                }
            }
            if (suggestedRequests.size() > 0) {
                suggestedRequest1 = suggestedRequests.get(0);
                request_type_R1.setText(String.valueOf(suggestedRequest1.getStatus() + " - Needs: " + suggestedRequest1.getSkillsNeed()));
                address_R1.setText(suggestedRequest1.getAddress() + ", " + suggestedRequest1.getCity() + ", " + suggestedRequest1.getState() + " " + suggestedRequest1.getZipCode());
                number_of_party_members_R1.setText("Number of Party Members: " + String.valueOf(suggestedRequest1.getNumPeople()));
            }
            if (suggestedRequests.size() > 1) {
                suggestedRequest2 = suggestedRequests.get(1);
                request_type_R2.setText(String.valueOf(suggestedRequest2.getStatus() + " - Needs: " + suggestedRequest2.getSkillsNeed()));
                address_R2.setText(suggestedRequest2.getAddress() + ", " + suggestedRequest2.getCity() + ", " + suggestedRequest2.getState() + " " + suggestedRequest2.getZipCode());
                number_of_party_members_R2.setText("Number of Party Members: " + String.valueOf(suggestedRequest2.getNumPeople()));
            }
            if (suggestedRequests.size() > 2) {
                suggestedRequest3 = suggestedRequests.get(2);
                request_type_R3.setText(String.valueOf(suggestedRequest3.getStatus() + " - Needs: " + suggestedRequest3.getSkillsNeed()));
                address_R3.setText(suggestedRequest3.getAddress() + ", " + suggestedRequest3.getCity() + ", " + suggestedRequest3.getState() + " " + suggestedRequest3.getZipCode());
                number_of_party_members_R3.setText("Number of Party Members: " + String.valueOf(suggestedRequest3.getNumPeople()));
            }
        }
    }

    @FXML 
    private StackPane windowContainer;

    @FXML
    private Pane designPane;

    @FXML 
    public void btnFindSheltersClicked(MouseEvent event) throws IOException {
        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();
        ReliefRequest request = app.getAssignedRequest(app.getCurrentUser());
        if (request == null) {
            lbl_error.setText("Select a relief request before viewing matching shelters.");
            return;
        }
        App.setRoot("findShelters");
    }

    @FXML 
    public void btnSelectRequestClicked() throws IOException {
        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();
        ReliefRequest request = app.getAssignedRequest(app.getCurrentUser());
        Volunteer volunteer = null;
        User currentUser = app.getCurrentUser();
        if (currentUser instanceof Volunteer) {
            volunteer = (Volunteer) currentUser;
            if (request != null && request.getStatus() != ReliefRequestStatus.COMPLETED) {
                lbl_error.setText("You already have an assigned request. Please complete it before selecting a new one.");
                return;
            }
        }
        ReliefRequest selectedRequest = null;
        if (select_R1.isSelected() && select_R2.isSelected() || select_R1.isSelected() && select_R3.isSelected() || select_R2.isSelected() && select_R3.isSelected() || select_R1.isSelected() && select_R2.isSelected() && select_R3.isSelected()) {
            lbl_error.setText("Please select only one request.");
            return;
        }
        if (select_R1.isSelected()) {
            selectedRequest = suggestedRequest1;
        } else if (select_R2.isSelected()) {
            selectedRequest = suggestedRequest2;
        } else if (select_R3.isSelected()) {
            selectedRequest = suggestedRequest3;
        }

        boolean assigned = app.assignRequestToCurrentVolunteer(selectedRequest);
        if (!assigned) {
            lbl_error.setText("Unable to assign this request.");
            return;
        }
        boolean saved = app.save();
        App.setRoot("volunteerDashboard");
        if (!saved) {
            lbl_error.setText("Assignment could not be saved properly.");
        }
    }

    /**
     * btnViewDetailsClicked opens the details page for the volunteer's assigned request
     * @throws IOException if the page cannot be loaded
     */
    @FXML
    private void btnViewDetailsClicked() throws IOException {
        App.setRoot("assignedRequest");
    }

    @FXML
    private Button btn_view_details;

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
