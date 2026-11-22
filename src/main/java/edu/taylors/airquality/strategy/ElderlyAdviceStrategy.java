package edu.taylors.airquality.strategy;

import edu.taylors.airquality.model.Advice;
import edu.taylors.airquality.model.AirQualityLevel;
import edu.taylors.airquality.util.Messages;

/** Cautious advice rules for elderly residents. */
public class ElderlyAdviceStrategy implements AdviceStrategy {

    @Override
    public Advice adviseFor(AirQualityLevel level) {
        return switch (level) {
            case GOOD -> new Advice(Messages.ELDERLY_OUTDOORS_FINE, true);
            case MODERATE -> new Advice(Messages.ELDERLY_TAKE_IT_EASY, true);
            default -> new Advice(Messages.ELDERLY_STAY_INDOORS, false);
        };
    }
}
