package taylors.airquality.service;

import taylors.airquality.model.ActivityAdvice;
import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.UserGroup;
import taylors.airquality.strategy.AdviceStrategy;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** Picks the advice strategy that matches a user group. */
public class AdviceService {
    private final Map<UserGroup, AdviceStrategy> strategies = new EnumMap<>(UserGroup.class);

    /** Creates the service; every user group must have a strategy. */
    public AdviceService(List<AdviceStrategy> available) {
        available.forEach(strategy -> strategies.put(strategy.getGroup(), strategy));
        for (UserGroup group : UserGroup.values()) {
            if (!strategies.containsKey(group)) {
                throw new IllegalArgumentException("Missing advice strategy for " + group);
            }
        }
    }

    /** Advice for the group at the given reading. */
    public ActivityAdvice getAdvice(UserGroup group, AirQualityReading reading) {
        return strategies.get(group).advise(reading);
    }
}
