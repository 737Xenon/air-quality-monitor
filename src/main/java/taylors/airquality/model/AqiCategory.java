package taylors.airquality.model;

import taylors.airquality.util.Constants;

/** Health category derived from the US AQI scale, ordered from best to worst. */
public enum AqiCategory {
    GOOD(Constants.AQI_GOOD_MAX),
    MODERATE(Constants.AQI_MODERATE_MAX),
    UNHEALTHY_FOR_SENSITIVE(Constants.AQI_SENSITIVE_MAX),
    UNHEALTHY(Constants.AQI_UNHEALTHY_MAX),
    VERY_UNHEALTHY(Constants.AQI_VERY_UNHEALTHY_MAX),
    HAZARDOUS(Integer.MAX_VALUE);

    private final int upperBound;

    AqiCategory(int upperBound) {
        this.upperBound = upperBound;
    }

    /** Highest AQI value that still belongs to this category. */
    public int getUpperBound() {
        return upperBound;
    }

    /** Maps a non-negative AQI value to its category. */
    public static AqiCategory fromValue(int aqi) {
        if (aqi < 0) throw new IllegalArgumentException("AQI cannot be negative: " + aqi);
        for (AqiCategory category : values()) {
            if (aqi <= category.upperBound) return category;
        }
        return HAZARDOUS;
    }

    /** True when this category is the same as or worse than the other. */
    public boolean isAtLeast(AqiCategory other) {
        return compareTo(other) >= 0;
    }
}
