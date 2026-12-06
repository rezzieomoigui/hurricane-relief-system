package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.time.Year;
import java.util.ArrayList;
import java.util.ResourceBundle;

import com.model.HurricaneReliefApplication;
import com.model.PartyMember;
import com.model.ReliefRequest;
import com.model.User;
import com.model.UserList;
import com.relief_system.App;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.NumberBinding;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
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
        ReliefRequest assignedRequest = app.getAssignedRequest(app.getCurrentUser());
        if (assignedRequest == null) {
            displayNoAssignment();
            return;
        }
        displayGeneralInfo(assignedRequest);
        displayPartyMembers(assignedRequest);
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
