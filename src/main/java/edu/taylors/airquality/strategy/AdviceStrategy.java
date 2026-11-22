package edu.taylors.airquality.strategy;

import edu.taylors.airquality.model.Advice;
import edu.taylors.airquality.model.AirQualityLevel;

/** Strategy for producing outdoor-activity advice for one audience group. */
public interface AdviceStrategy {

    /** Returns the advice for the given air-quality level. */
    Advice adviseFor(AirQualityLevel level);
}
