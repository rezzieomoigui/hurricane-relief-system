package com.controllers;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;

public class MakeRequestController implements Initializable {
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        getQuestionAnswers();
    }

    @FXML
    private TextField txt_street_address;

    @FXML
    private TextField txt_city;

    @FXML
    private TextField txt_state;

    @FXML
    private TextField txt_zip;

    @FXML
    private ComboBox<String> volunteer_skills;

    @FXML
    private ComboBox<Number> number_party_members;

    @FXML
    private RadioButton medical_assistance_yes;

    @FXML
    private RadioButton medical_assitance_no;

    @FXML
    private RadioButton travel_yes;

    @FXML
    private RadioButton travel_no;

    @FXML
    private RadioButton pets_yes;

    @FXML 
    private RadioButton pets_no;

    @FXML
    private RadioButton home_yes;

    @FXML
    private RadioButton home_no;

    @FXML
    private ScrollPane party_members_info;

    @FXML
    private void btnSubmitRequestClicked(MouseEvent event) throws IOException {
        String street_address = txt_street_address.getText();
        String city = txt_city.getText();
        String state = txt_state.getText();
        String zip = txt_zip.getText();




    }

    private void getQuestionAnswers() {
        ToggleGroup group = new ToggleGroup();
        home_yes.setToggleGroup(group);
        home_no.setToggleGroup(group);
        group.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                RadioButton selected = (RadioButton) newValue;
                boolean home = Boolean.parseBoolean(selected.getText());
            }
        });
    }

}

