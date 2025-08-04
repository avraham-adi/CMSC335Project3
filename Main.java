/*
 * Main.java
 * Adi Avraham
 * July 25th, 2025
 * This file launches the JavaFX application for the traffic simulation.
 */

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        GUIController gui = new GUIController();
        Scene scene = new Scene(gui.getRoot(), 900, 600);

        primaryStage.setTitle("Traffic Simulation");
        primaryStage.setScene(scene);
        primaryStage.show();

        gui.startSimulation();
    }

    public static void main(String[] args) {
        launch(args);
    }
}