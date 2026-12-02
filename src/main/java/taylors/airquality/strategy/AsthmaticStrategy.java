package taylors.airquality.strategy;

import taylors.airquality.model.ActivityAdvice;
import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.UserGroup;
import taylors.airquality.util.Messages;

/** Strictest advice rules for people with asthma: outdoors is fine up to AQI 50. */
public class AsthmaticStrategy implements AdviceStrategy {
    private static final int BASE_AQI_LIMIT = 50;

    @Override
    public ActivityAdvice advise(AirQualityReading reading) {
        boolean safe = reading.getAqi() <= BASE_AQI_LIMIT;
        return new ActivityAdvice(safe ? Messages.ASTHMATIC_SAFE : Messages.ASTHMATIC_AVOID, safe);
    }

    @Override
    public UserGroup getGroup() {
        return UserGroup.ASTHMATIC;
    }
}
