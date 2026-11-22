package edu.taylors.airquality.observer;

import edu.taylors.airquality.model.AirQualityLevel;
import edu.taylors.airquality.model.District;

/** Observer notified when a district's air quality crosses the alert threshold. */
public interface PollutionAlertObserver {

    /** Called by the subject when the threshold is exceeded in a district. */
    void onThresholdExceeded(District district, AirQualityLevel level);
}
