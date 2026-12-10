package taylors.airquality.controller;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import taylors.airquality.TestData;
import taylors.airquality.api.AirQualityApiClient;
import taylors.airquality.api.ApiException;
import taylors.airquality.model.AqiCategory;
import taylors.airquality.observer.AlertObservers;
import taylors.airquality.observer.CitizenAlertObserver;
import taylors.airquality.observer.DistrictOfficeObserver;
import taylors.airquality.observer.ParkManagerObserver;
import taylors.airquality.observer.SchoolAlertObserver;
import taylors.airquality.service.AirQualityMonitor;
import taylors.airquality.util.Messages;
import taylors.airquality.view.AlertsView;
import java.util.List;
import org.junit.jupiter.api.Test;

class AlertsControllerTest {
    private static final int UNHEALTHY_AQI = 165;

    @Test
    void scanAllDistricts_oneDistrictFails_countsFailureAndShowsAlertsOfTheRest() {
        AirQualityApiClient client = district -> {
            if (district.equals(TestData.NORTH)) throw new ApiException(Messages.API_UNREACHABLE, 0);
            return TestData.reading(district, UNHEALTHY_AQI);
        };
        AirQualityMonitor monitor = new AirQualityMonitor(client);
        AlertObservers observers = new AlertObservers(new CitizenAlertObserver(AqiCategory.UNHEALTHY_FOR_SENSITIVE),
                new SchoolAlertObserver(AqiCategory.UNHEALTHY), new ParkManagerObserver(AqiCategory.UNHEALTHY),
                new DistrictOfficeObserver(AqiCategory.MODERATE));
        observers.all().forEach(monitor::register);
        AlertsView view = new AlertsView();
        AlertsController controller = new AlertsController(List.of(TestData.CENTRAL, TestData.NORTH), monitor,
                observers, view);

        int failures = controller.scanAllDistricts();
        controller.refresh();

        assertAll(
                () -> assertEquals(1, failures),
                () -> assertEquals(4, view.getRowCount()),
                () -> assertEquals(Messages.AUDIENCE_RESIDENTS, view.getAudienceAt(0)),
                () -> assertEquals(String.format(Messages.ALERT_COUNT_FORMAT, 4), view.getSummaryText()));
    }
}
