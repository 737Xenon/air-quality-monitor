package taylors.airquality;

import taylors.airquality.api.AirQualityApiClient;
import taylors.airquality.api.OpenMeteoAirQualityClient;
import taylors.airquality.api.SampleAirQualityClient;
import taylors.airquality.controller.AirQualityController;
import taylors.airquality.model.AqiCategory;
import taylors.airquality.model.District;
import taylors.airquality.controller.AlertsController;
import taylors.airquality.controller.ReportsController;
import taylors.airquality.observer.AlertObservers;
import taylors.airquality.observer.CitizenAlertObserver;
import taylors.airquality.observer.DistrictOfficeObserver;
import taylors.airquality.observer.ParkManagerObserver;
import taylors.airquality.observer.SchoolAlertObserver;
import taylors.airquality.repository.DistrictRepository;
import taylors.airquality.service.AdviceService;
import taylors.airquality.service.AirQualityMonitor;
import taylors.airquality.service.CitizenReportService;
import taylors.airquality.service.ParkRecommendationService;
import taylors.airquality.strategy.AsthmaticStrategy;
import taylors.airquality.strategy.ChildrenStrategy;
import taylors.airquality.strategy.ElderlyStrategy;
import taylors.airquality.strategy.GeneralPublicStrategy;
import taylors.airquality.view.AirQualityView;
import taylors.airquality.view.AlertsView;
import taylors.airquality.view.MainView;
import taylors.airquality.view.ReportsView;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/** Application entry point: wires the layers together and opens the window. */
public final class App {
    private static final String SAMPLE_FLAG = "sample";
    private static final int SAMPLE_AQI = 165;
    private static final String WINDOW_TITLE = "Urban Air Quality and Green Space Monitor";

    private App() {
    }

    /** Starts the GUI; pass "sample" to use offline demo data instead of the live API. */
    public static void main(String[] args) {
        List<District> districts = new DistrictRepository().loadFromResource();
        AirQualityMonitor monitor = new AirQualityMonitor(chooseClient(args));
        AlertObservers observers = createObservers();
        observers.all().forEach(monitor::register);
        SwingUtilities.invokeLater(() -> showWindow(buildMainView(districts, monitor, observers)));
    }

    private static AirQualityApiClient chooseClient(String[] args) {
        boolean sample = args.length > 0 && SAMPLE_FLAG.equals(args[0]);
        return sample ? new SampleAirQualityClient(SAMPLE_AQI) : new OpenMeteoAirQualityClient();
    }

    private static AlertObservers createObservers() {
        return new AlertObservers(new CitizenAlertObserver(AqiCategory.UNHEALTHY_FOR_SENSITIVE),
                new SchoolAlertObserver(AqiCategory.UNHEALTHY), new ParkManagerObserver(AqiCategory.UNHEALTHY),
                new DistrictOfficeObserver(AqiCategory.MODERATE));
    }

    private static MainView buildMainView(List<District> districts, AirQualityMonitor monitor,
                                          AlertObservers observers) {
        CitizenReportService reportService = new CitizenReportService();
        AdviceService adviceService = new AdviceService(List.of(new GeneralPublicStrategy(),
                new ChildrenStrategy(), new ElderlyStrategy(), new AsthmaticStrategy()));
        AirQualityView dashboard = new AirQualityView(districts);
        ReportsView reportsView = new ReportsView(districts);
        AlertsView alertsView = new AlertsView();
        new AirQualityController(monitor, adviceService, new ParkRecommendationService(), reportService,
                dashboard);
        ReportsController reports = new ReportsController(districts, reportService, reportsView);
        AlertsController alerts = new AlertsController(districts, monitor, observers, alertsView);
        MainView main = new MainView(dashboard, reportsView, alertsView);
        main.addTabChangeListener(event -> {
            reports.refresh();
            alerts.refresh();
        });
        return main;
    }

    private static void showWindow(MainView content) {
        JFrame frame = new JFrame(WINDOW_TITLE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(content);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
