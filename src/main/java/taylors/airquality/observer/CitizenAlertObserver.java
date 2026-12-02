package taylors.airquality.observer;

import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.AqiCategory;
import taylors.airquality.model.District;
import taylors.airquality.util.Messages;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/** Residents: records an alert message for each threshold event. */
public class CitizenAlertObserver implements PollutionAlertObserver {
    private final AqiCategory threshold;
    private final List<String> alerts = new CopyOnWriteArrayList<>();

    /** Creates an observer that reacts from the given category upwards. */
    public CitizenAlertObserver(AqiCategory threshold) {
        this.threshold = threshold;
    }

    @Override
    public AqiCategory getThreshold() {
        return threshold;
    }

    @Override
    public void onThresholdExceeded(District district, AirQualityReading reading) {
        alerts.add(String.format(Locale.ROOT, Messages.ALERT_FORMAT, district.getName(),
                reading.getAqi(), reading.getCategory()));
    }

    /** Messages recorded so far. */
    public List<String> getAlerts() {
        return Collections.unmodifiableList(alerts);
    }
}
