// package application;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class HorseRaceFX extends Application {

    /** Visual settings */
    private static final int HORSE_COUNT = 6;
    private static final double START_X = 30;
    private static final double START_Y = 50;
    private static final double HORSE_SPACING = 70;

    private ImageView[] horses;
    private Label timerLabel;
    private RaceController controller;

    @Override
    public void start(Stage stage) {
        Pane racePane = new Pane();
        racePane.setPrefSize(900, 600);
        
     // --- Finish Line ---
        javafx.scene.shape.Rectangle finishLine = new javafx.scene.shape.Rectangle();
        finishLine.setX(820);     // x-position near right edge of window
        finishLine.setY(30);      // starting y-position
        finishLine.setWidth(5);   // thin line
        finishLine.setHeight(400); // tall enough for all horses
        finishLine.setStyle("-fx-fill: black; -fx-stroke: white; -fx-stroke-width: 1;");
        racePane.getChildren().add(finishLine);

        // Timer Display
        timerLabel = new Label("Time: 0.00 s");
        timerLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        timerLabel.setLayoutX(700);
        timerLabel.setLayoutY(20);

        // Horse Images
        horses = new ImageView[HORSE_COUNT];
        for (int i = 0; i < HORSE_COUNT; i++) {
            String fileName = String.format("myhorse%d.png", i + 1);
            Image horseImage = new Image(getClass().getResourceAsStream(fileName));
            ImageView horseView = new ImageView(horseImage);
            horseView.setFitWidth(80);
            horseView.setFitHeight(50);
            horseView.setX(START_X);
            horseView.setY(START_Y + i * HORSE_SPACING);
            horses[i] = horseView;
            racePane.getChildren().add(horseView);
            
            addGallopAnimation(horseView);
        }

        // Buttons
        Button runBtn = new Button("Run");
        Button resetBtn = new Button("Reset");
        Button quitBtn = new Button("Quit");

        runBtn.setLayoutX(100);
        resetBtn.setLayoutX(180);
        quitBtn.setLayoutX(260);
        runBtn.setLayoutY(520);
        resetBtn.setLayoutY(520);
        quitBtn.setLayoutY(520);

        racePane.getChildren().addAll(runBtn, resetBtn, quitBtn, timerLabel);

        // Controller Initialization
        controller = new RaceController(horses, timerLabel);

        // Button Event Handlers
        runBtn.setOnAction(e -> controller.startRace());
        resetBtn.setOnAction(e -> controller.resetRace());
        quitBtn.setOnAction(e -> Platform.exit());

        stage.setScene(new Scene(racePane));
        stage.setTitle("Horse Race!");
        stage.show();
        
        
    }
    
    private void addGallopAnimation(ImageView horseView) {
        javafx.animation.TranslateTransition bounce = new javafx.animation.TranslateTransition(
                javafx.util.Duration.millis(300), horseView);
        bounce.setByY(5);     // move down slightly
        bounce.setAutoReverse(true);
        bounce.setCycleCount(javafx.animation.Animation.INDEFINITE);
        bounce.play();
    }

    public static void main(String[] args) {
        launch(args);
    }
}