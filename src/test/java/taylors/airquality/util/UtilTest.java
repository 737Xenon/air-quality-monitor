package taylors.airquality.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class UtilTest {
    private static final double TOLERANCE_KM = 2.0;
    private static final double LONDON_PARIS_KM = 343.5;

    @Test
    void haversineKm_knownPair_returnsApproximateDistance() {
        double distance = GeoUtils.haversineKm(51.5074, -0.1278, 48.8566, 2.3522);
        assertEquals(LONDON_PARIS_KM, distance, TOLERANCE_KM);
    }

    @Test
    void requireNonBlank_blankText_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Validator.requireNonBlank("   ", "name"));
    }

    @Test
    void requireWithinLength_tooLongText_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Validator.requireWithinLength("abcdef", "text", 3));
    }

}
