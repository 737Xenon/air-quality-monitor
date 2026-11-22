package edu.taylors.airquality.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GeoUtilsTest {
    private static final double TOLERANCE_KM = 2.0;
    private static final double LONDON_PARIS_KM = 343.5;

    @Test
    void haversineKm_samePoint_returnsZero() {
        assertEquals(0.0, GeoUtils.haversineKm(3.1, 101.6, 3.1, 101.6), 0.0001);
    }

    @Test
    void haversineKm_knownPair_returnsApproximateDistance() {
        double distance = GeoUtils.haversineKm(51.5074, -0.1278, 48.8566, 2.3522);
        assertEquals(LONDON_PARIS_KM, distance, TOLERANCE_KM);
    }
}
