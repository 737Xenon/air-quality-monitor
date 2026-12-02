package taylors.airquality.observer;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import taylors.airquality.TestData;
import taylors.airquality.model.AqiCategory;
import org.junit.jupiter.api.Test;

class ObserverTest {
    private static final int UNHEALTHY_AQI = 165;

    @Test
    void onThresholdExceeded_citizenObserver_recordsAlertWithDistrictAndAqi() {
        CitizenAlertObserver observer = new CitizenAlertObserver(AqiCategory.UNHEALTHY);
        observer.onThresholdExceeded(TestData.CENTRAL, TestData.reading(UNHEALTHY_AQI));
        assertAll(
                () -> assertEquals(1, observer.getAlerts().size()),
                () -> assertTrue(observer.getAlerts().get(0).contains("Central District")),
                () -> assertTrue(observer.getAlerts().get(0).contains("165")),
                () -> assertTrue(observer.getAlerts().get(0).contains("UNHEALTHY")));
    }

    @Test
    void onThresholdExceeded_districtOffice_logsCategoryAndTimestamp() {
        DistrictOfficeObserver observer = new DistrictOfficeObserver(AqiCategory.MODERATE);
        observer.onThresholdExceeded(TestData.CENTRAL, TestData.reading(UNHEALTHY_AQI));
        assertAll(
                () -> assertEquals(1, observer.getLog().size()),
                () -> assertTrue(observer.getLog().get(0).contains("UNHEALTHY")),
                () -> assertTrue(observer.getLog().get(0).contains(TestData.MEASURED_AT.toString())));
    }

    @Test
    void onThresholdExceeded_schoolAndParkObservers_recordNoticesForTheDistrict() {
        SchoolAlertObserver schools = new SchoolAlertObserver(AqiCategory.UNHEALTHY);
        ParkManagerObserver parks = new ParkManagerObserver(AqiCategory.UNHEALTHY);
        schools.onThresholdExceeded(TestData.CENTRAL, TestData.reading(UNHEALTHY_AQI));
        parks.onThresholdExceeded(TestData.CENTRAL, TestData.reading(UNHEALTHY_AQI));
        assertAll(
                () -> assertTrue(schools.getNotices().get(0).contains("indoors")),
                () -> assertTrue(parks.getNotices().get(0).contains("Central District")),
                () -> assertEquals(AqiCategory.UNHEALTHY, schools.getThreshold()));
    }
}
