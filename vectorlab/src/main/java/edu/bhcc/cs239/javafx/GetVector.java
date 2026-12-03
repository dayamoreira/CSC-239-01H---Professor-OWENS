
/*
 * Extra Credit:
 *
 * The program throws an java.lang.IllegalArgumentException because it tries to add the same Line object to the Pane more than once.
 * This happens when a new vector is started before the previous line has been removed.
 * One possible fix is to check whether the Line is already in the Pane before adding it:
 *
 * if (!middlePane.getChildren().contains(mouseDragLine)) {
 *     middlePane.getChildren().add(mouseDragLine);
 * }
 * */

package edu.bhcc.cs239;

import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class GetVector extends Application {

  private Pane topPane, middlePane, bottomPane;
  private Text bottomText = new Text(0.0, 0.0, ""); // this will display the vector

  // Create a vector, draw it, and print its information in the bottom pane
  private void makeVector(Point2D start, Point2D end) {

    Point2D vector = end.subtract(start);
    double angleRadians = Math.atan2(end.getY() - start.getY(), end.getX() - start.getX());

    // Convert to degrees and normalize to a 0-360 range
    double angleDegrees = Math.toDegrees(angleRadians);
    if (angleDegrees < 0) {
      angleDegrees += 360;
    }

    this.bottomText.setText(String.format("(%3.0f, %3.0f) - %3.1f @ %3.0f DEG", start.getX(), start.getY(),
        vector.magnitude(), angleDegrees));

  }

  @Override // Override the start method in the Application class
  public void start(Stage primaryStage) {
    // Create a pane to hold the display
    BorderPane pane = new BorderPane();
    // Top pane will be title; midddle pane will be the action; bottom pane will
    // display some data. Left and right are unused right now
    topPane = new Pane();
    middlePane = new Pane();
    bottomPane = new Pane();

    pane.setTop(topPane);
    pane.setCenter(middlePane);
    pane.setBottom(bottomPane);

    Text titleText = new Text(0.0, 0.0, "This is the title");

    topPane.getChildren().add(titleText);
    bottomPane.getChildren().add(bottomText);

    Line mouseDragLine = new Line();
   
    mouseDragLine.setStrokeWidth(2);

    middlePane.setOnMousePressed(event -> {
      // Store initial mouse coordinates relative to the pane
     
      middlePane.setUserData(new Point2D(event.getX(), event.getY()));
      mouseDragLine.setStroke(Color.RED);
      mouseDragLine.setStartX(event.getX());
      mouseDragLine.setStartY(event.getY());
      // Set the end point to the start point initially
      mouseDragLine.setEndX(event.getX());
      mouseDragLine.setEndY(event.getY());
      // Add the line to the pane only when the drag begins
      middlePane.getChildren().add(mouseDragLine);
    });

    middlePane.setOnMouseDragged(event -> {
      mouseDragLine.setEndX(event.getX());
      mouseDragLine.setEndY(event.getY());
      Point2D dragStart = (Point2D) middlePane.getUserData();
      Point2D dragEnd = new Point2D(event.getX(), event.getY());
      this.makeVector(dragStart, dragEnd);
    });

middlePane.setOnMouseExited(event -> {
    mouseDragLine.setStroke(Color.GREEN);
});

middlePane.setOnMouseEntered(event -> {
    mouseDragLine.setStroke(Color.RED);
});

    /*
     * When the mouse is released, change the line color to black, pause 1
     * second, and then get rid of the line
     */
    middlePane.setOnMouseReleased(event -> {
      mouseDragLine.setStroke(Color.BLACK);
      PauseTransition pause = new PauseTransition(Duration.seconds(1.0));
      // Notice that we're setting up a handler for a new event here, the
      // onFinished event of the pause
      pause.setOnFinished(event2 -> {
        // Code to execute after the pause
        middlePane.getChildren().remove(mouseDragLine);
      });
      pause.play();

    });


  

    // Create a scene and place it in the stage
    Scene scene = new Scene(pane, 400, 400);
    primaryStage.setTitle("Vectors"); // Set the stage title
    primaryStage.setScene(scene); // Place the scene in the stage
    primaryStage.show(); // Display the stage
  }

  public static void main(String[] args) {
    launch(args);
  }

}

