package taylors.airquality.strategy;

import taylors.airquality.model.ActivityAdvice;
import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.UserGroup;
import taylors.airquality.util.Messages;

/** Advice rules for the general public: outdoors is fine up to AQI 150. */
public class GeneralPublicStrategy implements AdviceStrategy {
    private static final int BASE_AQI_LIMIT = 150;

    @Override
    public ActivityAdvice advise(AirQualityReading reading) {
        boolean safe = reading.getAqi() <= BASE_AQI_LIMIT;
        return new ActivityAdvice(safe ? Messages.GENERAL_SAFE : Messages.GENERAL_AVOID, safe);
    }

    @Override
    public UserGroup getGroup() {
        return UserGroup.GENERAL_PUBLIC;
    }
}
