package edu.taylors.airquality.api;

import edu.taylors.airquality.model.District;
import edu.taylors.airquality.model.Reading;

/** Source of air-quality readings: the live API client or a sample/test provider. */
public interface AirQualityProvider {

    /** Fetches the current reading for a district, never throwing for network problems. */
    ApiResult<Reading> fetch(District district);
}
