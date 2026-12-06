package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import com.location.Address;
import com.model.HurricaneReliefApplication;
import com.model.ReliefRequest;
import com.model.Shelter;
import com.relief_system.App;
import com.model.ShelterResources;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.input.MouseEvent;
import com.model.User;
import com.model.Volunteer;

public class findSheltersController implements Initializable {
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        DoubleBinding scale = (DoubleBinding) Bindings.min(windowContainer.widthProperty().divide(900.0), windowContainer.heightProperty().divide(750.0));
        designPane.scaleXProperty().bind(scale);
        designPane.scaleYProperty().bind(scale);

        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();
        User currentUser = app.getCurrentUser();
        if (currentUser == null) {
            lbl_error.setText("Please sign in first.");
            return;
        }
        ReliefRequest request;
        if (currentUser instanceof Volunteer) {
            request = app.getAssignedRequest(currentUser);
        } else {
            request = app.getReliefRequest(currentUser);
        }
        if (request == null) {
            lbl_error.setText("No relief request found for the shelter search.");
            return;
        }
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
            System.out.println(shelter1==null);
            if (shelter1 != null) {
                type1.setText(String.valueOf(shelter1.getShelterType()));
                status1.setText("Status: " + shelter1.getStatus());
                if (shelter1.getStatus().str.equals("OPEN")) {
                    status1.setStyle("-fx-background-color:#E0F2E9; -fx-background-radius: 15; -fx-padding:  5 10 5 10;");
                }
                else {
                    status1.setStyle("-fx-background-color:#FDE68A; -fx-background-radius: 15; -fx-padding:  5 10 5 10;");
                }
                address1.setText(shelter1.getAddress());
                excludedShelters.add(shelter1);
                if (shelter1.getShelterResources().contains(ShelterResources.PET_FRIENDLY)) {
                    petIcon1.setImage(new Image(getClass().getResourceAsStream("/com/relief_system/images/pet_icon.png")));
                }
            } else {
                type1.setText("No matching shelters found.");
                status1.setText("");
                address1.setText("");
            }
            Shelter shelter2 = app.closestMatchingShelters(numPeople, request, excludedShelters);
            if (shelter2 != null) {
                type2.setText(String.valueOf(shelter2.getShelterType()));
                status2.setText("Status: " + shelter2.getStatus());
                if (shelter2.getStatus().str.equals("OPEN")) {
                    status2.setStyle("-fx-background-color:#E0F2E9; -fx-background-radius: 15; -fx-padding:  5 10 5 10;");
                }
                else {
                    status2.setStyle("-fx-background-color:#FDE68A; -fx-background-radius: 15; -fx-padding:  5 10 5 10;");
                }
                address2.setText(shelter2.getAddress());
                excludedShelters.add(shelter2);
                if (shelter2.getShelterResources().contains(ShelterResources.PET_FRIENDLY)) {
                    petIcon2.setImage(new Image(getClass().getResourceAsStream("/com/relief_system/images/pet_icon.png")));
                }
            } else {
                type2.setText("No matching shelters found.");
                status2.setText("");
                address2.setText("");
            }
            Shelter shelter3 = app.closestMatchingShelters(numPeople, request, excludedShelters);
            if (shelter3 != null) {
                type3.setText(String.valueOf(shelter3.getShelterType()));
                status3.setText("Status: " + shelter3.getStatus());
                if (shelter3.getStatus().str.equals("OPEN")) {
                    status3.setStyle("-fx-background-color:#E0F2E9; -fx-background-radius: 15; -fx-padding:  5 10 5 10;");
                }
                else {
                    status3.setStyle("-fx-background-color:#FDE68A; -fx-background-radius: 15; -fx-padding:  5 10 5 10;");
                }
                address3.setText(shelter3.getAddress());
                if (shelter3.getShelterResources().contains(ShelterResources.PET_FRIENDLY)) {
                    petIcon3.setImage(new Image(getClass().getResourceAsStream("/com/relief_system/images/pet_icon.png")));
                }
            } else {
                type3.setText("No matching shelters found.");
                status3.setText("");
                address3.setText("");
            }
            loadMap(shelter1, shelter2, shelter3);
        } catch (IOException | InterruptedException e) {
            lbl_error.setText("Unable to find matching shelters. Please try again.");
        }
    }

    private Shelter shelter1;

    private Shelter shelter2;

    private Shelter shelter3;

    @FXML
    private Pane mapPane;

    @FXML 
    private StackPane windowContainer;

    @FXML
    private VBox designPane;
    
    @FXML 
    private TextField zipCodeField;

    @FXML 
    private Button searchShelters;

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

    @FXML 
    private Pane shelterBox1;

    @FXML 
    private Pane shelterBox2;

    @FXML 
    private Pane shelterBox3;

    @FXML
    private ImageView petIcon1;

    @FXML
    private ImageView petIcon2;

    @FXML
    private ImageView petIcon3;

    private void loadMap(Shelter shelter1, Shelter shelter2, Shelter shelter3) {
        try {
            FXMLLoader loader = new FXMLLoader(
                App.class.getResource("map_view.fxml")
            );
            Parent mapView = loader.load();
            MapController controller = loader.getController();
            ArrayList<Address> address_list = new ArrayList<Address>();
            if (shelter1 != null) {
                Address shelter_add1 = new Address(shelter1.getAddress(), shelter1.getCity(), shelter1.getState(), shelter1.getZipCode());
                address_list.add(shelter_add1);
            }
            if (shelter2 != null) {
                Address shelter_add2 = new Address(shelter2.getAddress(), shelter2.getCity(), shelter2.getState(), shelter2.getZipCode());
                address_list.add(shelter_add2);
            }
            if (shelter3 != null) {
                Address shelter_add3 = new Address(shelter3.getAddress(), shelter3.getCity(), shelter3.getState(), shelter3.getZipCode());
                address_list.add(shelter_add3);
            }
            Address[] addresses = new Address[address_list.size()];
            for (int i = 0; i < address_list.size(); ++i) {
                addresses[i] = address_list.get(i);
            }
            System.out.println(addresses.length);
            if (addresses.length > 0) {
                controller.showAddressesOnMap(addresses);
                mapPane.getChildren().setAll(mapView);
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onBtnClickedHome() throws IOException {
        App.setRoot("home");
    }
    
    @FXML
    private void onBtnClickedSignIn() throws IOException {
        App.setRoot("login");
    }

    @FXML
    private void onBtnClickedGetHelp() throws IOException {
        App.setRoot("makeRequest");
    }

    @FXML
    private void onBtnClickedGiveHelp() throws IOException {
        App.setRoot("volunteerDashboard");
    }
}
