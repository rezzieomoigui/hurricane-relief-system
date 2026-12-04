package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.beans.binding.DoubleBinding;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import com.model.HurricaneReliefApplication;
import com.relief_system.App;
import com.model.UserType;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.beans.binding.Bindings;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import com.model.ShelterList;
import com.model.ReliefRequest;
import com.model.Shelter;
import javafx.scene.layout.VBox;

public class findSheltersController implements Initializable {
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        DoubleBinding scale = (DoubleBinding) Bindings.min(windowContainer.widthProperty().divide(900.0), windowContainer.heightProperty().divide(750.0));
        designPane.scaleXProperty().bind(scale);
        designPane.scaleYProperty().bind(scale);

        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();
        ReliefRequest request = app.getReliefRequest(app.getCurrentUser());
        type1.setText("No matching shelters found.");
        status1.setText("");
        address1.setText("");
        type2.setText("No matching shelters found.");
        status2.setText("");
        address2.setText("");
        type3.setText("No matching shelters found.");
        status3.setText("");
        address3.setText("");
        try {
            int numPeople = app.getNumPeople(request);
            ArrayList<Shelter> excludedShelters = new ArrayList<>();
            Shelter shelter1 = app.closestMatchingShelters(numPeople, request, excludedShelters);
            if (shelter1 != null) {
                type1.setText(String.valueOf(shelter1.getShelterType()));
                status1.setText("Status: " + shelter1.getStatus());
                address1.setText(shelter1.getAddress());
                excludedShelters.add(shelter1);
            } else {
                type1.setText("No matching shelters found.");
                status1.setText("");
                address1.setText("");
            }
            Shelter shelter2 = app.closestMatchingShelters(numPeople, request, excludedShelters);
            if (shelter2 != null) {
                type2.setText(String.valueOf(shelter2.getShelterType()));
                status2.setText("Status: " + shelter2.getStatus());
                address2.setText(shelter2.getAddress());
                excludedShelters.add(shelter2);
            } else {
                type2.setText("No matching shelters found.");
                status2.setText("");
                address2.setText("");
            }
            Shelter shelter3 = app.closestMatchingShelters(numPeople, request, excludedShelters);
            if (shelter3 != null) {
                type3.setText(String.valueOf(shelter3.getShelterType()));
                status3.setText("Status: " + shelter3.getStatus());
                address3.setText(shelter3.getAddress());
            } else {
                type3.setText("No matching shelters found.");
                status3.setText("");
                address3.setText("");
            }
        } catch (IOException | InterruptedException e) {
            lbl_error.setText("Unable to find matching shelters. Please try again.");
        }
    }

    @FXML 
    private StackPane windowContainer;

    @FXML
    private VBox designPane;
    
    @FXML 
    private TextField zipCodeField;

    @FXML 
    private Button searchShelters;

    @FXML 
    private CheckBox petsWelcome;

    @FXML
    private CheckBox accessible;

    @FXML 
    private Label status1;

    @FXML 
    private Label status2;

    @FXML 
    private Label status3;

    @FXML 
    private Label address1;

    @FXML 
    private Label address2;

    @FXML 
    private Label address3;

    @FXML 
    private Label type1;

    @FXML 
    private Label type2;

    @FXML 
    private Label type3;

    @FXML 
    private Label lbl_error;
}
