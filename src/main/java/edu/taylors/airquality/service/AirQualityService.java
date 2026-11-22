package edu.taylors.airquality.service;

import edu.taylors.airquality.api.AirQualityProvider;
import edu.taylors.airquality.api.ApiResult;
import edu.taylors.airquality.model.AirQualityLevel;
import edu.taylors.airquality.model.AudienceGroup;
import edu.taylors.airquality.model.District;
import edu.taylors.airquality.model.Reading;
import edu.taylors.airquality.observer.PollutionAlertSubject;
import edu.taylors.airquality.strategy.AdviceStrategy;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/** Core use case: fetch a reading, classify it, advise a group, and raise alerts on threshold crossings. */
public class AirQualityService {
    private final AirQualityProvider provider;
    private final Map<AudienceGroup, AdviceStrategy> strategies = new EnumMap<>(AudienceGroup.class);
    private final PollutionAlertSubject alerts;
    private final AirQualityLevel alertThreshold;
    private final Map<String, AirQualityLevel> lastLevels = new HashMap<>();

    /** Creates the service; a strategy must exist for every audience group. */
    public AirQualityService(AirQualityProvider provider, Map<AudienceGroup, AdviceStrategy> strategies,
                             PollutionAlertSubject alerts, AirQualityLevel alertThreshold) {
        for (AudienceGroup group : AudienceGroup.values()) {
            if (!strategies.containsKey(group)) {
                throw new IllegalArgumentException("Missing advice strategy for " + group);
            }
        }
        this.provider = provider;
        this.strategies.putAll(strategies);
        this.alerts = alerts;
        this.alertThreshold = alertThreshold;
    }

    /** Fetches the district's reading and builds the result for the given group. */
    public ApiResult<AssessmentResult> assess(District district, AudienceGroup group) {
        ApiResult<Reading> fetched = provider.fetch(district);
        if (fetched.isSuccess()) {
            fetched.getValue().ifPresent(this::publishIfCrossed);
        }
        return fetched.map(reading -> toResult(reading, group));
    }

    private AssessmentResult toResult(Reading reading, AudienceGroup group) {
        AirQualityLevel level = reading.level();
        return new AssessmentResult(reading, level, strategies.get(group).adviseFor(level));
    }

    private void publishIfCrossed(Reading reading) {
        AirQualityLevel level = reading.level();
        AirQualityLevel previous = lastLevels.put(reading.district().id(), level);
        boolean crossed = level.isAtLeast(alertThreshold) && (previous == null || level.compareTo(previous) > 0);
        if (crossed) {
            alerts.publish(reading.district(), level);
        }
    }
}
