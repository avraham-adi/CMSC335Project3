/*
 * TrafficLightService.java
 * Adi Avraham
 * July 25th, 2025
 * This file controls the behavior of a traffic light in the simulation.
 */

import javafx.application.Platform;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;

public class TrafficLightService implements Runnable {
    private final int id;
    private volatile boolean running = true;
    private volatile boolean paused = false;

    private final Circle light;
    private final Text label;
    private TrafficLightState state = TrafficLightState.RED;

    public enum TrafficLightState {
        RED, GREEN, YELLOW
    }

    public TrafficLightService(int id, VBox container) {
        this.id = id;
        this.label = new Text("Intersection " + (id + 1));
        this.light = new Circle(20, Color.RED);
        Platform.runLater(() -> container.getChildren().addAll(label, light));
    }

    public TrafficLightState getState() {
        return state;
    }

    @Override
    public void run() {
        while (running) {
            if (!paused) {
                switchState();
                updateColor();
            }

            try {
                Thread.sleep(getDurationForState());
            } catch (InterruptedException ignored) {
            }
        }
    }

    private void switchState() {
        switch (state) {
            case RED -> state = TrafficLightState.GREEN;
            case GREEN -> state = TrafficLightState.YELLOW;
            case YELLOW -> state = TrafficLightState.RED;
        }
    }

    private void updateColor() {
        Color color = switch (state) {
            case RED -> Color.RED;
            case GREEN -> Color.GREEN;
            case YELLOW -> Color.YELLOW;
        };

        Platform.runLater(() -> light.setFill(color));
    }

    private int getDurationForState() {
        return switch (state) {
            case RED -> 12000; // 12 seconds
            case GREEN -> 6000; // 6 seconds
            case YELLOW -> 2000; // 2 seconds
        };
    }

    protected int getId() {
        return id;
    }

    public void pause() {
        paused = true;
    }

    public void resume() {
        paused = false;
    }

    public void stop() {
        running = false;
    }

    public Text getLabel() {
        return label;
    }
}