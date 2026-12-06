package FinalProject;

import java.util.ArrayList;

public class Route {

    private ArrayList<Segment> segments;

    public Route() {
        segments = new ArrayList<>();
    }

    public void addSegment(Segment s) {
        segments.add(s);
    }

    public City getOrigin() {
        if (segments.isEmpty()) {
            return null;
        }

        return segments.get(0).getOrigin();
    }

    public City getDestination() {
        if (segments.isEmpty()) {
            return null;
        }

        return segments.get(segments.size() - 1).getDestination();
    }

    public double getLength() {
        double total = 0;

        for (Segment s : segments) {
            total += s.getLength();
        }

        return total;
    }

    public Route extend(Segment s) {
        Route newRoute = new Route();

        newRoute.segments.addAll(this.segments);
        newRoute.addSegment(s);

        return newRoute;
    }
}