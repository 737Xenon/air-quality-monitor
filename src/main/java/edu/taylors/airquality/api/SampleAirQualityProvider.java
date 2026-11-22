package edu.taylors.airquality.api;

import edu.taylors.airquality.model.District;
import edu.taylors.airquality.model.Reading;
import java.time.Instant;

/** Offline provider with an adjustable AQI, for demos and tests. */
public class SampleAirQualityProvider implements AirQualityProvider {
    private static final double SAMPLE_PM25 = 35.0;
    private static final double SAMPLE_PM10 = 50.0;
    private int aqi;

    /** Creates a provider that always reports the given AQI. */
    public SampleAirQualityProvider(int aqi) {
        this.aqi = aqi;
    }

    /** Changes the AQI reported by later calls. */
    public void setAqi(int aqi) {
        this.aqi = aqi;
    }

    @Override
    public ApiResult<Reading> fetch(District district) {
        return ApiResult.success(new Reading(district, aqi, SAMPLE_PM25, SAMPLE_PM10, Instant.now()));
    }
}
