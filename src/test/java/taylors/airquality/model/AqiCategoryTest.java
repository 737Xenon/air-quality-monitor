package taylors.airquality.model;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class AqiCategoryTest {

    @ParameterizedTest
    @CsvSource({"0,GOOD", "50,GOOD", "51,MODERATE", "100,MODERATE", "101,UNHEALTHY_FOR_SENSITIVE",
            "150,UNHEALTHY_FOR_SENSITIVE", "151,UNHEALTHY", "200,UNHEALTHY", "201,VERY_UNHEALTHY",
            "300,VERY_UNHEALTHY", "301,HAZARDOUS", "500,HAZARDOUS"})
    void fromValue_boundaryValues_returnsExpectedCategory(int aqi, AqiCategory expected) {
        assertEquals(expected, AqiCategory.fromValue(aqi));
    }

    @Test
    void fromValue_negativeValue_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> AqiCategory.fromValue(-1));
    }

    @Test
    void isAtLeast_worseSameAndBetterCategory_returnsExpectedFlags() {
        assertAll(
                () -> assertTrue(AqiCategory.UNHEALTHY.isAtLeast(AqiCategory.MODERATE)),
                () -> assertTrue(AqiCategory.MODERATE.isAtLeast(AqiCategory.MODERATE)),
                () -> assertFalse(AqiCategory.GOOD.isAtLeast(AqiCategory.MODERATE)));
    }
}
