package taylors.airquality.util;

/** Named constants shared across the application. */
public final class Constants {
    public static final int AQI_GOOD_MAX = 50;
    public static final int AQI_MODERATE_MAX = 100;
    public static final int AQI_SENSITIVE_MAX = 150;
    public static final int AQI_UNHEALTHY_MAX = 200;
    public static final int AQI_VERY_UNHEALTHY_MAX = 300;
    public static final int MAX_REPORT_LENGTH = 500;
    public static final double EARTH_RADIUS_KM = 6371.0;
    public static final String AIR_QUALITY_ENDPOINT = "https://air-quality-api.open-meteo.com/v1/air-quality";
    public static final int API_TIMEOUT_SECONDS = 10;
    public static final int HTTP_OK_MIN = 200;
    public static final int HTTP_OK_MAX = 299;
    public static final int HTTP_NOT_FOUND = 404;
    public static final int HTTP_SERVER_ERROR_MIN = 500;
    public static final int NO_HTTP_STATUS = 0;
    public static final double MISSING_PARTICLE_VALUE = 0.0;
    public static final String DISTRICTS_RESOURCE = "/districts.json";
    public static final String REPORT_ID_PREFIX = "R-";

    private Constants() {
    }
}
