package taylors.airquality.strategy;

import taylors.airquality.model.ActivityAdvice;
import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.UserGroup;
import taylors.airquality.util.Messages;

/** Stricter advice rules for children: outdoors is fine up to AQI 100. */
public class ChildrenStrategy implements AdviceStrategy {
    private static final int BASE_AQI_LIMIT = 100;

    @Override
    public ActivityAdvice advise(AirQualityReading reading) {
        boolean safe = reading.getAqi() <= BASE_AQI_LIMIT;
        return new ActivityAdvice(safe ? Messages.CHILDREN_SAFE : Messages.CHILDREN_AVOID, safe);
    }

    @Override
    public UserGroup getGroup() {
        return UserGroup.CHILDREN;
    }
}
