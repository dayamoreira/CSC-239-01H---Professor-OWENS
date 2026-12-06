package FinalProject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Collection;

public class City {

    private final String name;
    private final String code;
    private final double latitude;
    private final double longitude;

    public static ArrayList<City> AllCities = new ArrayList<>();

    private static Map<String, City> CitiesByCode = new HashMap<>();

    private Collection<Segment> segments = new ArrayList<>();

    public City(String name, String code, double latitude, double longitude) {
        this.name = name;
        this.code = code;
        this.latitude = latitude;
        this.longitude = longitude;

        AllCities.add(this);
        CitiesByCode.put(code, this);
    }

    public static City byID(String id) {
        return CitiesByCode.get(id);
    }

    public static ArrayList<City> getAllCities() {
        return AllCities;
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

    public Collection<Segment> getSegments() {
        return segments;
    }
}