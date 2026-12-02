package taylors.airquality.strategy;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import taylors.airquality.TestData;
import taylors.airquality.model.ActivityAdvice;
import taylors.airquality.util.Messages;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class AdviceStrategyTest {

    @ParameterizedTest
    @CsvSource({"0,true", "150,true", "151,false", "300,false"})
    void advise_generalPublicAtVariousAqi_setsOutdoorSafeFlag(int aqi, boolean expected) {
        assertEquals(expected, new GeneralPublicStrategy().advise(TestData.reading(aqi)).isOutdoorSafe());
    }

    @ParameterizedTest
    @CsvSource({"50,true", "100,true", "101,false", "165,false"})
    void advise_childrenAtVariousAqi_setsOutdoorSafeFlag(int aqi, boolean expected) {
        assertEquals(expected, new ChildrenStrategy().advise(TestData.reading(aqi)).isOutdoorSafe());
    }

    @ParameterizedTest
    @CsvSource({"50,true", "51,false"})
    void advise_asthmaticAtVariousAqi_setsOutdoorSafeFlag(int aqi, boolean expected) {
        assertEquals(expected, new AsthmaticStrategy().advise(TestData.reading(aqi)).isOutdoorSafe());
    }

    @Test
    void advise_childrenAtUnhealthyLevel_recommendsStayingIndoors() {
        ActivityAdvice advice = new ChildrenStrategy().advise(TestData.reading(165));
        assertAll(
                () -> assertEquals(Messages.CHILDREN_AVOID, advice.getMessage()),
                () -> assertFalse(advice.isOutdoorSafe()));
    }

}
