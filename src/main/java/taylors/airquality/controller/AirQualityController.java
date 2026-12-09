package taylors.airquality.controller;

import taylors.airquality.api.ApiException;
import taylors.airquality.model.ActivityAdvice;
import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.CitizenReport;
import taylors.airquality.model.District;
import taylors.airquality.model.Park;
import taylors.airquality.model.ReportCategory;
import taylors.airquality.model.UserGroup;
import taylors.airquality.service.AdviceService;
import taylors.airquality.service.AirQualityMonitor;
import taylors.airquality.service.CitizenReportService;
import taylors.airquality.service.ParkRecommendationService;
import taylors.airquality.util.Constants;
import taylors.airquality.util.Messages;
import taylors.airquality.view.AirQualityView;
import java.util.List;
import java.util.concurrent.ExecutionException;
import javax.swing.SwingWorker;

/** MVC controller: validates input, calls the services and tells the view what to show. */
public class AirQualityController {
    private final AirQualityMonitor monitor;
    private final AdviceService adviceService;
    private final ParkRecommendationService parkService;
    private final CitizenReportService reportService;
    private final AirQualityView view;

    private record Outcome(String error, AirQualityReading reading, ActivityAdvice advice, List<Park> parks) {
        void applyTo(AirQualityView view) {
            view.clearResults();
            if (reading != null) {
                view.showReading(reading);
                view.showAdvice(advice);
                view.showParks(parks);
            }
            if (error != null) view.showError(error);
        }
    }

    /** Creates the controller and connects it to the view's buttons. */
    public AirQualityController(AirQualityMonitor monitor, AdviceService adviceService,
                                ParkRecommendationService parkService, CitizenReportService reportService,
                                AirQualityView view) {
        this.monitor = monitor;
        this.adviceService = adviceService;
        this.parkService = parkService;
        this.reportService = reportService;
        this.view = view;
        view.showSource(monitor.getSourceName());
        view.addRefreshListener(event -> refreshInBackground());
        view.addReportListener(event -> onReportSubmitted(view.getSelectedDistrict(),
                view.getSelectedReportCategory(), view.getReportText()));
    }

    /** Fetches the district's air quality and shows reading, advice and parks (or a friendly error). */
    public void onDistrictSelected(District district, UserGroup group) {
        if (district == null) {
            view.showError(Messages.SELECT_DISTRICT);
            return;
        }
        compute(district, group).applyTo(view);
    }

    /** Validates and stores a citizen report and confirms or explains the problem. */
    public void onReportSubmitted(District district, ReportCategory category, String description) {
        if (district == null) {
            view.showError(Messages.SELECT_DISTRICT);
            return;
        }
        try {
            CitizenReport report = reportService.submit(district, category, description);
            view.showMessage(String.format(Messages.REPORT_SAVED_FORMAT, report.getId(), district.getName()));
            view.clearReportField();
        } catch (IllegalArgumentException e) {
            view.showError(String.format(Messages.INVALID_REPORT, Constants.MAX_REPORT_LENGTH));
        }
    }

    private void refreshInBackground() {
        District district = view.getSelectedDistrict();
        if (district == null) {
            view.showError(Messages.SELECT_DISTRICT);
            return;
        }
        view.showMessage(Messages.STATUS_CHECKING);
        view.setCheckEnabled(false);
        startWorker(district, view.getSelectedGroup());
    }

    private void startWorker(District district, UserGroup group) {
        new SwingWorker<Outcome, Void>() {
            @Override
            protected Outcome doInBackground() {
                return compute(district, group);
            }

            @Override
            protected void done() {
                showWhenReady(this);
            }
        }.execute();
    }

    private void showWhenReady(SwingWorker<Outcome, Void> worker) {
        try {
            worker.get().applyTo(view);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            view.showError(Messages.UNEXPECTED_ERROR);
        } finally {
            view.setCheckEnabled(true);
        }
    }

    private Outcome compute(District district, UserGroup group) {
        try {
            return build(monitor.refresh(district), group, null);
        } catch (ApiException e) {
            return monitor.getLastKnownReading(district)
                    .map(last -> build(last, group, staleMessage(e, last)))
                    .orElseGet(() -> new Outcome(e.getMessage(), null, null, List.of()));
        }
    }

    private Outcome build(AirQualityReading reading, UserGroup group, String error) {
        ActivityAdvice advice = adviceService.getAdvice(group, reading);
        List<Park> parks = advice.isOutdoorSafe() ? parkService.recommend(reading.getDistrict()) : List.of();
        return new Outcome(error, reading, advice, parks);
    }

    private String staleMessage(ApiException error, AirQualityReading last) {
        return error.getMessage() + " " + String.format(Messages.LAST_KNOWN_FORMAT, last.getTimestamp());
    }
}
