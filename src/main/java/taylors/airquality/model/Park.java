package taylors.airquality.model;

import taylors.airquality.util.GeoUtils;
import taylors.airquality.util.Validator;
import java.util.List;

/** A green space that can be recommended for outdoor activity. */
public final class Park {
    private final String name;
    private final double latitude;
    private final double longitude;
    private final List<String> facilities;

    /** Creates a park at a fixed coordinate; the facilities list is copied and becomes read-only. */
    public Park(String name, double latitude, double longitude, List<String> facilities) {
        this.name = Validator.requireNonBlank(name, "park name");
        this.latitude = latitude;
        this.longitude = longitude;
        this.facilities = List.copyOf(facilities);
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

    /** Facilities offered, such as a playground or a trail (read-only). */
    public List<String> getFacilities() {
        return facilities;
    }

    /** Distance in kilometres from the given coordinate to this park. */
    public double distanceTo(double lat, double lon) {
        return GeoUtils.haversineKm(lat, lon, latitude, longitude);
    }
}
