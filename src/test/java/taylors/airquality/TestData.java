package taylors.airquality;

import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.District;
import taylors.airquality.model.Park;
import java.time.LocalDateTime;
import java.util.List;

public final class TestData {
    public static final Park NEAR_PARK = new Park("Near Park", 3.101, 101.601, List.of("playground", "trail"));
    public static final Park FAR_PARK = new Park("Far Park", 3.12, 101.63, List.of("trail"));
    public static final Park OUT_OF_RANGE_PARK = new Park("Out of Range Park", 3.50, 102.00, List.of());
    public static final District CENTRAL = new District("central", "Central District", 3.10, 101.60,
            List.of(FAR_PARK, OUT_OF_RANGE_PARK, NEAR_PARK));
    public static final District NORTH = new District("north", "North District", 3.20, 101.68, List.of());
    public static final LocalDateTime MEASURED_AT = LocalDateTime.of(2026, 11, 7, 8, 0);

    private TestData() {
    }

    public static AirQualityReading reading(int aqi) {
        return new AirQualityReading(CENTRAL, 12.0, 20.0, aqi, MEASURED_AT);
    }

    public static AirQualityReading reading(District district, int aqi) {
        return new AirQualityReading(district, 12.0, 20.0, aqi, MEASURED_AT);
    }
}
