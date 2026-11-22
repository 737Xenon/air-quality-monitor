package edu.taylors.airquality.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ValidatorTest {

    @Test
    void requireNonBlank_blankText_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Validator.requireNonBlank("   ", "name"));
    }

    @Test
    void requireWithinLength_tooLongText_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> Validator.requireWithinLength("abcdef", "text", 3));
    }

    @Test
    void requireInRange_valueOutsideRange_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> Validator.requireInRange(Constants.MAX_AQI + 1, "threshold", 0, Constants.MAX_AQI));
    }

    @Test
    void requireInRange_valueOnUpperBound_returnsValue() {
        assertEquals(Constants.MAX_AQI, Validator.requireInRange(Constants.MAX_AQI, "threshold", 0, Constants.MAX_AQI));
    }
}
