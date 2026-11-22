package edu.taylors.airquality.strategy;

import edu.taylors.airquality.model.Advice;
import edu.taylors.airquality.model.AirQualityLevel;
import edu.taylors.airquality.util.Messages;

/** Advice rules for the general public. */
public class GeneralPublicAdviceStrategy implements AdviceStrategy {

    @Override
    public Advice adviseFor(AirQualityLevel level) {
        return switch (level) {
            case GOOD, MODERATE -> new Advice(Messages.GENERAL_ENJOY, true);
            case UNHEALTHY_FOR_SENSITIVE -> new Advice(Messages.GENERAL_SENSITIVE_REDUCE, true);
            case UNHEALTHY -> new Advice(Messages.GENERAL_LIMIT_EXERTION, true);
            default -> new Advice(Messages.GENERAL_STAY_INDOORS, false);
        };
    }
}
