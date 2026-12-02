package taylors.airquality.model;

import java.time.LocalDateTime;
import java.util.Objects;

/** One air-quality measurement for a district. */
public final class AirQualityReading {
    private final District district;
    private final double pm25;
    private final double pm10;
    private final int aqi;
    private final LocalDateTime timestamp;

    /** Creates a reading; district and timestamp are required. */
    public AirQualityReading(District district, double pm25, double pm10, int aqi, LocalDateTime timestamp) {
        this.district = Objects.requireNonNull(district, "district");
        this.pm25 = pm25;
        this.pm10 = pm10;
        this.aqi = aqi;
        this.timestamp = Objects.requireNonNull(timestamp, "timestamp");
    }

    /** District the reading belongs to. */
    public District getDistrict() {
        return district;
    }

    /** PM2.5 concentration. */
    public double getPm25() {
        return pm25;
    }

    /** PM10 concentration. */
    public double getPm10() {
        return pm10;
    }

    /** US AQI value. */
    public int getAqi() {
        return aqi;
    }

    /** Health category of the AQI value. */
    public AqiCategory getCategory() {
        return AqiCategory.fromValue(aqi);
    }

    /** Time the measurement refers to. */
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
