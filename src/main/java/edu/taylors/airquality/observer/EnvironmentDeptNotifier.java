package edu.taylors.airquality.observer;

import edu.taylors.airquality.model.AirQualityLevel;
import edu.taylors.airquality.model.District;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Council environment department: records every alert it receives. */
public class EnvironmentDeptNotifier implements PollutionAlertObserver {
    private final List<String> alertLog = new ArrayList<>();

    @Override
    public void onThresholdExceeded(District district, AirQualityLevel level) {
        alertLog.add(district.name() + " reached " + level);
    }

    /** All alerts recorded so far. */
    public List<String> getAlertLog() {
        return Collections.unmodifiableList(alertLog);
    }
}
