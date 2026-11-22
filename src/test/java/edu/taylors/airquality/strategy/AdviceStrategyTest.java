package edu.taylors.airquality.strategy;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.taylors.airquality.model.Advice;
import edu.taylors.airquality.model.AirQualityLevel;
import edu.taylors.airquality.util.Messages;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class AdviceStrategyTest {

    @Test
    void adviseFor_childrenAtUnhealthyLevel_recommendsStayingIndoors() {
        Advice advice = new ChildrenAdviceStrategy().adviseFor(AirQualityLevel.UNHEALTHY);
        assertAll(
                () -> assertEquals(Messages.CHILDREN_STAY_INDOORS, advice.text()),
                () -> assertFalse(advice.outdoorsOk()));
    }

    @ParameterizedTest
    @CsvSource({"GOOD,true", "MODERATE,true", "UNHEALTHY_FOR_SENSITIVE,true", "UNHEALTHY,false", "HAZARDOUS,false"})
    void adviseFor_childrenAtEachLevel_setsOutdoorsFlag(AirQualityLevel level, boolean expected) {
        assertEquals(expected, new ChildrenAdviceStrategy().adviseFor(level).outdoorsOk());
    }

    @Test
    void adviseFor_generalPublicAtUnhealthy_stillAllowsOutdoors() {
        assertTrue(new GeneralPublicAdviceStrategy().adviseFor(AirQualityLevel.UNHEALTHY).outdoorsOk());
    }

    @ParameterizedTest
    @CsvSource({"GOOD,true", "MODERATE,true", "UNHEALTHY_FOR_SENSITIVE,false", "HAZARDOUS,false"})
    void adviseFor_elderlyAtEachLevel_setsOutdoorsFlag(AirQualityLevel level, boolean expected) {
        assertEquals(expected, new ElderlyAdviceStrategy().adviseFor(level).outdoorsOk());
    }
}
