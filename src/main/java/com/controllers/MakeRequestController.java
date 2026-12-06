package com.controllers;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import com.model.Being;
import com.model.HurricaneReliefApplication;
import com.model.PartyMember;
import com.model.ReliefRequest;
import com.model.ReliefRequestStatus;
import com.model.Skills;
import com.relief_system.App;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Pane;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.NumberBinding;

public class MakeRequestController implements Initializable {
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        NumberBinding scale = Bindings.min(windowContainer.widthProperty().divide(800.0), windowContainer.heightProperty().divide(600.0));
        designPane.scaleXProperty().bind(scale);
        designPane.scaleYProperty().bind(scale);

        ToggleGroup medicalGroup = new ToggleGroup();
        medical_assistance_yes.setToggleGroup(medicalGroup);
        medical_assistance_no.setToggleGroup(medicalGroup);

        ToggleGroup travelGroup = new ToggleGroup();
        travel_yes.setToggleGroup(travelGroup);
        travel_no.setToggleGroup(travelGroup);

        ToggleGroup petsGroup = new ToggleGroup();
        pets_yes.setToggleGroup(petsGroup);
        pets_no.setToggleGroup(petsGroup);

        ToggleGroup homeGroup = new ToggleGroup();
        home_yes.setToggleGroup(homeGroup);
        home_no.setToggleGroup(homeGroup);

        for (int i = 1; i < 16; ++i) {
            number_party_members.getItems().add(i);
        }


        number_party_members.setOnAction(event -> {
            int numberParty = number_party_members.getValue().intValue();
            vbox_party_member.getChildren().clear(); // replace, don't add to, the previous fields
            vbox_party_member.setSpacing(16);
            vbox_party_member.setPadding(new Insets(16));
            vbox_party_member.setFillWidth(true);

            for (int i = 0; i < numberParty; ++i) {
                VBox memberCard = new VBox(14);
                memberCard.getStyleClass().add("member-card");

                Label lbl_member_number = new Label("Party Member "+(i+1));
                lbl_member_number.getStyleClass().add("member-heading");
                Label lbl_member_name = new Label("Enter first and last name *");
                TextField txt_member_name = new TextField();

                Label lbl_member_age = new Label("Enter year born *");
                TextField txt_year_born = new TextField();

                Label lbl_member_medical_assistance = new Label("Needs medical assistance? *");
                RadioButton member_medical_assistance_yes = new RadioButton("Yes");
                RadioButton member_medical_assistance_no = new RadioButton("No");
                ToggleGroup member_medical_group = new ToggleGroup();
                member_medical_assistance_yes.setToggleGroup(member_medical_group);
                member_medical_assistance_no.setToggleGroup(member_medical_group);

                Label lbl_being = new Label("Select the party member type. *");
                RadioButton person = new RadioButton("Person");
                RadioButton dog = new RadioButton("Dog");
                RadioButton cat = new RadioButton("Cat");
                ToggleGroup being_group = new ToggleGroup();
                person.setToggleGroup(being_group);
                dog.setToggleGroup(being_group);
                cat.setToggleGroup(being_group);

                vbox_party_member.getChildren().add(lbl_member_number);
                vbox_party_member.getChildren().add(lbl_member_name);
                vbox_party_member.getChildren().add(txt_member_name);
                vbox_party_member.getChildren().add(lbl_member_age);
                vbox_party_member.getChildren().add(txt_year_born);
                vbox_party_member.getChildren().add(lbl_member_medical_assistance);
                vbox_party_member.getChildren().add(member_medical_assistance_yes);
                vbox_party_member.getChildren().add(member_medical_assistance_no);
                vbox_party_member.getChildren().add(lbl_being);
                vbox_party_member.getChildren().add(person);
                vbox_party_member.getChildren().add(dog);
                vbox_party_member.getChildren().add(cat);
            }
        });

        // start with one party member so the form is never missing a count
        number_party_members.setValue(1);
    }

    public static final int NUMBER_VBOX_CHILDREN = 12; 

    @FXML
    private StackPane windowContainer;

    @FXML 
    private Pane designPane;
    
    @FXML
    private TextField txt_street_address;

    @FXML
    private TextField txt_city;

    @FXML
    private TextField txt_state;

    @FXML
    private TextField txt_zip;

    @FXML
    private MenuButton skillsMenu;

    @FXML
    private ComboBox<Number> number_party_members;

    @FXML
    private RadioButton medical_assistance_yes;

    @FXML
    private RadioButton medical_assistance_no;

    @FXML
    private ToggleGroup medical_group;

    @FXML
    private RadioButton travel_yes;

    @FXML
    private RadioButton travel_no;

    @FXML
    private ToggleGroup travel_group;

    @FXML
    private RadioButton pets_yes;

    @FXML 
    private RadioButton pets_no;

    @FXML
    private ToggleGroup pets_group;

    @FXML
    private RadioButton home_yes;

    @FXML
    private RadioButton home_no;

    @FXML
    private ToggleGroup home_group; 

    @FXML
    ScrollPane party_members_info;

    @FXML
    VBox vbox_party_member;

    @FXML
    private void selectWoundCare() {
        skillsMenu.setText("Wound care");
    }

    @FXML
    private void selectCPR() {
        skillsMenu.setText("CPR");
    }

    @FXML
    private void selectSearchAndRescue() {
        skillsMenu.setText("Search and rescue");
    }

    @FXML
    private void selectFloodRescue() {
        skillsMenu.setText("Flood rescue");
    }

    @FXML
    private void selectTransportation() {
        skillsMenu.setText("Transportation");
    }

    @FXML
    private void btnSubmitRequestClicked(MouseEvent event) throws IOException { 
        String street_address = txt_street_address.getText(); // add staying indoors to screen
        String city = txt_city.getText(); 
        String state = txt_state.getText();
        String zip = txt_zip.getText();
        boolean medicalHelp = getQuestionAnswer(medical_group);
        boolean travelHelp = getQuestionAnswer(travel_group);
        boolean atHome = getQuestionAnswer(home_group);
        boolean petsHome = getQuestionAnswer(pets_group);
        Skills skill = Skills.NONE;
        switch (skillsMenu.getText()) {
            case "Wound care" -> skill = Skills.WOUND_CARE;
            case "CPR" -> skill = Skills.CPR;
            case "Search and rescue" -> skill = Skills.SEARCH_AND_RESCUE;
            case "Flood rescue" -> skill = Skills.FLOOD_RESCUE;
            case "Transportation" -> skill = Skills.TRANSPORTATION;      
        }
        ArrayList<PartyMember> partyMembers = getPartyMemberAttributes();
        HurricaneReliefApplication application = HurricaneReliefApplication.getInstance();
        ReliefRequest request = new ReliefRequest(application.getCurrentUser().getUuid(), street_address, city, state, zip, false, travelHelp, medicalHelp, ReliefRequestStatus.SUBMITTED, 0, atHome, petsHome, skill);
        request.setPartyMembers(partyMembers);
        application.addReliefRequest(request);
        App.setRoot("userHome");
    }

    private boolean getQuestionAnswer(ToggleGroup group) {
        RadioButton selected = (RadioButton) group.getSelectedToggle();
        if (selected != null) {
            String answer = selected.getText();
            return answer.equals("Yes");
        }
        else
            return false;
    }

    private ArrayList<PartyMember> getPartyMemberAttributes() {
        ArrayList<PartyMember> partyMembers = new ArrayList<PartyMember>();
        int numberParty = number_party_members.getValue().intValue(); 
        for (int i = 0; i < numberParty; ++i) { 
            String memberName = ((TextField) vbox_party_member.getChildren().get(2 + NUMBER_VBOX_CHILDREN*i)).getText();
            String yearBorn = ((TextField)vbox_party_member.getChildren().get(4+NUMBER_VBOX_CHILDREN*i)).getText();
            boolean memberMedicalHelp = getQuestionAnswer(((RadioButton) vbox_party_member.getChildren().get(6 + NUMBER_VBOX_CHILDREN*i)).getToggleGroup());
            ToggleGroup being_toggle_group = ((RadioButton) vbox_party_member.getChildren().get(9 + NUMBER_VBOX_CHILDREN*i)).getToggleGroup();
            Being being = Being.valueOf(((RadioButton) being_toggle_group.getSelectedToggle()).getText().toUpperCase());
            PartyMember partyMember = new PartyMember(memberName, yearBorn, memberMedicalHelp, being);
            partyMembers.add(partyMember);
        } 
        return partyMembers;
    }

}

