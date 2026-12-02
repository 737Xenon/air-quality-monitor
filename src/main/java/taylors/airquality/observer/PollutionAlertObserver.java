package taylors.airquality.observer;

import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.AqiCategory;
import taylors.airquality.model.District;

/** Observer notified when a district's air quality reaches the observer's own threshold. */
public interface PollutionAlertObserver {

    /** The lowest category this observer wants to hear about. */
    AqiCategory getThreshold();

    /** Called by the monitor when the threshold is reached in a district. */
    void onThresholdExceeded(District district, AirQualityReading reading);
}
