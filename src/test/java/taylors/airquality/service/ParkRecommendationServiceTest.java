package taylors.airquality.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import taylors.airquality.TestData;
import taylors.airquality.model.Park;
import java.util.List;
import org.junit.jupiter.api.Test;

class ParkRecommendationServiceTest {
    private final ParkRecommendationService service = new ParkRecommendationService();

    @Test
    void recommend_parksInRange_returnsNearestFirst() {
        List<Park> parks = service.recommend(TestData.CENTRAL);
        assertEquals(List.of(TestData.NEAR_PARK, TestData.FAR_PARK), parks);
    }

    @Test
    void recommend_districtWithoutParks_returnsEmptyList() {
        assertTrue(service.recommend(TestData.NORTH).isEmpty());
    }
}
