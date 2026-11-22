package edu.taylors.airquality.observer;

import edu.taylors.airquality.model.AirQualityLevel;
import edu.taylors.airquality.model.AudienceGroup;
import edu.taylors.airquality.model.District;
import edu.taylors.airquality.strategy.AdviceStrategy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** A resident, parent or carer who receives alerts for one district, with advice for their group. */
public class Subscriber implements PollutionAlertObserver {
    private final String name;
    private final String contact;
    private final AudienceGroup group;
    private final District district;
    private final AdviceStrategy strategy;
    private final List<String> inbox = new ArrayList<>();

    /** Creates a subscriber bound to one district and one advice strategy. */
    public Subscriber(String name, String contact, AudienceGroup group, District district, AdviceStrategy strategy) {
        this.name = name;
        this.contact = contact;
        this.group = group;
        this.district = district;
        this.strategy = strategy;
    }

    @Override
    public void onThresholdExceeded(District alertDistrict, AirQualityLevel level) {
        if (!district.equals(alertDistrict)) return;
        inbox.add(String.format("[%s] %s: %s", alertDistrict.name(), level, strategy.adviseFor(level).text()));
    }

    /** Messages received so far. */
    public List<String> getInbox() {
        return Collections.unmodifiableList(inbox);
    }

    /** Subscriber name. */
    public String getName() {
        return name;
    }

    /** Contact address used for notifications. */
    public String getContact() {
        return contact;
    }

    /** Audience group of this subscriber. */
    public AudienceGroup getGroup() {
        return group;
    }
}
