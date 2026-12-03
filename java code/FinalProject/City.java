package FinalProject;

import java.util.ArrayList;

public class City {

    private final String name;
    private final String code;
    private final double latitude;
    private final double longitude;

    public static ArrayList<City> AllCities = new ArrayList<>();

    public City(String name, String code, double latitude, double longitude) {
        this.name = name;
        this.code = code;
        this.latitude = latitude;
        this.longitude = longitude;

        AllCities.add(this);
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }
}