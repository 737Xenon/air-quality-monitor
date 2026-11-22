package edu.taylors.airquality.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.taylors.airquality.model.Advice;
import edu.taylors.airquality.model.District;
import edu.taylors.airquality.model.Park;
import java.util.List;
import org.junit.jupiter.api.Test;

class ParkRecommenderTest {
    private static final District DISTRICT = new District("central", "Central District", 3.10, 101.60);
    private static final Park NEAR = new Park("Near Park", 3.101, 101.601, List.of());
    private static final Park FAR = new Park("Far Park", 3.12, 101.63, List.of());
    private static final Park VERY_FAR = new Park("Very Far Park", 3.50, 102.00, List.of());
    private static final double RADIUS_KM = 10.0;
    private final ParkRecommender recommender = new ParkRecommender(List.of(FAR, VERY_FAR, NEAR));

    @Test
    void recommend_outdoorsNotAdvised_returnsEmptyList() {
        assertTrue(recommender.recommend(DISTRICT, new Advice("Stay in", false), RADIUS_KM).isEmpty());
    }

    @Test
    void recommend_parksInRadius_returnsNearestFirst() {
        List<Park> result = recommender.recommend(DISTRICT, new Advice("Go out", true), RADIUS_KM);
        assertEquals(List.of(NEAR, FAR), result);
    }

    @Test
    void recommend_parkOutsideRadius_isExcluded() {
        List<Park> result = recommender.recommend(DISTRICT, new Advice("Go out", true), RADIUS_KM);
        assertTrue(!result.contains(VERY_FAR));
    }
}
