package taylors.airquality.repository;

import com.google.gson.Gson;
import taylors.airquality.model.District;
import taylors.airquality.model.Park;
import taylors.airquality.util.Constants;
import taylors.airquality.util.Messages;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/** Loads the districts and their parks from the bundled districts.json resource. */
public class DistrictRepository {

    record ParkData(String name, double latitude, double longitude, List<String> facilities) {
    }

    record DistrictData(String id, String name, double latitude, double longitude, List<ParkData> parks) {
    }

    /** Reads all districts from the classpath resource; throws IllegalStateException if it is missing. */
    public List<District> loadFromResource() {
        try (InputStream stream = DistrictRepository.class.getResourceAsStream(Constants.DISTRICTS_RESOURCE)) {
            if (stream == null) throw new IllegalStateException(Messages.DISTRICTS_MISSING);
            return parse(new InputStreamReader(stream, StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new IllegalStateException(Messages.DISTRICTS_MISSING, e);
        }
    }

    List<District> parse(Reader reader) {
        DistrictData[] data = new Gson().fromJson(reader, DistrictData[].class);
        return Arrays.stream(data).map(this::toDistrict).toList();
    }

    private District toDistrict(DistrictData data) {
        List<Park> parks = data.parks().stream()
                .map(park -> new Park(park.name(), park.latitude(), park.longitude(),
                        park.facilities() == null ? List.of() : park.facilities()))
                .toList();
        return new District(data.id(), data.name(), data.latitude(), data.longitude(), parks);
    }
}
