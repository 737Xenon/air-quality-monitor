package taylors.airquality.observer;

import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.AqiCategory;
import taylors.airquality.model.District;
import taylors.airquality.util.Messages;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/** District office: keeps a timestamped log of every threshold event. */
public class DistrictOfficeObserver implements PollutionAlertObserver {
    private final AqiCategory threshold;
    private final List<String> log = new CopyOnWriteArrayList<>();

    /** Creates an observer that reacts from the given category upwards. */
    public DistrictOfficeObserver(AqiCategory threshold) {
        this.threshold = threshold;
    }

    @Override
    public AqiCategory getThreshold() {
        return threshold;
    }

    @Override
    public void onThresholdExceeded(District district, AirQualityReading reading) {
        log.add(String.format(Locale.ROOT, Messages.OFFICE_LOG_FORMAT, district.getName(),
                reading.getCategory(), reading.getAqi(), reading.getTimestamp()));
    }

    /** Messages recorded so far. */
    public List<String> getLog() {
        return Collections.unmodifiableList(log);
    }
}
