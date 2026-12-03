package edu.bhcc.cs239.Ball;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

public class BounceBallControl extends Application {

  private static final double WIDTH = 300;
  private static final double HEIGHT = 300;
  @Override // Override the start method in the Application class
  public void start(Stage primaryStage) {

    BallPane ballPane = new BallPane(); // Create a ball pane

    // Pause and resume animation
    ballPane.setOnMousePressed(e -> ballPane.pause());
    ballPane.setOnMouseReleased(e -> ballPane.play());


    // Create a pane with spaces for the animation and for the controls
    BorderPane mainPane = new BorderPane();
    HBox bottomPane = new HBox();

    mainPane.setCenter(ballPane);
    mainPane.setBottom(bottomPane);

    Slider bouncinessSlider = new Slider(0.5, 1.5, 1.0);

    bottomPane.getChildren().add(bouncinessSlider);

    ballPane.bouncinessProperty().bind(
      bouncinessSlider.valueProperty()
);

    // Create a scene and place it in the stage
    Scene scene = new Scene(mainPane, WIDTH, HEIGHT);
    primaryStage.setTitle("BounceBallControl"); // Set the stage title
    primaryStage.setScene(scene); // Place the scene in the stage
    primaryStage.show(); // Display the stage
    
    // Must request focus after the primary stage is displayed
    ballPane.requestFocus();
  }

  /**
   * The main method is only needed for IDEs with limited
   * JavaFX support. It is not needed for running from the command line.
   */
  public static void main(String[] args) {
    launch(args);
  }
}