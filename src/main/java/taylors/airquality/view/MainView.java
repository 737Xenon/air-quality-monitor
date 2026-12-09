package taylors.airquality.view;

import javax.swing.JTabbedPane;
import javax.swing.event.ChangeListener;

/** MVC view: hosts the dashboard, citizen reports and alerts screens as tabs. */
public class MainView extends JTabbedPane {
    private static final String DASHBOARD_TAB = "Dashboard";
    private static final String REPORTS_TAB = "Citizen reports";
    private static final String ALERTS_TAB = "Alerts";

    /** Builds the tabbed window content from the three screens. */
    public MainView(AirQualityView dashboard, ReportsView reports, AlertsView alerts) {
        addTab(DASHBOARD_TAB, dashboard);
        addTab(REPORTS_TAB, reports);
        addTab(ALERTS_TAB, alerts);
    }

    /** Registers a listener that fires whenever another tab is selected. */
    public void addTabChangeListener(ChangeListener listener) {
        addChangeListener(listener);
    }
}
