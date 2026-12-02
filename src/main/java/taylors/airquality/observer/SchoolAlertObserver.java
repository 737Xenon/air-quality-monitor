package taylors.airquality.observer;

import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.AqiCategory;
import taylors.airquality.model.District;
import taylors.airquality.util.Messages;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/** Schools: records a notice to move outdoor activity indoors. */
public class SchoolAlertObserver implements PollutionAlertObserver {
    private final AqiCategory threshold;
    private final List<String> notices = new CopyOnWriteArrayList<>();

    /** Creates an observer that reacts from the given category upwards. */
    public SchoolAlertObserver(AqiCategory threshold) {
        this.threshold = threshold;
    }

    @Override
    public AqiCategory getThreshold() {
        return threshold;
    }

    @Override
    public void onThresholdExceeded(District district, AirQualityReading reading) {
        notices.add(String.format(Locale.ROOT, Messages.SCHOOL_NOTICE_FORMAT, district.getName(),
                reading.getAqi()));
    }

    /** Messages recorded so far. */
    public List<String> getNotices() {
        return Collections.unmodifiableList(notices);
    }
}
