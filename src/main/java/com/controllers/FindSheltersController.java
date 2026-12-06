package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import com.location.Address;
import com.model.HurricaneReliefApplication;
import com.model.ReliefRequest;
import com.model.Shelter;
import com.model.ShelterResources;
import com.model.User;
import com.relief_system.App;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.NumberBinding;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

/**
 * FindSheltersController shows the three closest shelters that match a relief request,
 * along with a map of their locations
 * @author Fantastic Four
 */
public class FindSheltersController implements Initializable {

    private static final double DESIGN_WIDTH = 800.0;
    private static final double DESIGN_HEIGHT = 600.0;
    private static final String PET_ICON = "/com/relief_system/images/pet_icon.png";
    private static final String OPEN_STYLE = "-fx-background-color: #E0F2E9;";
    private static final String LIMITED_STYLE = "-fx-background-color: #FDE68A;";

    @FXML
    private StackPane windowContainer;

    @FXML
    private Pane designPane;

    @FXML
    private Pane mapPane;

    @FXML
    private Label lbl_error;

    @FXML
    private Label type1;

    @FXML
    private Label type2;

    @FXML
    private Label type3;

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
    private ImageView petIcon1;

    @FXML
    private ImageView petIcon2;

    @FXML
    private ImageView petIcon3;

    /**
     * initialize scales the page and loads the closest matching shelters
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

        Label[] types = {type1, type2, type3};
        Label[] statuses = {status1, status2, status3};
        Label[] addresses = {address1, address2, address3};
        ImageView[] petIcons = {petIcon1, petIcon2, petIcon3};
        for (int i = 0; i < types.length; i++) {
            showNoShelter(types[i], statuses[i], addresses[i]);
        }

        ReliefRequest request = findRequestForCurrentUser();
        if (request == null) {
            lbl_error.setText("Submit or accept a relief request to see matching shelters.");
            return;
        }

        try {
            HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();
            int numPeople = app.getNumPeople(request);
            ArrayList<Shelter> foundShelters = new ArrayList<>();
            for (int i = 0; i < types.length; i++) {
                Shelter shelter = app.closestMatchingShelters(numPeople, request, foundShelters);
                if (shelter == null) {
                    break;
                }
                displayShelter(shelter, types[i], statuses[i], addresses[i], petIcons[i]);
                foundShelters.add(shelter);
            }
            loadMap(foundShelters);
        } catch (IOException | NumberFormatException e) {
            lbl_error.setText("Unable to find matching shelters. Please try again.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            lbl_error.setText("Unable to find matching shelters. Please try again.");
        }
    }

    /**
     * findRequestForCurrentUser gets the user's own request, or for a volunteer,
     * the request assigned to them
     * @return the relief request to match shelters against, or null if there is none
     */
    private ReliefRequest findRequestForCurrentUser() {
        HurricaneReliefApplication app = HurricaneReliefApplication.getInstance();
        User currentUser = app.getCurrentUser();
        if (currentUser == null) {
            return null;
        }
        ReliefRequest request = app.getReliefRequest(currentUser);
        if (request == null) {
            request = app.getAssignedRequest(currentUser);
        }
        return request;
    }

    /**
     * displayShelter fills one shelter card with the shelter's details
     * @param shelter the shelter to show
     * @param type label for the shelter type
     * @param status label for the shelter status
     * @param address label for the shelter address
     * @param petIcon icon shown when the shelter is pet friendly
     */
    private void displayShelter(Shelter shelter, Label type, Label status, Label address, ImageView petIcon) {
        type.setText(String.valueOf(shelter.getShelterType()));
        status.setText("Status: " + shelter.getStatus());
        status.setStyle(shelter.getStatus().str.equals("OPEN") ? OPEN_STYLE : LIMITED_STYLE);
        status.setVisible(true);
        address.setText(shelter.getAddress());
        if (shelter.getShelterResources().contains(ShelterResources.PET_FRIENDLY)) {
            petIcon.setImage(new Image(getClass().getResourceAsStream(PET_ICON)));
        }
    }

    /**
     * showNoShelter resets a shelter card to its empty state
     * @param type label for the shelter type
     * @param status label for the shelter status
     * @param address label for the shelter address
     */
    private void showNoShelter(Label type, Label status, Label address) {
        type.setText("No matching shelter found.");
        status.setText("");
        status.setVisible(false);
        address.setText("");
    }

    /**
     * loadMap shows the shelters on the map
     * @param shelters the shelters to show
     */
    private void loadMap(ArrayList<Shelter> shelters) {
        if (shelters.isEmpty()) {
            return;
        }
        Address[] addresses = new Address[shelters.size()];
        for (int i = 0; i < shelters.size(); i++) {
            Shelter shelter = shelters.get(i);
            addresses[i] = new Address(shelter.getAddress(), shelter.getCity(), shelter.getState(), shelter.getZipCode());
        }
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("map_view.fxml"));
            Parent mapView = loader.load();
            if (mapView instanceof Region) {
                ((Region) mapView).setPrefSize(mapPane.getPrefWidth(), mapPane.getPrefHeight());
            }
            MapController controller = loader.getController();
            controller.showAddressesOnMap(addresses);
            mapPane.getChildren().setAll(mapView);
        } catch (IOException e) {
            lbl_error.setText("The map could not be loaded.");
        }
    }
}
