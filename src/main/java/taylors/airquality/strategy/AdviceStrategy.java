package taylors.airquality.strategy;

import taylors.airquality.model.ActivityAdvice;
import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.UserGroup;

/** Strategy for producing outdoor-activity advice for one user group. */
public interface AdviceStrategy {

    /** Returns the advice for the given reading. */
    ActivityAdvice advise(AirQualityReading reading);

    /** The user group this strategy serves. */
    UserGroup getGroup();
}
