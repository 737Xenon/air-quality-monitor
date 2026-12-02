package taylors.airquality.service;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import taylors.airquality.TestData;
import taylors.airquality.model.UserGroup;
import taylors.airquality.strategy.AdviceStrategy;
import taylors.airquality.strategy.AsthmaticStrategy;
import taylors.airquality.strategy.ChildrenStrategy;
import taylors.airquality.strategy.ElderlyStrategy;
import taylors.airquality.strategy.GeneralPublicStrategy;
import taylors.airquality.util.Messages;
import java.util.List;
import org.junit.jupiter.api.Test;

class AdviceServiceTest {
    private final AdviceService service = new AdviceService(List.of(new GeneralPublicStrategy(),
            new ChildrenStrategy(), new ElderlyStrategy(), new AsthmaticStrategy()));

    @Test
    void getAdvice_everyGroup_returnsAdviceFromMatchingStrategy() {
        assertAll(
                () -> assertEquals(Messages.GENERAL_SAFE, service.getAdvice(UserGroup.GENERAL_PUBLIC, TestData.reading(30)).getMessage()),
                () -> assertEquals(Messages.CHILDREN_SAFE, service.getAdvice(UserGroup.CHILDREN, TestData.reading(30)).getMessage()),
                () -> assertEquals(Messages.ELDERLY_SAFE, service.getAdvice(UserGroup.ELDERLY, TestData.reading(30)).getMessage()),
                () -> assertEquals(Messages.ASTHMATIC_SAFE, service.getAdvice(UserGroup.ASTHMATIC, TestData.reading(30)).getMessage()));
    }

    @Test
    void constructor_missingStrategyForGroup_throwsIllegalArgumentException() {
        List<AdviceStrategy> incomplete = List.of(new ChildrenStrategy());
        assertThrows(IllegalArgumentException.class, () -> new AdviceService(incomplete));
    }
}
