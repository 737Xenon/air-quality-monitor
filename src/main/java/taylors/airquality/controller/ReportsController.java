package taylors.airquality.controller;

import taylors.airquality.model.District;
import taylors.airquality.service.CitizenReportService;
import taylors.airquality.view.ReportsView;
import java.util.List;

/** MVC controller: loads reports for the selected district filter into the reports screen. */
public class ReportsController {
    private static final int ALL_DISTRICTS_INDEX = 0;

    private final List<District> districts;
    private final CitizenReportService reportService;
    private final ReportsView view;

    /** Creates the controller and connects it to the view. */
    public ReportsController(List<District> districts, CitizenReportService reportService, ReportsView view) {
        this.districts = districts;
        this.reportService = reportService;
        this.view = view;
        view.addRefreshListener(event -> refresh());
    }

    /** Shows all reports, or only those of the selected district. */
    public void refresh() {
        int selected = view.getSelectedFilterIndex();
        if (selected <= ALL_DISTRICTS_INDEX) {
            view.showReports(reportService.findAll());
            return;
        }
        view.showReports(reportService.findByDistrict(districts.get(selected - 1).getId()));
    }
}
