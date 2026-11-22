package edu.taylors.airquality.model;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Instant;
import org.junit.jupiter.api.Test;

class CitizenReportTest {
    private static final District DISTRICT = new District("central", "Central District", 3.10, 101.60);

    @Test
    void constructor_blankDescription_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> new CitizenReport(DISTRICT, ReportCategory.HAZE, "  ", Instant.now()));
    }
}
