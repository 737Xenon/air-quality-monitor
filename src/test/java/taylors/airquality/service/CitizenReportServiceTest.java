package taylors.airquality.service;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import taylors.airquality.TestData;
import taylors.airquality.model.CitizenReport;
import taylors.airquality.model.ReportCategory;
import org.junit.jupiter.api.Test;

class CitizenReportServiceTest {
    private final CitizenReportService service = new CitizenReportService();

    @Test
    void submit_validDescription_storesAndReturnsReport() {
        CitizenReport report = service.submit(TestData.CENTRAL, ReportCategory.HAZE, "Haze over the park");
        assertAll(
                () -> assertEquals("R-1", report.getId()),
                () -> assertEquals("Haze over the park", report.getDescription()),
                () -> assertEquals(1, service.findByDistrict("central").size()));
    }

    @Test
    void submit_blankDescription_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> service.submit(TestData.CENTRAL, ReportCategory.HAZE, " "));
    }

}
