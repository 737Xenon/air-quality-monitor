package edu.taylors.airquality.model;

import edu.taylors.airquality.util.Validator;

/** A city district, represented by one fixed coordinate. */
public record District(String id, String name, double latitude, double longitude) {
    public District {
        Validator.requireNonBlank(id, "district id");
        Validator.requireNonBlank(name, "district name");
    }
}
