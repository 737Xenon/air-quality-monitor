package taylors.airquality.controller;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import taylors.airquality.TestData;
import taylors.airquality.model.ReportCategory;
import taylors.airquality.service.CitizenReportService;
import taylors.airquality.util.Messages;
import taylors.airquality.view.ReportsView;
import java.util.List;
import org.junit.jupiter.api.Test;

class ReportsControllerTest {
    @Test
    void refresh_filterAllVersusDistrict_showsMatchingReports() {
        List<taylors.airquality.model.District> districts = List.of(TestData.CENTRAL, TestData.NORTH);
        CitizenReportService service = new CitizenReportService();
        service.submit(TestData.CENTRAL, ReportCategory.SMOG, "Smog near the market");
        service.submit(TestData.NORTH, ReportCategory.HAZE, "Haze over the river");
        ReportsView view = new ReportsView(districts);
        ReportsController controller = new ReportsController(districts, service, view);

        controller.refresh();
        int allRows = view.getRowCount();
        view.setSelectedFilterIndex(2);

        assertAll(
                () -> assertEquals(2, allRows),
                () -> assertEquals(1, view.getRowCount()),
                () -> assertEquals("North District", view.getDistrictAt(0)),
                () -> assertEquals("Haze over the river", view.getDescriptionAt(0)),
                () -> assertEquals(String.format(Messages.REPORT_COUNT_FORMAT, 1), view.getCountText()));
    }
}
