package taylors.airquality.model;

/** Outdoor-activity advice for one user group. */
public final class ActivityAdvice {
    private final String message;
    private final boolean outdoorSafe;

    /** Creates advice with a message and a safe-to-be-outdoors flag. */
    public ActivityAdvice(String message, boolean outdoorSafe) {
        this.message = message;
        this.outdoorSafe = outdoorSafe;
    }

    /** Advice text. */
    public String getMessage() {
        return message;
    }

    /** True when being outdoors is considered safe. */
    public boolean isOutdoorSafe() {
        return outdoorSafe;
    }
}
