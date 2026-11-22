package edu.taylors.airquality.util;

/** User-facing advice texts, kept out of the strategy logic. */
public final class Messages {
    public static final String GENERAL_ENJOY = "Air quality is acceptable. Enjoy outdoor activities.";
    public static final String GENERAL_SENSITIVE_REDUCE = "Sensitive people should reduce prolonged outdoor exertion.";
    public static final String GENERAL_LIMIT_EXERTION = "Limit prolonged outdoor exertion and take more breaks.";
    public static final String GENERAL_STAY_INDOORS = "Avoid outdoor activity and keep windows closed.";

    public static final String CHILDREN_PLAY_OUTDOORS = "Outdoor play is fine.";
    public static final String CHILDREN_LIMIT_EXERTION = "Keep outdoor play short and avoid hard exercise.";
    public static final String CHILDREN_STAY_INDOORS = "Keep children indoors and cancel outdoor activities.";

    public static final String ELDERLY_OUTDOORS_FINE = "Light outdoor activity is fine.";
    public static final String ELDERLY_TAKE_IT_EASY = "Keep outdoor activity gentle and short.";
    public static final String ELDERLY_STAY_INDOORS = "Stay indoors and keep medication close by.";

    private Messages() {
    }
}
