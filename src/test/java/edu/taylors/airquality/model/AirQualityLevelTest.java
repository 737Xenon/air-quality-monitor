package edu.taylors.airquality.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class AirQualityLevelTest {

    @ParameterizedTest
    @CsvSource({"0,GOOD", "50,GOOD", "51,MODERATE", "100,MODERATE", "101,UNHEALTHY_FOR_SENSITIVE",
            "150,UNHEALTHY_FOR_SENSITIVE", "151,UNHEALTHY", "200,UNHEALTHY", "201,VERY_UNHEALTHY",
            "300,VERY_UNHEALTHY", "301,HAZARDOUS"})
    void fromAqi_boundaryValues_returnsExpectedLevel(int aqi, AirQualityLevel expected) {
        assertEquals(expected, AirQualityLevel.fromAqi(aqi));
    }

    @Test
    void fromAqi_negativeValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> AirQualityLevel.fromAqi(-1));
    }

    @Test
    void isAtLeast_worseLevel_returnsTrue() {
        assertTrue(AirQualityLevel.UNHEALTHY.isAtLeast(AirQualityLevel.MODERATE));
    }

    @Test
    void isAtLeast_betterLevel_returnsFalse() {
        assertFalse(AirQualityLevel.GOOD.isAtLeast(AirQualityLevel.MODERATE));
    }
}
