package taylors.airquality.api;

import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.District;

/** Source of air-quality readings: the live API client or a sample/test client. */
public interface AirQualityApiClient {

    /** Fetches the current reading for a district; failures are reported as ApiException with a friendly message.
     * @throws ApiException*/
    AirQualityReading fetchReading(District district) throws ApiException;
}
