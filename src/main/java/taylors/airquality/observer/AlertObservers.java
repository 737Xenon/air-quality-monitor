package taylors.airquality.observer;

import java.util.List;

/** The four audience observers, grouped so they can be registered and displayed together. */
public record AlertObservers(CitizenAlertObserver citizens, SchoolAlertObserver schools,
                             ParkManagerObserver parks, DistrictOfficeObserver office) {

    /** Every observer as the common interface, for registration with the monitor. */
    public List<PollutionAlertObserver> all() {
        return List.of(citizens, schools, parks, office);
    }
}
