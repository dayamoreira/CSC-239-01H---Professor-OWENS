package FinalProject;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class RouteMapDisplay extends Application {

    public void loadCities() {
        try (Scanner input = new Scanner(
                new File("FinalProject/airports.txt"))) {

            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] data = line.split(",");

                String name = data[0];
                String code = data[1];
                double latitude = Double.parseDouble(data[2]);
                double longitude = Double.parseDouble(data[3]);

                new City(name, code, latitude, longitude);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Airport file not found.");
        }
    }

    @Override
    public void start(Stage primaryStage) {

        BorderPane mainPane = new BorderPane();
        MapDisplayPane map = new MapDisplayPane();

        mainPane.setCenter(map);

        loadCities();
        map.displayCities(City.getAllCities());

        Segment s1 = new Segment("BOS", "ORD");
        Segment s2 = new Segment("ORD", "DEN");
        Segment s3 = new Segment("DEN", "LAX");

        map.displaySegment(s1);
        map.displaySegment(s2);
        map.displaySegment(s3);

        Route route = new Route();

        route.addSegment(s1);
        route.addSegment(s2);

        Route extendedRoute = route.extend(s3);

        System.out.println("Original Route:");
        System.out.println("Origin: " + route.getOrigin().getCode());
        System.out.println("Destination: " + route.getDestination().getCode());
        System.out.println("Length: " + route.getLength() + " miles");

        System.out.println();

        System.out.println("Extended Route:");
        System.out.println("Origin: " + extendedRoute.getOrigin().getCode());
        System.out.println("Destination: " + extendedRoute.getDestination().getCode());
        System.out.println("Length: " + extendedRoute.getLength() + " miles");

        Scene scene = new Scene(mainPane, 800, 500);

        primaryStage.setTitle("System Map");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}