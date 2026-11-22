package edu.taylors.airquality.model;

import edu.taylors.airquality.util.Validator;
import java.util.List;

/** A green space that can be recommended for outdoor activity. */
public record Park(String name, double latitude, double longitude, List<String> facilities) {
    public Park {
        Validator.requireNonBlank(name, "park name");
        facilities = List.copyOf(facilities);
    }
}
