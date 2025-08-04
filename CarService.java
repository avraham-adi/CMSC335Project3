/*
 * CarService.java
 * Adi Avraham
 * July 25th, 2025
 * This file controls the behavior of a car in the simulation.
 */

import javafx.application.Platform;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import java.util.List;

public class CarService implements Runnable {
    private final int id;
    private double speed = 25; // meters/second
    private double position = 0;
    private final Text status;
    private final List<TrafficLightService> lights;

    private volatile boolean running = true;
    private volatile boolean paused = false;

    public CarService(int id, VBox display, List<TrafficLightService> lights, double speed, double position) {
        this.id = id;
        this.lights = lights;
        this.speed = speed;
        this.position = position;
        this.status = new Text("Car " + id + ": X = 0 m | Speed = " + (speed * 18 / 5) + " kmh");
        Platform.runLater(() -> display.getChildren().add(status));
    }

    @Override
    public void run() {
        while (running) {
            if (!paused) {
                // Check if next tick would pass the red light, if so stop
                for (TrafficLightService light : lights) {
                    double lightPos = 1000.0 * (light.getId() + 1);
                    double nextPos = position + speed;

                    if (position < lightPos && nextPos >= lightPos &&
                            light.getState() == TrafficLightService.TrafficLightState.RED) {

                        Platform.runLater(
                                () -> status.setText("Car " + id + " stopped at light " + light.getId()));

                        while (light.getState() == TrafficLightService.TrafficLightState.RED && running && !paused) {
                            sleep(100);
                        }
                    }
                }

                position += speed; // move per second, converts from kmh to m/s
                double currentPos = position;

                Platform.runLater(() -> status.setText(
                        "Car " + id + ": X = " + (int) currentPos + " m | Speed = " + (int) (speed * 18 / 5) + " kmh"));
            }

            sleep(1000);
        }
    }

    private void sleep(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException ignored) {
        }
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

    public Text getStatus() {
        return status;
    }
}