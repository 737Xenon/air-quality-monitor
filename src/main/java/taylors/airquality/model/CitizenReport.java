package taylors.airquality.model;

import taylors.airquality.util.Constants;
import taylors.airquality.util.Validator;
import java.time.LocalDateTime;
import java.util.Objects;

/** A pollution observation submitted by a resident. */
public final class CitizenReport {
    private final String id;
    private final District district;
    private final String description;
    private final LocalDateTime submittedAt;

    /** Creates a report; the description must be non-blank and within the length limit. */
    public CitizenReport(String id, District district, String description, LocalDateTime submittedAt) {
        this.id = Validator.requireNonBlank(id, "report id");
        this.district = Objects.requireNonNull(district, "district");
        this.description = Validator.requireWithinLength(description, "description", Constants.MAX_REPORT_LENGTH);
        this.submittedAt = Objects.requireNonNull(submittedAt, "submittedAt");
    }

    /** Report id. */
    public String getId() {
        return id;
    }

    /** District the report is about. */
    public District getDistrict() {
        return district;
    }

    /** What the resident observed. */
    public String getDescription() {
        return description;
    }

    /** When the report was submitted. */
    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }
}
