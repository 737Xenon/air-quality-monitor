package taylors.airquality.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import taylors.airquality.TestData;
import java.util.List;
import org.junit.jupiter.api.Test;

class DistrictAndParkTest {
    private static final double TOLERANCE_KM = 0.5;

    @Test
    void constructor_blankId_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new District(" ", "Name", 1.0, 1.0, List.of()));
    }

    @Test
    void equals_sameIdDifferentName_areEqual() {
        District renamed = new District("central", "Renamed", 0.0, 0.0, List.of());
        assertEquals(TestData.CENTRAL, renamed);
    }

    @Test
    void distanceTo_knownOffset_returnsApproximateDistance() {
        double distance = TestData.FAR_PARK.distanceTo(3.10, 101.60);
        assertEquals(4.0, distance, TOLERANCE_KM);
    }

}
