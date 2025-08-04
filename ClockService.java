/*
 * ClockService.java
 * Adi Avraham
 * July 25th, 2025
 * This file controls the clock for the traffic simulation.
 */

import javafx.application.Platform;
import javafx.scene.text.Text;

public class ClockService implements Runnable {
    private Text clockText;
    private boolean running = true;
    private boolean paused = false;
    private int seconds = 0;

    public ClockService(Text clockText) {
        this.clockText = clockText;
    }

    @Override
    public void run() {
        while (running) {
            if (!paused) {
                int finalSeconds = seconds;
                Platform.runLater(() -> clockText.setText("Time: " + finalSeconds + "s"));
                seconds++;
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException ignored) {
            }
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
}