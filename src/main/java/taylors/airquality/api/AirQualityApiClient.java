package taylors.airquality.api;

import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.District;

/** Source of air-quality readings: the live API client or a sample/test client. */
public interface AirQualityApiClient {

    /**
     * Fetches the current reading for a district.
     *
     * @throws ApiException if the service cannot be reached or returns an unusable response
     */
    AirQualityReading fetchReading(District district) throws ApiException;

    /** Short name of the data source, shown to the user next to the reading. */
    default String getSourceName() {
        return "air-quality service";
    }
}
