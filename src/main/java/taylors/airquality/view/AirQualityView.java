package taylors.airquality.view;

import taylors.airquality.model.ActivityAdvice;
import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.District;
import taylors.airquality.model.Park;
import taylors.airquality.model.UserGroup;
import taylors.airquality.util.Messages;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Locale;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/** MVC view: shows readings, advice, parks and messages; holds no business logic. */
public class AirQualityView extends JPanel {
    private static final String REFRESH_LABEL = "Check air quality";
    private static final String REPORT_LABEL = "Submit report";
    private static final String REPORT_HINT = "Describe what you see or smell";
    private static final int REPORT_FIELD_COLUMNS = 30;
    private static final int RESULT_ROWS = 14;
    private static final int RESULT_COLUMNS = 60;

    private final JComboBox<District> districtSelector;
    private final JComboBox<UserGroup> groupSelector = new JComboBox<>(UserGroup.values());
    private final JTextArea resultArea = new JTextArea(RESULT_ROWS, RESULT_COLUMNS);
    private final JButton refreshButton = new JButton(REFRESH_LABEL);
    private final JTextField reportField = new JTextField(REPORT_FIELD_COLUMNS);
    private final JButton reportButton = new JButton(REPORT_LABEL);

    /** Builds the screen for the given districts. */
    public AirQualityView(List<District> districts) {
        super(new BorderLayout());
        districtSelector = new JComboBox<>(districts.toArray(new District[0]));
        resultArea.setEditable(false);
        reportField.setToolTipText(REPORT_HINT);
        add(buildTopBar(), BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);
        add(buildReportBar(), BorderLayout.SOUTH);
    }

    private JPanel buildTopBar() {
        JPanel bar = new JPanel();
        bar.add(districtSelector);
        bar.add(groupSelector);
        bar.add(refreshButton);
        return bar;
    }

    private JPanel buildReportBar() {
        JPanel bar = new JPanel();
        bar.add(reportField);
        bar.add(reportButton);
        return bar;
    }

    /** Shows the measured values and category. */
    public void showReading(AirQualityReading reading) {
        appendLine(String.format(Locale.ROOT, Messages.READING_FORMAT, reading.getDistrict().getName(),
                reading.getAqi(), reading.getCategory(), reading.getPm25(), reading.getPm10(),
                reading.getTimestamp()));
    }

    /** Shows the advice text. */
    public void showAdvice(ActivityAdvice advice) {
        appendLine(advice.getMessage());
    }

    /** Shows the recommended parks, or a note when there are none. */
    public void showParks(List<Park> parks) {
        if (parks.isEmpty()) {
            appendLine(Messages.NO_PARKS);
            return;
        }
        appendLine(Messages.PARKS_HEADER);
        parks.forEach(park -> appendLine(" - " + park.getName()));
    }

    /** Shows a user-friendly error. */
    public void showError(String message) {
        appendLine(Messages.ERROR_PREFIX + message);
    }

    /** Shows an informational message. */
    public void showMessage(String message) {
        appendLine(message);
    }

    /** Empties the result area. */
    public void clearResults() {
        resultArea.setText("");
    }

    /** Empties the report text field. */
    public void clearReportField() {
        reportField.setText("");
    }

    /** Current text of the result area. */
    public String getResultText() {
        return resultArea.getText();
    }

    /** The selected district, or null when none is available. */
    public District getSelectedDistrict() {
        return (District) districtSelector.getSelectedItem();
    }

    /** The selected user group. */
    public UserGroup getSelectedGroup() {
        return (UserGroup) groupSelector.getSelectedItem();
    }

    /** Text typed into the report field. */
    public String getReportText() {
        return reportField.getText();
    }

    /** Registers a listener for the refresh button and for selection changes. */
    public void addRefreshListener(ActionListener listener) {
        refreshButton.addActionListener(listener);
        districtSelector.addActionListener(listener);
        groupSelector.addActionListener(listener);
    }

    /** Registers a listener for the report button. */
    public void addReportListener(ActionListener listener) {
        reportButton.addActionListener(listener);
    }

    private void appendLine(String line) {
        resultArea.append(line + System.lineSeparator());
    }
}
