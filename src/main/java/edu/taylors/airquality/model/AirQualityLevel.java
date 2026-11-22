package edu.taylors.airquality.model;

import edu.taylors.airquality.util.Constants;

/** Health category derived from the US AQI scale, ordered from best to worst. */
public enum AirQualityLevel {
    GOOD, MODERATE, UNHEALTHY_FOR_SENSITIVE, UNHEALTHY, VERY_UNHEALTHY, HAZARDOUS;

    /** Maps a non-negative US AQI value to its category. */
    public static AirQualityLevel fromAqi(int aqi) {
        if (aqi < 0) throw new IllegalArgumentException("AQI cannot be negative: " + aqi);
        if (aqi <= Constants.AQI_GOOD_MAX) return GOOD;
        if (aqi <= Constants.AQI_MODERATE_MAX) return MODERATE;
        if (aqi <= Constants.AQI_SENSITIVE_MAX) return UNHEALTHY_FOR_SENSITIVE;
        if (aqi <= Constants.AQI_UNHEALTHY_MAX) return UNHEALTHY;
        if (aqi <= Constants.AQI_VERY_UNHEALTHY_MAX) return VERY_UNHEALTHY;
        return HAZARDOUS;
    }

    /** True when this level is the same as or worse than the other level. */
    public boolean isAtLeast(AirQualityLevel other) {
        return compareTo(other) >= 0;
    }
}
