package com.relief_system;
/**
 * JavaFX App
 * @author Fantastic Four
 */
import java.io.IOException;

import com.controllers.MapController;
import com.location.Address;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    /**
     * start method initializes the JavaFX application
     * @param stage primary stage for this application
     * @throws IOException if the FXML file cannot be loaded
     */
    @Override
    public void start(Stage stage) throws IOException {
        /**scene = new Scene(loadFXML("map_view"), 640, 480);
        stage.setScene(scene);
        stage.show();**/
        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("map_view.fxml")
        );

        Parent root = loader.load();
        MapController controller = loader.getController();
        Address userAddress = new Address(
                "1 Vendue Range",
                "Charleston",
                "SC",
                "29401"
        );

        Address[] addresses = {
                new Address(
                        "1 Vendue Range",
                        "Charleston",
                        "SC",
                        "29401"
                ),

                new Address(
                        "2950 Carner Avenue",
                        "North Charleston",
                        "SC",
                        "29405"
                ),

                new Address(
                        "3841 Leeds Avenue",
                        "North Charleston",
                        "SC",
                        "29405"
                ),

                new Address(
                        "3625 Ashley Phosphate Road",
                        "North Charleston",
                        "SC",
                        "29418"
                )
        };

        Scene scene = new Scene(root, 900, 650);

        stage.setScene(scene);
        stage.show();
        //controller.showAddressOnMap(userAddress);
        controller.showAddressesOnMap(addresses);
    }
    /**
     * setRoot method sets the root of the scene to the specified FXML file
     * @param fxml name of the FXML file (without extension)
     * @throws IOException if the FXML file cannot be loaded
     */
    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }
    /**
     * loadFXML method loads the specified FXML file and returns the root node
     * @param fxml name of the FXML file (without extension)
     * @return root node of the loaded FXML file
     * @throws IOException if the FXML file cannot be loaded
     */
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }
    /**
     * main method launches the JavaFX application
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch();
    }

}