package taylors.airquality.model;

import taylors.airquality.util.GeoUtils;
import taylors.airquality.util.Validator;

/** A green space that can be recommended for outdoor activity. */
public final class Park {
    private final String name;
    private final double latitude;
    private final double longitude;

    /** Creates a park at a fixed coordinate. */
    public Park(String name, double latitude, double longitude) {
        this.name = Validator.requireNonBlank(name, "park name");
        this.latitude = latitude;
        this.longitude = longitude;
    }

    /** Park name. */
    public String getName() {
        return name;
    }

    /** Latitude in degrees. */
    public double getLatitude() {
        return latitude;
    }

    /** Longitude in degrees. */
    public double getLongitude() {
        return longitude;
    }

    /** Distance in kilometres from the given coordinate to this park. */
    public double distanceTo(double lat, double lon) {
        return GeoUtils.haversineKm(lat, lon, latitude, longitude);
    }
}
