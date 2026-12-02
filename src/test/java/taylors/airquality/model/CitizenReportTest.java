package taylors.airquality.model;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import taylors.airquality.TestData;
import org.junit.jupiter.api.Test;

class CitizenReportTest {

    @Test
    void constructor_validInput_storesAllFields() {
        CitizenReport report = new CitizenReport("R-1", TestData.CENTRAL, "Smoke from burning", TestData.MEASURED_AT);
        assertAll(
                () -> assertEquals("R-1", report.getId()),
                () -> assertEquals(TestData.CENTRAL, report.getDistrict()),
                () -> assertEquals("Smoke from burning", report.getDescription()),
                () -> assertEquals(TestData.MEASURED_AT, report.getSubmittedAt()));
    }

    @Test
    void constructor_blankDescription_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> new CitizenReport("R-1", TestData.CENTRAL, "   ", TestData.MEASURED_AT));
    }

}
