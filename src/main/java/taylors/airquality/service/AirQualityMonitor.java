package taylors.airquality.service;

import taylors.airquality.api.AirQualityApiClient;
import taylors.airquality.api.ApiException;
import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.AqiCategory;
import taylors.airquality.model.District;
import taylors.airquality.observer.PollutionAlertObserver;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/** Observer-pattern subject: fetches readings and alerts observers whose threshold is reached. */
public class AirQualityMonitor {
    private final AirQualityApiClient apiClient;
    private final List<PollutionAlertObserver> observers = new CopyOnWriteArrayList<>();
    private final Map<String, AirQualityReading> lastReadings = new ConcurrentHashMap<>();

    /** Creates a monitor that reads from the given client. */
    public AirQualityMonitor(AirQualityApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /** Registers an observer. */
    public void register(PollutionAlertObserver observer) {
        observers.add(observer);
    }

    /** Removes an observer. */
    public void unregister(PollutionAlertObserver observer) {
        observers.remove(observer);
    }

    /**
     * Fetches a fresh reading, remembers it, and alerts observers when the category changed.
     *
     * @throws ApiException if the air-quality API call fails
     */
    public AirQualityReading refresh(District district) throws ApiException {
        AirQualityReading reading = apiClient.fetchReading(district);
        AirQualityReading previous = lastReadings.put(district.getId(), reading);
        if (categoryChanged(previous, reading)) {
            notifyObservers(district, reading);
        }
        return reading;
    }

    /** Short name of the data source behind this monitor. */
    public String getSourceName() {
        return apiClient.getSourceName();
    }

    /** The most recent successful reading for the district, if any. */
    public Optional<AirQualityReading> getLastKnownReading(District district) {
        return Optional.ofNullable(lastReadings.get(district.getId()));
    }

    private boolean categoryChanged(AirQualityReading previous, AirQualityReading reading) {
        return previous == null || previous.getCategory() != reading.getCategory();
    }

    private void notifyObservers(District district, AirQualityReading reading) {
        AqiCategory category = reading.getCategory();
        observers.stream()
                .filter(observer -> category.isAtLeast(observer.getThreshold()))
                .forEach(observer -> observer.onThresholdExceeded(district, reading));
    }
}
