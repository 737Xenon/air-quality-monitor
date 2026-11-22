package edu.taylors.airquality.model;

import edu.taylors.airquality.util.Constants;
import edu.taylors.airquality.util.Validator;
import java.time.Instant;
import java.util.Objects;

/** A pollution observation submitted by a resident. */
public record CitizenReport(District district, ReportCategory category, String description, Instant timestamp) {
    public CitizenReport {
        Objects.requireNonNull(district, "district");
        Objects.requireNonNull(category, "category");
        Objects.requireNonNull(timestamp, "timestamp");
        Validator.requireWithinLength(description, "description", Constants.MAX_REPORT_LENGTH);
    }
}
