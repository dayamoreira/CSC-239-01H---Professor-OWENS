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
    public void start(Stage stage) {

        BorderPane mainPane = new BorderPane();
        MapDisplayPane map = new MapDisplayPane();

        mainPane.setCenter(map);

        loadCities();
        map.displayCities(City.AllCities);

        Scene scene = new Scene(mainPane, 800, 500);

        stage.setTitle("System Map");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}