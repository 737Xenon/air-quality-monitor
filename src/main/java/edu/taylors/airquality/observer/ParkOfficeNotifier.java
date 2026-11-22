package edu.taylors.airquality.observer;

import edu.taylors.airquality.model.AirQualityLevel;
import edu.taylors.airquality.model.District;
import java.util.HashSet;
import java.util.Set;

/** Park management: flags districts whose parks should discourage visitors. */
public class ParkOfficeNotifier implements PollutionAlertObserver {
    private final Set<String> flaggedDistrictIds = new HashSet<>();

    @Override
    public void onThresholdExceeded(District district, AirQualityLevel level) {
        if (level.isAtLeast(AirQualityLevel.UNHEALTHY)) {
            flaggedDistrictIds.add(district.id());
        } else {
            flaggedDistrictIds.remove(district.id());
        }
    }

    /** True when the district's parks are currently flagged. */
    public boolean isFlagged(District district) {
        return flaggedDistrictIds.contains(district.id());
    }
}
