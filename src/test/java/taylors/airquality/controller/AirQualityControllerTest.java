package taylors.airquality.controller;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import taylors.airquality.TestData;
import taylors.airquality.api.AirQualityApiClient;
import taylors.airquality.api.ApiException;
import taylors.airquality.api.SampleAirQualityClient;
import taylors.airquality.model.ReportCategory;
import taylors.airquality.model.UserGroup;
import taylors.airquality.service.AdviceService;
import taylors.airquality.service.AirQualityMonitor;
import taylors.airquality.service.CitizenReportService;
import taylors.airquality.service.ParkRecommendationService;
import taylors.airquality.strategy.AsthmaticStrategy;
import taylors.airquality.strategy.ChildrenStrategy;
import taylors.airquality.strategy.ElderlyStrategy;
import taylors.airquality.strategy.GeneralPublicStrategy;
import taylors.airquality.util.Constants;
import taylors.airquality.util.Messages;
import taylors.airquality.view.AirQualityView;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AirQualityControllerTest {
    private static final int GOOD_AQI = 30;
    private static final int UNHEALTHY_AQI = 165;
    private static final int SERVICE_UNAVAILABLE = 503;

    private AirQualityView view;
    private CitizenReportService reports;
    private SampleAirQualityClient sample;

    @BeforeEach
    void setUp() {
        view = new AirQualityView(List.of(TestData.CENTRAL, TestData.NORTH));
        reports = new CitizenReportService();
        sample = new SampleAirQualityClient(GOOD_AQI);
    }

    private AirQualityController controllerWith(AirQualityApiClient client) {
        AdviceService advice = new AdviceService(List.of(new GeneralPublicStrategy(), new ChildrenStrategy(),
                new ElderlyStrategy(), new AsthmaticStrategy()));
        return new AirQualityController(new AirQualityMonitor(client), advice,
                new ParkRecommendationService(), reports, view);
    }

    @Test
    void onDistrictSelected_goodAir_showsReadingAdviceAndParks() {
        controllerWith(sample).onDistrictSelected(TestData.CENTRAL, UserGroup.CHILDREN);
        assertAll(
                () -> assertEquals("30", view.getAqiText()),
                () -> assertEquals("GOOD", view.getCategoryText()),
                () -> assertEquals(Messages.CHILDREN_SAFE, view.getAdviceText()),
                () -> assertTrue(view.getParksText().contains(TestData.NEAR_PARK.getName())),
                () -> assertTrue(view.getParksText().contains("playground, trail")));
    }

    @Test
    void onDistrictSelected_unhealthyForChildren_showsAdviceButNoParks() {
        sample.setAqi(UNHEALTHY_AQI);
        controllerWith(sample).onDistrictSelected(TestData.CENTRAL, UserGroup.CHILDREN);
        assertAll(
                () -> assertEquals(Messages.CHILDREN_AVOID, view.getAdviceText()),
                () -> assertEquals(Messages.NO_PARKS, view.getParksText()),
                () -> assertFalse(view.getParksText().contains(TestData.NEAR_PARK.getName())));
    }

    @Test
    void onDistrictSelected_apiFailureWithoutHistory_showsFriendlyErrorOnly() {
        AirQualityApiClient failing = district -> {
            throw new ApiException(Messages.API_UNREACHABLE, 0);
        };
        controllerWith(failing).onDistrictSelected(TestData.CENTRAL, UserGroup.GENERAL_PUBLIC);
        assertAll(
                () -> assertEquals(Messages.API_UNREACHABLE, view.getStatusText()),
                () -> assertEquals(Messages.AQI_PLACEHOLDER, view.getAqiText()),
                () -> assertEquals("", view.getAdviceText()));
    }

    @Test
    void onDistrictSelected_apiFailureAfterSuccess_showsErrorAndLastKnownReading() {
        boolean[] failNext = {false};
        AirQualityApiClient flaky = district -> {
            if (failNext[0]) throw new ApiException(Messages.API_SERVER_PROBLEM, SERVICE_UNAVAILABLE);
            return TestData.reading(GOOD_AQI);
        };
        AirQualityController controller = controllerWith(flaky);
        controller.onDistrictSelected(TestData.CENTRAL, UserGroup.GENERAL_PUBLIC);
        failNext[0] = true;
        controller.onDistrictSelected(TestData.CENTRAL, UserGroup.GENERAL_PUBLIC);
        assertAll(
                () -> assertTrue(view.getStatusText().contains(Messages.API_SERVER_PROBLEM)),
                () -> assertTrue(view.getStatusText().contains("last known data")),
                () -> assertEquals("30", view.getAqiText()));
    }

    @Test
    void onReportSubmitted_validDescription_storesReportAndConfirms() {
        controllerWith(sample).onReportSubmitted(TestData.CENTRAL, ReportCategory.OPEN_BURNING,
                "Smoke from open burning");
        assertAll(
                () -> assertEquals(1, reports.findByDistrict("central").size()),
                () -> assertEquals(ReportCategory.OPEN_BURNING, reports.findByDistrict("central").get(0).getCategory()),
                () -> assertTrue(view.getStatusText().contains("R-1")));
    }

    @Test
    void onReportSubmitted_blankDescription_showsFriendlyMessageAndStoresNothing() {
        controllerWith(sample).onReportSubmitted(TestData.CENTRAL, ReportCategory.SMOG, "  ");
        assertAll(
                () -> assertTrue(reports.findByDistrict("central").isEmpty()),
                () -> assertEquals(String.format(Messages.INVALID_REPORT, Constants.MAX_REPORT_LENGTH),
                        view.getStatusText()));
    }
}
