package edu.taylors.airquality.model;

import java.time.Instant;
import java.util.Objects;

/** One air-quality measurement for a district. */
public record Reading(District district, int aqi, double pm25, double pm10, Instant timestamp) {
    public Reading {
        Objects.requireNonNull(district, "district");
        Objects.requireNonNull(timestamp, "timestamp");
    }

    /** The health category of this reading's AQI value. */
    public AirQualityLevel level() {
        return AirQualityLevel.fromAqi(aqi);
    }
}
