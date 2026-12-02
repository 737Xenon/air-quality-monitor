package taylors.airquality.strategy;

import taylors.airquality.model.ActivityAdvice;
import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.UserGroup;
import taylors.airquality.util.Messages;

/** Cautious advice rules for elderly residents: outdoors is fine up to AQI 100. */
public class ElderlyStrategy implements AdviceStrategy {
    private static final int BASE_AQI_LIMIT = 100;

    @Override
    public ActivityAdvice advise(AirQualityReading reading) {
        boolean safe = reading.getAqi() <= BASE_AQI_LIMIT;
        return new ActivityAdvice(safe ? Messages.ELDERLY_SAFE : Messages.ELDERLY_AVOID, safe);
    }

    @Override
    public UserGroup getGroup() {
        return UserGroup.ELDERLY;
    }
}
