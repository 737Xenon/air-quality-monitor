package edu.taylors.airquality.service;

import edu.taylors.airquality.model.Advice;
import edu.taylors.airquality.model.District;
import edu.taylors.airquality.model.Park;
import edu.taylors.airquality.util.Constants;
import edu.taylors.airquality.util.GeoUtils;
import java.util.Comparator;
import java.util.List;

/** Recommends nearby parks, but only when the advice allows being outdoors. */
public class ParkRecommender {
    private final List<Park> parks;

    /** Creates a recommender over a fixed list of parks. */
    public ParkRecommender(List<Park> parks) {
        this.parks = List.copyOf(parks);
    }

    /** Parks within the default radius, nearest first. */
    public List<Park> recommend(District district, Advice advice) {
        return recommend(district, advice, Constants.DEFAULT_PARK_RADIUS_KM);
    }

    /** Parks within the given radius, nearest first; empty when outdoors is not advised. */
    public List<Park> recommend(District district, Advice advice, double radiusKm) {
        if (!advice.outdoorsOk()) return List.of();
        return parks.stream()
                .filter(park -> distanceKm(district, park) <= radiusKm)
                .sorted(Comparator.comparingDouble(park -> distanceKm(district, park)))
                .toList();
    }

    private double distanceKm(District district, Park park) {
        return GeoUtils.haversineKm(district.latitude(), district.longitude(), park.latitude(), park.longitude());
    }
}
