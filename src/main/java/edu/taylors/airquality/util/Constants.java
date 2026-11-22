package edu.taylors.airquality.util;

/** Named constants shared across the application. */
public final class Constants {
    public static final int AQI_GOOD_MAX = 50;
    public static final int AQI_MODERATE_MAX = 100;
    public static final int AQI_SENSITIVE_MAX = 150;
    public static final int AQI_UNHEALTHY_MAX = 200;
    public static final int AQI_VERY_UNHEALTHY_MAX = 300;
    public static final int MAX_AQI = 500;
    public static final int MAX_REPORT_LENGTH = 500;
    public static final double EARTH_RADIUS_KM = 6371.0;
    public static final double DEFAULT_PARK_RADIUS_KM = 5.0;

    private Constants() {
    }
}
