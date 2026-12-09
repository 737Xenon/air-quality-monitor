package taylors.airquality.api;

import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.District;
import java.time.LocalDateTime;

/** Offline client with an adjustable AQI, for demos and tests. */
public class SampleAirQualityClient implements AirQualityApiClient {
    private static final double SAMPLE_PM25 = 35.0;
    private static final double SAMPLE_PM10 = 50.0;
    private static final String SOURCE_NAME = "sample data";
    private volatile int aqi;

    /** Creates a client that always reports the given AQI. */
    public SampleAirQualityClient(int aqi) {
        this.aqi = aqi;
    }

    /** Changes the AQI reported by later calls. */
    public void setAqi(int aqi) {
        this.aqi = aqi;
    }

    @Override
    public String getSourceName() {
        return SOURCE_NAME;
    }

    @Override
    public AirQualityReading fetchReading(District district) {
        return new AirQualityReading(district, SAMPLE_PM25, SAMPLE_PM10, aqi, LocalDateTime.now());
    }
}
