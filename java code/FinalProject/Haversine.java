package FinalProject;

public class Haversine {
    private static final double R = 3959;

    public static double milesBetween(double lat1, double lon1, double lat2, double lon2) {
        double dLat = deg2rad(lat2-lat1);
        double dLon = deg2rad(lon2-lon1);
        double a =
            Math.sin(dLat/2) * Math.sin(dLat/2) +
            Math.cos(deg2rad(lat1)) * Math.cos(deg2rad(lat2)) *
            Math.sin(dLon/2) * Math.sin(dLon/2);

        var c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        var d = R * c;
        return Math.round(d);
    }

    public static double deg2rad(double deg) {
        return deg * (Math.PI/180.0);
    }
}