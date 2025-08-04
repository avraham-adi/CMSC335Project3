/*
 * SimulationController.java
 * Adi Avraham
 * July 25th, 2025
 * This file controls the simulation of the traffic system, managing the clock,
 * traffic lights, and cars.
 */

import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import java.util.ArrayList;
import java.util.List;

public class SimulationController {
    private ClockService clockService;
    private List<TrafficLightService> trafficLights = new ArrayList<>();
    private List<CarService> cars = new ArrayList<>();

    private Text clockText;
    private VBox trafficLightDisplay;
    private VBox carDisplay;

    public SimulationController(Text clockText, VBox trafficLightDisplay, VBox carDisplay) {
        this.clockText = clockText;
        this.trafficLightDisplay = trafficLightDisplay;
        this.carDisplay = carDisplay;
    }

    public void startSimulation() {
        if (clockService == null) {
            clockService = new ClockService(clockText);
            new Thread(clockService).start();

            // Add 3 traffic lights
            for (int i = 0; i < 3; i++) {
                TrafficLightService tls = new TrafficLightService(i, trafficLightDisplay);
                trafficLights.add(tls);
                new Thread(tls).start();
            }

            // Add 1 car
            for (int i = 0; i < 1; i++) {
                double speed = 25; // meters/second
                double position = 0; // Start position
                CarService car = new CarService(i, carDisplay, trafficLights, speed, position);
                cars.add(car);
                new Thread(car).start();
            }
        }
    }

    public void pauseSimulation() {
        clockService.pause();
        trafficLights.forEach(TrafficLightService::pause);
        cars.forEach(CarService::pause);
    }

    public void resumeSimulation() {
        clockService.resume();
        trafficLights.forEach(TrafficLightService::resume);
        cars.forEach(CarService::resume);
    }

    public void stopSimulation() {
        clockService.stop();
        trafficLights.forEach(TrafficLightService::stop);
        cars.forEach(CarService::stop);
    }

    public void addCar(CarService car) {
        cars.add(car);
    }

    public List<CarService> getCars() {
        return cars;
    }

    public void addTrafficLight(TrafficLightService trafficLight) {
        trafficLights.add(trafficLight);
    }

    public List<TrafficLightService> getTrafficLights() {
        return trafficLights;
    }
}