package taylors.airquality.service;

import taylors.airquality.model.District;
import taylors.airquality.model.Park;
import java.util.Comparator;
import java.util.List;

/** Recommends the district's parks that are within walking range, nearest first. */
public class ParkRecommendationService {
    private static final double MAX_DISTANCE_KM = 5.0;

    /** Parks of the district within the maximum distance of its centre, nearest first. */
    public List<Park> recommend(District district) {
        return district.getParks().stream()
                .filter(park -> distanceKm(district, park) <= MAX_DISTANCE_KM)
                .sorted(Comparator.comparingDouble(park -> distanceKm(district, park)))
                .toList();
    }

    private double distanceKm(District district, Park park) {
        return park.distanceTo(district.getLatitude(), district.getLongitude());
    }
}
