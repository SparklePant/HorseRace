// package application;

import javafx.application.Platform;
import javafx.scene.image.ImageView;

public class Horse implements Runnable {
	
	private final int horseNumber;
	private final ImageView horseView;
	private final RaceController raceController;
	
	public Horse(int horseNumber, ImageView horseView, RaceController raceController) {
		this.horseNumber = horseNumber;
        this.horseView = horseView;
        this.raceController = raceController;
	}
	
	@Override
	public void run() {
		try {
			while (!Thread.currentThread().isInterrupted()) {
				Platform.runLater(() -> horseView.setX(horseView.getX() + Math.random() * 17));
				
				if (horseView.getX() + horseView.getFitWidth() >= raceController.getTrackLength()) {
					raceController.declareWinner(horseNumber);
					return;
				}
				
				Thread.sleep(50);
			}
		} catch (InterruptedException e) {
			
		}
	}
}
