package taylors.airquality.service;

import taylors.airquality.model.CitizenReport;
import taylors.airquality.model.District;
import taylors.airquality.model.ReportCategory;
import taylors.airquality.util.Constants;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/** Stores and looks up citizen pollution reports. */
public class CitizenReportService {
    private final List<CitizenReport> reports = new CopyOnWriteArrayList<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    /** Validates and stores a new report; throws IllegalArgumentException for a bad description. */
    public CitizenReport submit(District district, ReportCategory category, String description) {
        String id = Constants.REPORT_ID_PREFIX + nextId.getAndIncrement();
        CitizenReport report = new CitizenReport(id, district, category, description, LocalDateTime.now());
        reports.add(report);
        return report;
    }

    /** Every report submitted so far, oldest first. */
    public List<CitizenReport> findAll() {
        return List.copyOf(reports);
    }

    /** All reports submitted for the given district id. */
    public List<CitizenReport> findByDistrict(String districtId) {
        return reports.stream()
                .filter(report -> report.getDistrict().getId().equals(districtId))
                .toList();
    }
}
