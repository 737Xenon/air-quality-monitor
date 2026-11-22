package edu.taylors.airquality.util;

/** Geographic helper methods. */
public final class GeoUtils {
    private GeoUtils() {
    }

    /** Great-circle distance in kilometres between two coordinates (Haversine formula). */
    public static double haversineKm(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.pow(Math.sin(dLat / 2), 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.pow(Math.sin(dLon / 2), 2);
        return 2 * Constants.EARTH_RADIUS_KM * Math.asin(Math.sqrt(a));
    }
}
