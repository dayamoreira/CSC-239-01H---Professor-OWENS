package FinalProject;

import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import javafx.scene.control.Label;
import java.util.Collection;

public class MapDisplayPane extends Pane {

    private double maxWest = -180;
    private double maxEast = 180;
    private double maxNorth = 90;
    private double maxSouth = -90;
    private double scaleX = 0;
    private double scaleY = 0;
    private double marginX = 50;
    private double marginY = 50;

    public void updateScale() {
        scaleX = (getWidth() - 2 * marginX) / (maxEast - maxWest);
        scaleY = (getHeight() - 2 * marginY) / (maxNorth - maxSouth);
    }

    public void displayCity(City city) {

        Circle dot = new Circle(8, Color.BLUE);
        Label label = new Label(city.getCode());

        dot.layoutXProperty().bind(
            widthProperty().subtract(2 * marginX)
            .multiply((city.getLongitude() - maxWest)
            / (maxEast - maxWest))
            .add(marginX)
        );

        dot.layoutYProperty().bind(
            heightProperty().subtract(2 * marginY)
            .multiply((maxNorth - city.getLatitude())
            / (maxNorth - maxSouth))
            .add(marginY)
        );

        label.layoutXProperty().bind(
            dot.layoutXProperty().add(10)
        );

        label.layoutYProperty().bind(
            dot.layoutYProperty().add(10)
        );

        getChildren().addAll(dot, label);
    }

    public void displayCities(Collection<City> cities) {

        maxWest = 180;
        maxEast = -180;
        maxNorth = -90;
        maxSouth = 90;

        for (City city : cities) {
            maxWest = Math.min(maxWest, city.getLongitude());
            maxEast = Math.max(maxEast, city.getLongitude());
            maxNorth = Math.max(maxNorth, city.getLatitude());
            maxSouth = Math.min(maxSouth, city.getLatitude());
        }

        updateScale();

        for (City city : cities) {
            displayCity(city);
        }
    }
}
