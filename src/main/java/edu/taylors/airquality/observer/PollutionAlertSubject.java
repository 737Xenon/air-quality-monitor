package edu.taylors.airquality.observer;

import edu.taylors.airquality.model.AirQualityLevel;
import edu.taylors.airquality.model.District;
import java.util.ArrayList;
import java.util.List;

/** Subject that keeps observers and broadcasts pollution alerts to them. */
public class PollutionAlertSubject {
    private final List<PollutionAlertObserver> observers = new ArrayList<>();

    /** Registers an observer. */
    public void subscribe(PollutionAlertObserver observer) {
        observers.add(observer);
    }

    /** Removes an observer. */
    public void unsubscribe(PollutionAlertObserver observer) {
        observers.remove(observer);
    }

    /** Notifies every observer of the alert. */
    public void publish(District district, AirQualityLevel level) {
        observers.forEach(observer -> observer.onThresholdExceeded(district, level));
    }

    /** Number of registered observers. */
    public int observerCount() {
        return observers.size();
    }
}
