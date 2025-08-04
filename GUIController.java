/*
 * GUIController.java
 * Adi Avraham
 * July 25th, 2025
 * This file manages the GUI for the traffic simulation,
 * including controls for starting, stopping, pausing, and resuming the simulation,
 * as well as adding cars and traffic lights.
 */

import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.scene.text.Text;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class GUIController {
    private BorderPane root;
    private Text clockText = new Text("Time: 0");
    private VBox trafficLightDisplay = new VBox(15);
    private VBox carDisplay = new VBox(15);
    private SimulationController controller;

    public GUIController() {
        controller = new SimulationController(clockText, trafficLightDisplay, carDisplay);

        // Layout setup
        root = new BorderPane();
        root.setTop(clockText);
        BorderPane.setAlignment(clockText, Pos.CENTER);
        BorderPane.setMargin(clockText, new Insets(20));

        // Simulation display setup
        HBox center = new HBox(30, trafficLightDisplay, carDisplay);
        center.setAlignment(Pos.TOP_LEFT);
        root.setCenter(center);
        center.setStyle(
                "-fx-border-color: black;" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 5;" +
                        "-fx-padding: 15;" +
                        "-fx-background-color: #bfbfbfff;");
        BorderPane.setMargin(center, new Insets(20));

        // Controls setup
        VBox controls = new VBox(10);
        controls.setAlignment(Pos.TOP_LEFT);
        controls.setStyle(
                "-fx-border-color: black;" +
                        "-fx-border-width: 2;" +
                        "-fx-border-insets: 0;" +
                        "-fx-border-radius: 5;" +
                        "-fx-padding: 15;" +
                        "-fx-background-color: #bfbfbfff;");
        BorderPane.setMargin(controls, new Insets(20));

        HBox addCarBox = new HBox(10);
        Button startBtn = new Button("Start");
        Button stopBtn = new Button("Stop");
        Button pauseBtn = new Button("Pause");
        Button resumeBtn = new Button("Resume");
        Button addCar = new Button("Add Car");
        TextField carSpeedField = new TextField();
        carSpeedField.setPromptText("Speed (kmh)");
        TextField carPositionField = new TextField();
        carPositionField.setPromptText("Start Position (m)");
        Button addLight = new Button("Add Light");
        Button exitBtn = new Button("Exit");

        // Button actions
        startBtn.setOnAction(e -> {
            controller.stopSimulation();
            trafficLightDisplay.getChildren().clear();
            carDisplay.getChildren().clear();
            controller = new SimulationController(clockText, trafficLightDisplay, carDisplay);
            controller.startSimulation();
        });
        pauseBtn.setOnAction(e -> controller.pauseSimulation());
        stopBtn.setOnAction(e -> controller.stopSimulation());
        resumeBtn.setOnAction(e -> controller.resumeSimulation());
        exitBtn.setOnAction(e -> System.exit(0));
        addCar.setOnAction(e -> {
            try {
                Double.parseDouble(carSpeedField.getText());
                Double.parseDouble(carPositionField.getText());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Please enter valid numbers.");
                return;
            }
            // Validate speed and position
            double speed = Double.parseDouble(carSpeedField.getText());
            if (speed <= 0) {
                System.out.println("Speed must be greater than 0");
                return;
            }
            speed = speed * (5.0 / 18.0); // Convert km/h to m/s
            double position = Double.parseDouble(carPositionField.getText());
            if (position < 0) {
                System.out.println("Position must be 0 or greater");
                return;
            }
            carSpeedField.clear();
            carPositionField.clear();
            if (controller.getCars().size() >= 3) {
                System.out.println("Maximum of 3 cars reached");
                return;
            }
            CarService newCar = new CarService(controller.getCars().size(), carDisplay, controller.getTrafficLights(),
                    speed, position);
            controller.addCar(newCar);
            new Thread(newCar).start();
        });

        addLight.setOnAction(e -> {
            TrafficLightService newLight = new TrafficLightService(controller.getTrafficLights().size(),
                    trafficLightDisplay);
            controller.addTrafficLight(newLight);
            new Thread(newLight).start();
        });

        controls.getChildren().addAll(pauseBtn, resumeBtn, startBtn, stopBtn, addLight, addCarBox, exitBtn);
        addCarBox.getChildren().addAll(addCar, carSpeedField, carPositionField);
        root.setLeft(controls);
    }

    public Pane getRoot() {
        return root;
    }

    public void startSimulation() {
        controller.startSimulation();
    }
}