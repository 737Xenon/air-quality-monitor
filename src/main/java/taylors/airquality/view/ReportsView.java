package taylors.airquality.view;

import taylors.airquality.model.CitizenReport;
import taylors.airquality.model.District;
import taylors.airquality.util.Messages;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/** MVC view: lists the citizen reports, optionally filtered by district. */
public class ReportsView extends JPanel {
    private static final String TITLE = "Citizen reports";
    private static final String SUBTITLE = "Pollution observations submitted by residents";
    private static final String FILTER_LABEL = "District";
    private static final String REFRESH_LABEL = "Refresh";
    private static final String LIST_TITLE = "Submitted reports";
    private static final DateTimeFormatter SUBMITTED_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final int ID_COLUMN = 0;
    private static final int DISTRICT_COLUMN = 1;
    private static final int CATEGORY_COLUMN = 2;
    private static final int DESCRIPTION_COLUMN = 3;
    private static final int SUBMITTED_COLUMN = 4;
    private static final int ID_WIDTH = 60;
    private static final int DISTRICT_WIDTH = 150;
    private static final int CATEGORY_WIDTH = 140;
    private static final int DESCRIPTION_WIDTH = 380;
    private static final int SUBMITTED_WIDTH = 140;

    private final JComboBox<String> filter = new JComboBox<>();
    private final DefaultTableModel model = UiStyle.readOnlyModel("ID", "District", "Category", "Description",
            "Submitted");
    private final JTable table = new JTable(model);
    private final JLabel countLabel = new JLabel();
    private final JButton refreshButton = new JButton(REFRESH_LABEL);

    /** Builds the screen for the given districts. */
    public ReportsView(List<District> districts) {
        super(new BorderLayout(UiStyle.GAP, UiStyle.GAP));
        filter.addItem(Messages.ALL_DISTRICTS);
        districts.forEach(district -> filter.addItem(district.getName()));
        setBackground(UiStyle.BACKGROUND);
        setBorder(UiStyle.page().getBorder());
        setPreferredSize(UiStyle.page().getPreferredSize());
        countLabel.setFont(UiStyle.font(Font.BOLD, UiStyle.SUBTITLE_SIZE));
        countLabel.setForeground(UiStyle.TEXT);
        sizeColumns();
        add(UiStyle.header(TITLE, SUBTITLE), BorderLayout.NORTH);
        add(buildListCard(), BorderLayout.CENTER);
        add(countLabel, BorderLayout.SOUTH);
        showReports(List.of());
    }

    private void sizeColumns() {
        table.getColumnModel().getColumn(ID_COLUMN).setPreferredWidth(ID_WIDTH);
        table.getColumnModel().getColumn(DISTRICT_COLUMN).setPreferredWidth(DISTRICT_WIDTH);
        table.getColumnModel().getColumn(CATEGORY_COLUMN).setPreferredWidth(CATEGORY_WIDTH);
        table.getColumnModel().getColumn(DESCRIPTION_COLUMN).setPreferredWidth(DESCRIPTION_WIDTH);
        table.getColumnModel().getColumn(SUBMITTED_COLUMN).setPreferredWidth(SUBMITTED_WIDTH);
    }

    private JPanel buildListCard() {
        JPanel card = UiStyle.card(LIST_TITLE, new BorderLayout(UiStyle.GAP, UiStyle.GAP));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, UiStyle.GAP, 0));
        controls.setOpaque(false);
        JLabel caption = new JLabel(FILTER_LABEL);
        caption.setFont(UiStyle.font(Font.BOLD, UiStyle.BODY_SIZE));
        controls.add(caption);
        controls.add(filter);
        controls.add(refreshButton);
        card.add(controls, BorderLayout.NORTH);
        card.add(UiStyle.tablePane(table), BorderLayout.CENTER);
        return card;
    }

    /** Replaces the table contents with the given reports. */
    public void showReports(List<CitizenReport> reports) {
        model.setRowCount(0);
        for (CitizenReport report : reports) {
            model.addRow(new Object[] {report.getId(), report.getDistrict().getName(),
                    report.getCategory().name().replace('_', ' '), report.getDescription(),
                    SUBMITTED_FORMAT.format(report.getSubmittedAt())});
        }
        countLabel.setText(String.format(Messages.REPORT_COUNT_FORMAT, reports.size()));
    }

    /** Index of the selected filter entry; 0 means all districts. */
    public int getSelectedFilterIndex() {
        return filter.getSelectedIndex();
    }

    /** Selects a filter entry by index; 0 means all districts. */
    public void setSelectedFilterIndex(int index) {
        filter.setSelectedIndex(index);
    }

    /** Number of rows in the table. */
    public int getRowCount() {
        return model.getRowCount();
    }

    /** Report id shown in the given row. */
    public String getIdAt(int row) {
        return String.valueOf(model.getValueAt(row, ID_COLUMN));
    }

    /** District name shown in the given row. */
    public String getDistrictAt(int row) {
        return String.valueOf(model.getValueAt(row, DISTRICT_COLUMN));
    }

    /** Category shown in the given row. */
    public String getCategoryAt(int row) {
        return String.valueOf(model.getValueAt(row, CATEGORY_COLUMN));
    }

    /** Description shown in the given row. */
    public String getDescriptionAt(int row) {
        return String.valueOf(model.getValueAt(row, DESCRIPTION_COLUMN));
    }

    /** Submission time shown in the given row. */
    public String getSubmittedAt(int row) {
        return String.valueOf(model.getValueAt(row, SUBMITTED_COLUMN));
    }

    /** The report count text currently shown. */
    public String getCountText() {
        return countLabel.getText();
    }

    /** Registers a listener for the refresh button and the district filter. */
    public void addRefreshListener(ActionListener listener) {
        refreshButton.addActionListener(listener);
        filter.addActionListener(listener);
    }
}
