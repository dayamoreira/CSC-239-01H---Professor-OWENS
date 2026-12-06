package FinalProject;

import java.util.HashMap;
import java.util.Map;

public class Segment {

    private static Map<Integer, Segment> segmentsByID = new HashMap<>();

    private final City origin;
    private final City destination;
    private final double length;
    private final int id;

    public Segment(City origin, City destination) {
        this.origin = origin;
        this.destination = destination;
        this.id = segmentsByID.size();

        this.length = Haversine.milesBetween(
            origin.getLatitude(),
            origin.getLongitude(),
            destination.getLatitude(),
            destination.getLongitude()
        );

        segmentsByID.put(id, this);
        origin.getSegments().add(this);
    }

    public Segment(String originCode, String destinationCode) {
        this(City.byID(originCode), City.byID(destinationCode));
    }

    public static Segment byID(int id) {
        return segmentsByID.get(id);
    }

    public int getID() {
        return id;
    }

    public City getOrigin() {
        return origin;
    }

    public City getDestination() {
        return destination;
    }

    public double getLength() {
        return length;
    }
}