package taylors.airquality.view;

import taylors.airquality.model.ActivityAdvice;
import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.District;
import taylors.airquality.model.Park;
import taylors.airquality.model.ReportCategory;
import taylors.airquality.model.UserGroup;
import taylors.airquality.util.Messages;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

/** MVC view: one dashboard screen that shows readings, advice, parks and a report form; holds no business logic. */
public class AirQualityView extends JPanel {
    private static final String TITLE = "Urban Air Quality & Green Space Monitor";
    private static final String SUBTITLE = "District air-quality information, activity advice and community reports";
    private static final String DISTRICT_LABEL = "District";
    private static final String GROUP_LABEL = "Audience group";
    private static final String CHECK_LABEL = "Check air quality";
    private static final String ASSESSMENT_TITLE = "Assessment";
    private static final String ADVICE_TITLE = "Personalised activity advice";
    private static final String PARKS_TITLE = "Nearby parks";
    private static final String REPORT_TITLE = "Citizen pollution report";
    private static final String REPORT_LABEL = "Submit report";
    private static final String REPORT_HINT = "Describe what you see or smell";
    private static final String DEFAULT_SOURCE = "air-quality service";
    private static final DateTimeFormatter UPDATED_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'");

    private static final Color BACKGROUND = new Color(0xF2F6FA);
    private static final Color CARD = Color.WHITE;
    private static final Color BORDER = new Color(0xC9D3DC);
    private static final Color ACCENT = new Color(0x1F6F8B);
    private static final Color ERROR_COLOR = new Color(0xB00020);
    private static final Color STATUS_COLOR = new Color(0x2E3B45);
    private static final String FONT_FAMILY = Font.SANS_SERIF;
    private static final int TITLE_SIZE = 22;
    private static final int SUBTITLE_SIZE = 12;
    private static final int AQI_SIZE = 56;
    private static final int CATEGORY_SIZE = 14;
    private static final int BODY_SIZE = 14;
    private static final int GAP = 10;
    private static final int PAGE_PADDING = 16;
    private static final int CARD_PADDING = 10;
    private static final int PAGE_WIDTH = 900;
    private static final int PAGE_HEIGHT = 620;
    private static final int AQI_PANEL_WIDTH = 260;
    private static final int FIELD_COLUMNS = 18;

    private final JComboBox<District> districtSelector;
    private final JComboBox<UserGroup> groupSelector = new JComboBox<>(UserGroup.values());
    private final JButton checkButton = new JButton(CHECK_LABEL);
    private final JPanel airQualityPanel = new JPanel(new BorderLayout());
    private final JLabel aqiLabel = new JLabel(Messages.AQI_PLACEHOLDER, SwingConstants.CENTER);
    private final JLabel categoryLabel = new JLabel(Messages.SELECT_DISTRICT_PROMPT, SwingConstants.CENTER);
    private final JTextArea adviceArea = readOnlyArea();
    private final JTextArea parksArea = readOnlyArea();
    private final JComboBox<ReportCategory> reportCategorySelector = new JComboBox<>(ReportCategory.values());
    private final JTextField reportField = new JTextField(FIELD_COLUMNS);
    private final JButton reportButton = new JButton(REPORT_LABEL);
    private final JLabel statusLabel = new JLabel(Messages.STATUS_READY);
    private String sourceName = DEFAULT_SOURCE;

    /** Builds the screen for the given districts. */
    public AirQualityView(List<District> districts) {
        super(new BorderLayout(GAP, GAP));
        districtSelector = new JComboBox<>(districts.toArray(new District[0]));
        setBackground(BACKGROUND);
        setBorder(new EmptyBorder(PAGE_PADDING, PAGE_PADDING, PAGE_PADDING, PAGE_PADDING));
        setPreferredSize(new Dimension(PAGE_WIDTH, PAGE_HEIGHT));
        reportField.setToolTipText(REPORT_HINT);
        aqiLabel.setFont(font(Font.BOLD, AQI_SIZE));
        aqiLabel.setForeground(ACCENT);
        categoryLabel.setFont(font(Font.BOLD, CATEGORY_SIZE));
        statusLabel.setFont(font(Font.BOLD, SUBTITLE_SIZE));
        statusLabel.setForeground(STATUS_COLOR);
        add(buildHeader(), BorderLayout.NORTH);
        add(buildBody(), BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
    }

    private JComponent buildHeader() {
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        JLabel title = new JLabel(TITLE);
        title.setFont(font(Font.BOLD, TITLE_SIZE));
        JLabel subtitle = new JLabel(SUBTITLE);
        subtitle.setFont(font(Font.BOLD, SUBTITLE_SIZE));
        subtitle.setForeground(STATUS_COLOR);
        header.add(title);
        header.add(Box.createVerticalStrut(GAP));
        header.add(subtitle);
        return header;
    }

    private JComponent buildBody() {
        JPanel body = new JPanel(new BorderLayout(GAP, GAP));
        body.setOpaque(false);
        body.add(buildTopRow(), BorderLayout.NORTH);
        body.add(buildBottomRow(), BorderLayout.CENTER);
        return body;
    }

    private JComponent buildTopRow() {
        JPanel row = new JPanel(new BorderLayout(GAP, GAP));
        row.setOpaque(false);
        row.add(buildAssessmentCard(), BorderLayout.CENTER);
        airQualityPanel.setBackground(CARD);
        airQualityPanel.setBorder(titledBorder(String.format(Messages.AIR_QUALITY_PANEL_FORMAT, sourceName)));
        airQualityPanel.setPreferredSize(new Dimension(AQI_PANEL_WIDTH, 0));
        airQualityPanel.add(aqiLabel, BorderLayout.CENTER);
        airQualityPanel.add(categoryLabel, BorderLayout.SOUTH);
        row.add(airQualityPanel, BorderLayout.EAST);
        return row;
    }

    private JComponent buildAssessmentCard() {
        JPanel card = card(ASSESSMENT_TITLE, new GridBagLayout());
        addRow(card, 0, DISTRICT_LABEL, districtSelector);
        addRow(card, 1, GROUP_LABEL, groupSelector);
        GridBagConstraints cell = new GridBagConstraints();
        cell.gridx = 1;
        cell.gridy = 2;
        cell.anchor = GridBagConstraints.WEST;
        cell.insets = new Insets(GAP, GAP, 0, 0);
        card.add(checkButton, cell);
        return card;
    }

    private void addRow(JPanel card, int row, String label, JComponent field) {
        GridBagConstraints left = new GridBagConstraints();
        left.gridx = 0;
        left.gridy = row;
        left.anchor = GridBagConstraints.WEST;
        left.insets = new Insets(GAP / 2, 0, GAP / 2, GAP);
        JLabel caption = new JLabel(label);
        caption.setFont(font(Font.BOLD, BODY_SIZE));
        card.add(caption, left);
        GridBagConstraints right = new GridBagConstraints();
        right.gridx = 1;
        right.gridy = row;
        right.weightx = 1;
        right.fill = GridBagConstraints.HORIZONTAL;
        right.insets = new Insets(GAP / 2, 0, GAP / 2, 0);
        card.add(field, right);
    }

    private JComponent buildBottomRow() {
        JPanel row = new JPanel(new GridLayout(1, 2, GAP, GAP));
        row.setOpaque(false);
        JPanel advice = card(ADVICE_TITLE, new BorderLayout());
        advice.add(new JScrollPane(adviceArea), BorderLayout.CENTER);
        JPanel right = new JPanel(new GridLayout(2, 1, GAP, GAP));
        right.setOpaque(false);
        JPanel parks = card(PARKS_TITLE, new BorderLayout());
        parks.add(new JScrollPane(parksArea), BorderLayout.CENTER);
        right.add(parks);
        right.add(buildReportCard());
        row.add(advice);
        row.add(right);
        return row;
    }

    private JComponent buildReportCard() {
        JPanel card = card(REPORT_TITLE, new GridLayout(0, 1, GAP / 2, GAP / 2));
        card.add(reportCategorySelector);
        card.add(reportField);
        card.add(reportButton);
        return card;
    }

    private JPanel card(String title, LayoutManager layout) {
        JPanel card = new JPanel(layout);
        card.setBackground(CARD);
        card.setBorder(titledBorder(title));
        return card;
    }

    private Border titledBorder(String title) {
        TitledBorder titled = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(BORDER), title);
        titled.setTitleFont(font(Font.BOLD, BODY_SIZE));
        return BorderFactory.createCompoundBorder(titled,
                new EmptyBorder(CARD_PADDING, CARD_PADDING, CARD_PADDING, CARD_PADDING));
    }

    private static JTextArea readOnlyArea() {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font(FONT_FAMILY, Font.PLAIN, BODY_SIZE));
        return area;
    }

    private static Font font(int style, int size) {
        return new Font(FONT_FAMILY, style, size);
    }

    private void setStatus(String text, boolean error) {
        statusLabel.setText(text);
        statusLabel.setToolTipText(text);
        statusLabel.setForeground(error ? ERROR_COLOR : STATUS_COLOR);
    }

    /** Shows the name of the data source in the air-quality panel title. */
    public void showSource(String name) {
        sourceName = name;
        airQualityPanel.setBorder(titledBorder(String.format(Messages.AIR_QUALITY_PANEL_FORMAT, name)));
        airQualityPanel.repaint();
    }

    /** Shows the AQI value, its category and when the reading was taken. */
    public void showReading(AirQualityReading reading) {
        aqiLabel.setText(String.valueOf(reading.getAqi()));
        categoryLabel.setText(reading.getCategory().name().replace('_', ' '));
        setStatus(String.format(Messages.READING_UPDATED_FORMAT, UPDATED_FORMAT.format(reading.getTimestamp()),
                sourceName), false);
    }

    /** Shows the advice text. */
    public void showAdvice(ActivityAdvice advice) {
        adviceArea.setText(advice.getMessage());
    }

    /** Shows the recommended parks with their facilities, or a note when there are none. */
    public void showParks(List<Park> parks) {
        if (parks.isEmpty()) {
            parksArea.setText(Messages.NO_PARKS);
            return;
        }
        parksArea.setText(parks.stream().map(AirQualityView::parkLine).collect(Collectors.joining("\n")));
    }

    private static String parkLine(Park park) {
        if (park.getFacilities().isEmpty()) return park.getName();
        return String.format(Messages.PARK_LINE_FORMAT, park.getName(), String.join(", ", park.getFacilities()));
    }

    /** Shows a user-friendly error in the status line. */
    public void showError(String message) {
        setStatus(message, true);
    }

    /** Shows an informational message in the status line. */
    public void showMessage(String message) {
        setStatus(message, false);
    }

    /** Resets the readout, advice and parks to their empty state. */
    public void clearResults() {
        aqiLabel.setText(Messages.AQI_PLACEHOLDER);
        categoryLabel.setText(Messages.SELECT_DISTRICT_PROMPT);
        adviceArea.setText("");
        parksArea.setText("");
        setStatus(Messages.STATUS_READY, false);
    }

    /** Empties the report text field. */
    public void clearReportField() {
        reportField.setText("");
    }

    /** Enables or disables the check button while a request is running. */
    public void setCheckEnabled(boolean enabled) {
        checkButton.setEnabled(enabled);
    }

    /** The selected district, or null when none is available. */
    public District getSelectedDistrict() {
        return (District) districtSelector.getSelectedItem();
    }

    /** The selected audience group. */
    public UserGroup getSelectedGroup() {
        return (UserGroup) groupSelector.getSelectedItem();
    }

    /** The selected report category. */
    public ReportCategory getSelectedReportCategory() {
        return (ReportCategory) reportCategorySelector.getSelectedItem();
    }

    /** Text typed into the report field. */
    public String getReportText() {
        return reportField.getText();
    }

    /** The AQI value currently shown. */
    public String getAqiText() {
        return aqiLabel.getText();
    }

    /** The category text currently shown. */
    public String getCategoryText() {
        return categoryLabel.getText();
    }

    /** The advice text currently shown. */
    public String getAdviceText() {
        return adviceArea.getText();
    }

    /** The parks text currently shown. */
    public String getParksText() {
        return parksArea.getText();
    }

    /** The status line text currently shown. */
    public String getStatusText() {
        return statusLabel.getText();
    }

    /** Registers a listener for the check button. */
    public void addRefreshListener(ActionListener listener) {
        checkButton.addActionListener(listener);
    }

    /** Registers a listener for the report button. */
    public void addReportListener(ActionListener listener) {
        reportButton.addActionListener(listener);
    }
}
