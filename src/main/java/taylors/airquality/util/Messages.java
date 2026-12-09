package taylors.airquality.util;

/** User-facing texts, kept out of the logic classes. */
public final class Messages {
    public static final String GENERAL_SAFE = "Air quality is acceptable for most people. Enjoy outdoor activities.";
    public static final String GENERAL_AVOID = "Air quality is poor. Limit prolonged outdoor exertion and keep windows closed.";
    public static final String CHILDREN_SAFE = "Outdoor play is fine.";
    public static final String CHILDREN_AVOID = "Keep children indoors and cancel outdoor activities.";
    public static final String ELDERLY_SAFE = "Light outdoor activity is fine.";
    public static final String ELDERLY_AVOID = "Stay indoors and keep medication close by.";
    public static final String ASTHMATIC_SAFE = "Outdoor activity is fine; carry your inhaler as usual.";
    public static final String ASTHMATIC_AVOID = "Stay indoors, keep your inhaler close and avoid exertion.";

    public static final String ALERT_FORMAT = "%s: AQI %d (%s)";
    public static final String SCHOOL_NOTICE_FORMAT = "%s: move outdoor lessons and sport indoors (AQI %d)";
    public static final String PARK_NOTICE_FORMAT = "%s: advise visitors to limit time outdoors (AQI %d)";
    public static final String OFFICE_LOG_FORMAT = "%s reached %s (AQI %d) at %s";

    public static final String API_UNREACHABLE = "Cannot reach the air-quality service.";
    public static final String API_SERVER_PROBLEM = "The air-quality service is having problems.";
    public static final String API_NOT_FOUND = "No air-quality data was found for this district.";
    public static final String API_INCOMPLETE = "The air-quality service returned incomplete data.";
    public static final String API_UNEXPECTED = "The air-quality service returned an unexpected response";
    public static final String API_INTERRUPTED = "The request was interrupted.";

    public static final String SELECT_DISTRICT = "Please select a district first.";
    public static final String UNEXPECTED_ERROR = "Something went wrong. Please try again.";
    public static final String INVALID_REPORT = "Please enter a description of up to %d characters.";
    public static final String REPORT_SAVED_FORMAT = "Report %s saved for %s.";
    public static final String LAST_KNOWN_FORMAT = "Showing last known data from %s.";
    public static final String NO_PARKS = "No parks recommended right now.";
    public static final String STATUS_READY = "Ready";
    public static final String STATUS_CHECKING = "Checking air quality...";
    public static final String AQI_PLACEHOLDER = "--";
    public static final String SELECT_DISTRICT_PROMPT = "Select a district";
    public static final String READING_UPDATED_FORMAT = "Reading updated at %s (%s)";
    public static final String AIR_QUALITY_PANEL_FORMAT = "Current air quality (%s)";
    public static final String PARK_LINE_FORMAT = "%s \u2014 %s";
    public static final String ALL_DISTRICTS = "All districts";
    public static final String REPORT_COUNT_FORMAT = "%d report(s) shown";
    public static final String ALERT_COUNT_FORMAT = "Total alerts: %d";
    public static final String SCAN_RUNNING = "Scanning all districts...";
    public static final String SCAN_DONE_FORMAT = "Scanned %d district(s); %d could not be checked.";
    public static final String AUDIENCE_RESIDENTS = "Residents";
    public static final String AUDIENCE_SCHOOLS = "Schools";
    public static final String AUDIENCE_PARK_MANAGERS = "Park managers";
    public static final String AUDIENCE_DISTRICT_OFFICE = "District office";
    public static final String DISTRICTS_MISSING = "The districts data file could not be loaded.";

    private Messages() {
    }
}
