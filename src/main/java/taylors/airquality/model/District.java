package taylors.airquality.model;

import taylors.airquality.util.Validator;
import java.util.List;
import java.util.Objects;

/** A city district, represented by one fixed coordinate and its parks. */
public final class District {
    private final String id;
    private final String name;
    private final double latitude;
    private final double longitude;
    private final List<Park> parks;

    /** Creates a district; the park list is copied and becomes read-only. */
    public District(String id, String name, double latitude, double longitude, List<Park> parks) {
        this.id = Validator.requireNonBlank(id, "district id");
        this.name = Validator.requireNonBlank(name, "district name");
        this.latitude = latitude;
        this.longitude = longitude;
        this.parks = List.copyOf(parks);
    }

    /** Unique district id. */
    public String getId() {
        return id;
    }

    /** Display name. */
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

    /** Parks located in this district (read-only). */
    public List<Park> getParks() {
        return parks;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof District district && id.equals(district.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return name;
    }
}
