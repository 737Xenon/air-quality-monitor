package taylors.airquality.repository;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import taylors.airquality.model.District;
import java.io.StringReader;
import java.util.List;
import org.junit.jupiter.api.Test;

class DistrictRepositoryTest {
    private static final int EXPECTED_DISTRICTS = 3;
    private final DistrictRepository repository = new DistrictRepository();

    @Test
    void loadFromResource_bundledFile_returnsThreeDistrictsWithParks() {
        List<District> districts = repository.loadFromResource();
        assertAll(
                () -> assertEquals(EXPECTED_DISTRICTS, districts.size()),
                () -> assertFalse(districts.get(0).getParks().isEmpty()),
                () -> assertEquals("central", districts.get(0).getId()));
    }

    @Test
    void parse_districtWithBlankName_throwsIllegalArgumentException() {
        String json = "[{\"id\":\"x\",\"name\":\" \",\"latitude\":1.0,\"longitude\":2.0,\"parks\":[]}]";
        assertThrows(IllegalArgumentException.class, () -> repository.parse(new StringReader(json)));
    }
}
