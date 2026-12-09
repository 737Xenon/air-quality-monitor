package taylors.airquality.controller;

import taylors.airquality.api.ApiException;
import taylors.airquality.model.District;
import taylors.airquality.observer.AlertObservers;
import taylors.airquality.service.AirQualityMonitor;
import taylors.airquality.util.Messages;
import taylors.airquality.view.AlertsView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import javax.swing.SwingWorker;

/** MVC controller: shows observer alerts and can scan every district to generate new ones. */
public class AlertsController {
    private final List<District> districts;
    private final AirQualityMonitor monitor;
    private final AlertObservers observers;
    private final AlertsView view;

    /** Creates the controller and connects it to the view's buttons. */
    public AlertsController(List<District> districts, AirQualityMonitor monitor, AlertObservers observers,
                            AlertsView view) {
        this.districts = districts;
        this.monitor = monitor;
        this.observers = observers;
        this.view = view;
        view.addRefreshListener(event -> refresh());
        view.addScanListener(event -> scanInBackground());
    }

    /** Reloads the alert history from the observers. */
    public void refresh() {
        Map<String, List<String>> alerts = new LinkedHashMap<>();
        alerts.put(Messages.AUDIENCE_RESIDENTS, observers.citizens().getAlerts());
        alerts.put(Messages.AUDIENCE_SCHOOLS, observers.schools().getNotices());
        alerts.put(Messages.AUDIENCE_PARK_MANAGERS, observers.parks().getNotices());
        alerts.put(Messages.AUDIENCE_DISTRICT_OFFICE, observers.office().getLog());
        view.showAlerts(alerts);
    }

    /** Checks every district once and returns how many could not be checked. */
    public int scanAllDistricts() {
        int failures = 0;
        for (District district : districts) {
            try {
                monitor.refresh(district);
            } catch (ApiException e) {
                failures++;
            }
        }
        return failures;
    }

    private void scanInBackground() {
        view.setScanEnabled(false);
        view.showStatus(Messages.SCAN_RUNNING);
        new SwingWorker<Integer, Void>() {
            @Override
            protected Integer doInBackground() {
                return scanAllDistricts();
            }

            @Override
            protected void done() {
                showWhenReady(this);
            }
        }.execute();
    }

    private void showWhenReady(SwingWorker<Integer, Void> worker) {
        try {
            int failures = worker.get();
            refresh();
            view.showStatus(String.format(Messages.SCAN_DONE_FORMAT, districts.size(), failures));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            view.showStatus(Messages.UNEXPECTED_ERROR);
        } finally {
            view.setScanEnabled(true);
        }
    }
}
