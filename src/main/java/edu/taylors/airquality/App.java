package edu.taylors.airquality;

import edu.taylors.airquality.api.ApiResult;
import edu.taylors.airquality.api.SampleAirQualityProvider;
import edu.taylors.airquality.model.AirQualityLevel;
import edu.taylors.airquality.model.AudienceGroup;
import edu.taylors.airquality.model.District;
import edu.taylors.airquality.model.Park;
import edu.taylors.airquality.observer.EnvironmentDeptNotifier;
import edu.taylors.airquality.observer.PollutionAlertSubject;
import edu.taylors.airquality.observer.Subscriber;
import edu.taylors.airquality.service.AirQualityService;
import edu.taylors.airquality.service.AssessmentResult;
import edu.taylors.airquality.service.ParkRecommender;
import edu.taylors.airquality.strategy.AdviceStrategy;
import edu.taylors.airquality.strategy.ChildrenAdviceStrategy;
import edu.taylors.airquality.strategy.ElderlyAdviceStrategy;
import edu.taylors.airquality.strategy.GeneralPublicAdviceStrategy;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** Console smoke test that wires the layers together before the Swing GUI exists. */
public final class App {
    private static final int DEMO_AQI = 165;

    private App() {
    }

    /** Entry point. */
    public static void main(String[] args) {
        District district = new District("central", "Central District", 3.10, 101.60);
        Map<AudienceGroup, AdviceStrategy> strategies = defaultStrategies();
        PollutionAlertSubject alerts = new PollutionAlertSubject();
        EnvironmentDeptNotifier department = new EnvironmentDeptNotifier();
        Subscriber parent = new Subscriber("Parent", "parent@example.com", AudienceGroup.CHILDREN,
                district, strategies.get(AudienceGroup.CHILDREN));
        alerts.subscribe(department);
        alerts.subscribe(parent);
        AirQualityService service = new AirQualityService(new SampleAirQualityProvider(DEMO_AQI),
                strategies, alerts, AirQualityLevel.UNHEALTHY_FOR_SENSITIVE);
        ParkRecommender recommender = new ParkRecommender(sampleParks());
        for (AudienceGroup group : AudienceGroup.values()) {
            print(service.assess(district, group), recommender, district, group);
        }
        System.out.println("Department log: " + department.getAlertLog());
        System.out.println("Parent inbox: " + parent.getInbox());
    }

    private static Map<AudienceGroup, AdviceStrategy> defaultStrategies() {
        Map<AudienceGroup, AdviceStrategy> strategies = new EnumMap<>(AudienceGroup.class);
        strategies.put(AudienceGroup.GENERAL_PUBLIC, new GeneralPublicAdviceStrategy());
        strategies.put(AudienceGroup.CHILDREN, new ChildrenAdviceStrategy());
        strategies.put(AudienceGroup.ELDERLY, new ElderlyAdviceStrategy());
        return strategies;
    }

    private static List<Park> sampleParks() {
        return List.of(
                new Park("Lake Gardens", 3.11, 101.61, List.of("playground", "trail")),
                new Park("Riverside Park", 3.12, 101.63, List.of("trail")));
    }

    private static void print(ApiResult<AssessmentResult> result, ParkRecommender recommender,
                              District district, AudienceGroup group) {
        result.getValue().ifPresentOrElse(
                r -> System.out.printf("%s | %s | %s | parks: %d%n", group, r.level(), r.advice().text(),
                        recommender.recommend(district, r.advice()).size()),
                () -> System.out.println(result.getMessage()));
    }
}
