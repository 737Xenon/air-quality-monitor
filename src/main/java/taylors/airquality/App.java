package taylors.airquality;

import taylors.airquality.api.AirQualityApiClient;
import taylors.airquality.api.OpenMeteoAirQualityClient;
import taylors.airquality.api.SampleAirQualityClient;
import taylors.airquality.controller.AirQualityController;
import taylors.airquality.model.AqiCategory;
import taylors.airquality.model.District;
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
        registerObservers(monitor);
        SwingUtilities.invokeLater(() -> showWindow(districts, monitor));
    }

    private static AirQualityApiClient chooseClient(String[] args) {
        boolean sample = args.length > 0 && SAMPLE_FLAG.equals(args[0]);
        return sample ? new SampleAirQualityClient(SAMPLE_AQI) : new OpenMeteoAirQualityClient();
    }

    private static void registerObservers(AirQualityMonitor monitor) {
        monitor.register(new CitizenAlertObserver(AqiCategory.UNHEALTHY_FOR_SENSITIVE));
        monitor.register(new SchoolAlertObserver(AqiCategory.UNHEALTHY));
        monitor.register(new ParkManagerObserver(AqiCategory.UNHEALTHY));
        monitor.register(new DistrictOfficeObserver(AqiCategory.MODERATE));
    }

    private static void showWindow(List<District> districts, AirQualityMonitor monitor) {
        AirQualityView view = new AirQualityView(districts);
        AdviceService adviceService = new AdviceService(List.of(new GeneralPublicStrategy(),
                new ChildrenStrategy(), new ElderlyStrategy(), new AsthmaticStrategy()));
        new AirQualityController(monitor, adviceService, new ParkRecommendationService(),
                new CitizenReportService(), view);
        JFrame frame = new JFrame(WINDOW_TITLE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(view);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
