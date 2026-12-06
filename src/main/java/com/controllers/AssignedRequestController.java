package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.time.Year;
import java.util.ArrayList;
import java.util.ResourceBundle;

import com.model.HurricaneReliefApplication;
import com.model.PartyMember;
import com.model.ReliefRequest;
import com.model.ReliefRequestStatus;
import com.model.User;
import com.model.UserList;
import com.relief_system.App;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.NumberBinding;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

/**
 * AssignedRequestController shows the details of the relief request
 * that is currently assigned to the logged-in volunteer
 * @author Fantastic Four
 */
public class AssignedRequestController implements Initializable {

    private static final double DESIGN_WIDTH = 800.0;
    private static final double DESIGN_HEIGHT = 600.0;

    private ReliefRequest assignedRequest;

    @FXML
    private StackPane windowContainer;

    @FXML
    private Pane designPane;

    @FXML
    private Label lbl_submitter;

    @FXML
    private Label lbl_support;

    @FXML
    private Label lbl_address;

    @FXML
    private Label lbl_status;

    @FXML
    private Button btnUpdateStatus;

    @FXML
    private TableView<PartyMember> partyMembersTable;

    @FXML
    private TableColumn<PartyMember, String> nameColumn;

    @FXML
    private TableColumn<PartyMember, String> categoryColumn;

    @FXML
    private TableColumn<PartyMember, String> injuredColumn;

    @FXML
    private TableColumn<PartyMember, Number> ageColumn;

    /**
     * initialize scales the page to the window and fills in the assigned request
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

        prepareTable();

        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();
        assignedRequest = app.getAssignedRequest(app.getCurrentUser());
        if (assignedRequest == null) {
            displayNoAssignment();
            return;
        }
        displayGeneralInfo(assignedRequest);
        displayPartyMembers(assignedRequest);
        displayStatus();
    }

    /**
     * btnUpdateStatusClicked moves the request to its next status
     * (Assigned -> Arrived -> Completed) and saves it
     * @throws IOException if the dashboard cannot be loaded after completing
     */
    @FXML
    private void btnUpdateStatusClicked() throws IOException {
        if (assignedRequest == null) {
            return;
        }
        ReliefRequestStatus current = assignedRequest.getStatus();
        if (current == ReliefRequestStatus.ASSIGNED) {
            assignedRequest.setStatus(ReliefRequestStatus.IN_PROGRESS);
        } else if (current == ReliefRequestStatus.IN_PROGRESS) {
            assignedRequest.setStatus(ReliefRequestStatus.COMPLETED);
        } else {
            return;
        }

        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();
        if (!app.save()) {
            assignedRequest.setStatus(current);
            lbl_status.setText("Could not save. Try again.");
            return;
        }
        if (assignedRequest.getStatus() == ReliefRequestStatus.COMPLETED) {
            App.setRoot("volunteerDashboard");
            return;
        }
        displayStatus();
    }

    /**
     * displayStatus shows the request's status and labels the update button with the next step
     */
    private void displayStatus() {
        ReliefRequestStatus status = assignedRequest.getStatus();
        if (status == ReliefRequestStatus.ASSIGNED) {
            lbl_status.setText("Status: On the way");
            btnUpdateStatus.setText("Mark as arrived");
            btnUpdateStatus.setDisable(false);
        } else if (status == ReliefRequestStatus.IN_PROGRESS) {
            lbl_status.setText("Status: Arrived");
            btnUpdateStatus.setText("Mark as completed");
            btnUpdateStatus.setDisable(false);
        } else {
            lbl_status.setText("Status: " + formatEnum(status.str));
            btnUpdateStatus.setDisable(true);
        }
    }

    /**
     * btnBackClicked returns the volunteer to their dashboard
     * @throws IOException if the dashboard FXML cannot be loaded
     */
    @FXML
    private void btnBackClicked() throws IOException {
        App.setRoot("volunteerDashboard");
    }

    /**
     * displayGeneralInfo fills in who submitted the request, the support needed, and the address
     * @param request the request assigned to the volunteer
     */
    private void displayGeneralInfo(ReliefRequest request) {
        User submitter = UserList.getInstance().getUser(request.getUserUuid());
        if (submitter != null) {
            lbl_submitter.setText(submitter.getFirstName() + " " + submitter.getLastName());
        } else {
            lbl_submitter.setText("Unknown");
        }

        if (request.getSkillsNeed() != null) {
            lbl_support.setText(formatEnum(request.getSkillsNeed().str));
        } else {
            lbl_support.setText("Not specified");
        }

        lbl_address.setText(request.getAddress() + ", " + request.getCity() + ",\n"
                + request.getState() + " " + request.getZipCode());
    }

    /**
     * displayNoAssignment shows a friendly message when the volunteer has no assigned request
     */
    private void displayNoAssignment() {
        lbl_submitter.setText("—");
        lbl_support.setText("—");
        lbl_address.setText("No request assigned yet.");
        partyMembersTable.setPlaceholder(new Label("You don't have an assigned request right now."));
        btnUpdateStatus.setDisable(true);
    }

    /**
     * displayPartyMembers loads the request's party members into the table
     * @param request the request assigned to the volunteer
     */
    private void displayPartyMembers(ReliefRequest request) {
        ArrayList<PartyMember> partyMembers = request.getPartyMembers();
        if (partyMembers != null) {
            partyMembersTable.getItems().setAll(partyMembers);
        }
    }

    /**
     * prepareTable tells each column which party member value to show
     */
    private void prepareTable() {
        partyMembersTable.setPlaceholder(new Label("No party members listed."));
        nameColumn.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getName()));
        categoryColumn.setCellValueFactory(cell -> new ReadOnlyStringWrapper(
                cell.getValue().getType() == null ? "" : formatEnum(cell.getValue().getType().str)));
        injuredColumn.setCellValueFactory(cell -> new ReadOnlyStringWrapper(
                cell.getValue().needsMedicalAssistance() ? "Yes" : "No"));
        ageColumn.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(calculateAge(cell.getValue())));
    }

    /**
     * calculateAge works out a party member's age from the year they were born
     * @param member the party member
     * @return the age, or null if the birth year is missing or not a number
     */
    private Integer calculateAge(PartyMember member) {
        try {
            int yearBorn = Integer.parseInt(member.getYearBorn().trim());
            return Year.now().getValue() - yearBorn;
        } catch (NumberFormatException | NullPointerException e) {
            return null;
        }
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
            return value; // keep short acronyms like CPR as they are
        }
        String words = value.replace('_', ' ').toLowerCase();
        return Character.toUpperCase(words.charAt(0)) + words.substring(1);
    }
}
