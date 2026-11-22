package edu.taylors.airquality.strategy;

import edu.taylors.airquality.model.Advice;
import edu.taylors.airquality.model.AirQualityLevel;
import edu.taylors.airquality.util.Messages;

/** Stricter advice rules for children. */
public class ChildrenAdviceStrategy implements AdviceStrategy {

    @Override
    public Advice adviseFor(AirQualityLevel level) {
        return switch (level) {
            case GOOD, MODERATE -> new Advice(Messages.CHILDREN_PLAY_OUTDOORS, true);
            case UNHEALTHY_FOR_SENSITIVE -> new Advice(Messages.CHILDREN_LIMIT_EXERTION, true);
            default -> new Advice(Messages.CHILDREN_STAY_INDOORS, false);
        };
    }
}
