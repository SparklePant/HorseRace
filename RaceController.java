// package application;

import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.control.Alert.AlertType;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class RaceController {
	
	private static final double TRACK_LENGTH = 800;

    private final ImageView[] horses;
    private final Thread[] horseThreads;
    private final Label timerLabel;

    private final Lock raceLock = new ReentrantLock();
    private volatile boolean raceOver = false;

    private long startTime;
    private AnimationTimer animationTimer;
    
    public RaceController(ImageView[] horses, Label timerLabel) {
    	this.horses = horses;
    	this.timerLabel = timerLabel;
    	this.horseThreads = new Thread[horses.length];
    }
    
    public void startRace() {
    	if (isRaceRunning()) return;

        raceOver = false;
        startTime = System.currentTimeMillis();
        startTimer();

        for (int i = 0; i < horses.length; i++) {
            Horse horseRunnable = new Horse(i, horses[i], this);
            horseThreads[i] = new Thread(horseRunnable, "Horse-" + (i + 1));
            horseThreads[i].start();
    }
}
    private void startTimer() {
    	animationTimer = new AnimationTimer() {
    		@Override
    		public void handle(long now) {
    			if (!raceOver) {
    				double elapsedSec = (System.currentTimeMillis() - startTime) / 1000.0;
    				timerLabel.setText(String.format("Time: %.2f s", elapsedSec));
    			}
    		}
    	};
    	animationTimer.start();
    }
    
    private void stopTimer() {
    	if (animationTimer != null) animationTimer.stop();
    }
    
    public void declareWinner(int horseIndex) {
        raceLock.lock();
        try {
            if (!raceOver) {
                raceOver = true;
                stopTimer();

                long elapsed = System.currentTimeMillis() - startTime;
                double seconds = elapsed / 1000.0;

                Platform.runLater(() -> {
                    Alert alert = new Alert(AlertType.INFORMATION);
                    alert.setTitle("Race Result");
                    alert.setHeaderText("🏆 Horse #" + (horseIndex + 1) + " wins!");
                    alert.setContentText(String.format("Winning time: %.2f seconds", seconds));
                    alert.showAndWait();
                });

                stopRace();
            }
        } finally {
            raceLock.unlock();
        }
    }
    
    public void stopRace() {
    	for (Thread t : horseThreads) {
    		if (t != null && t.isAlive()) t.interrupt();
    	}
    }
    
    public void resetRace() {
    	stopRace();
        stopTimer();
        raceOver = false;

        Platform.runLater(() -> {
            timerLabel.setText("Time: 0.00 s");
            for (ImageView horse : horses) {
                horse.setX(30); // reset to start line
            }
        });
    }
    
    private boolean isRaceRunning() {
    	for (Thread t : horseThreads) {
    		if (t != null && t.isAlive()) return true;
    	}
    	return false;
    }
    
    public double getTrackLength() {
    	return TRACK_LENGTH;
    }
}