package taylors.airquality.view;

import taylors.airquality.util.Messages;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/** MVC view: shows the alerts each audience has received from the observers. */
public class AlertsView extends JPanel {
    private static final String TITLE = "Alerts";
    private static final String SUBTITLE = "Notifications sent to residents, schools, park managers and the district office";
    private static final String LIST_TITLE = "Alert history";
    private static final String SCAN_LABEL = "Scan all districts";
    private static final String REFRESH_LABEL = "Refresh";
    private static final int AUDIENCE_COLUMN = 0;
    private static final int ALERT_COLUMN = 1;
    private static final int AUDIENCE_WIDTH = 160;
    private static final int ALERT_WIDTH = 700;

    private final DefaultTableModel model = UiStyle.readOnlyModel("Audience", "Alert");
    private final JTable table = new JTable(model);
    private final JLabel summaryLabel = new JLabel();
    private final JLabel statusLabel = new JLabel(Messages.STATUS_READY);
    private final JButton scanButton = new JButton(SCAN_LABEL);
    private final JButton refreshButton = new JButton(REFRESH_LABEL);

    /** Builds the screen. */
    public AlertsView() {
        super(new BorderLayout(UiStyle.GAP, UiStyle.GAP));
        setBackground(UiStyle.BACKGROUND);
        setBorder(UiStyle.page().getBorder());
        setPreferredSize(UiStyle.page().getPreferredSize());
        summaryLabel.setFont(UiStyle.font(Font.BOLD, UiStyle.BODY_SIZE));
        statusLabel.setFont(UiStyle.font(Font.BOLD, UiStyle.SUBTITLE_SIZE));
        statusLabel.setForeground(UiStyle.TEXT);
        table.getColumnModel().getColumn(AUDIENCE_COLUMN).setPreferredWidth(AUDIENCE_WIDTH);
        table.getColumnModel().getColumn(ALERT_COLUMN).setPreferredWidth(ALERT_WIDTH);
        add(UiStyle.header(TITLE, SUBTITLE), BorderLayout.NORTH);
        add(buildListCard(), BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
        showAlerts(Map.of());
    }

    private JPanel buildListCard() {
        JPanel card = UiStyle.card(LIST_TITLE, new BorderLayout(UiStyle.GAP, UiStyle.GAP));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, UiStyle.GAP, 0));
        controls.setOpaque(false);
        controls.add(scanButton);
        controls.add(refreshButton);
        controls.add(summaryLabel);
        card.add(controls, BorderLayout.NORTH);
        card.add(UiStyle.tablePane(table), BorderLayout.CENTER);
        return card;
    }

    /** Replaces the table with the alerts of each audience, in the map's order. */
    public void showAlerts(Map<String, List<String>> alertsByAudience) {
        model.setRowCount(0);
        int total = 0;
        for (Map.Entry<String, List<String>> entry : alertsByAudience.entrySet()) {
            for (String alert : entry.getValue()) {
                model.addRow(new Object[] {entry.getKey(), alert});
                total++;
            }
        }
        summaryLabel.setText(String.format(Messages.ALERT_COUNT_FORMAT, total));
    }

    /** Shows a message in the status line. */
    public void showStatus(String message) {
        statusLabel.setText(message);
    }

    /** Enables or disables the scan button while a scan is running. */
    public void setScanEnabled(boolean enabled) {
        scanButton.setEnabled(enabled);
    }

    /** Number of rows in the table. */
    public int getRowCount() {
        return model.getRowCount();
    }

    /** Audience shown in the given row. */
    public String getAudienceAt(int row) {
        return String.valueOf(model.getValueAt(row, AUDIENCE_COLUMN));
    }

    /** Alert text shown in the given row. */
    public String getAlertAt(int row) {
        return String.valueOf(model.getValueAt(row, ALERT_COLUMN));
    }

    /** The alert total text currently shown. */
    public String getSummaryText() {
        return summaryLabel.getText();
    }

    /** The status text currently shown. */
    public String getStatusText() {
        return statusLabel.getText();
    }

    /** Registers a listener for the scan button. */
    public void addScanListener(ActionListener listener) {
        scanButton.addActionListener(listener);
    }

    /** Registers a listener for the refresh button. */
    public void addRefreshListener(ActionListener listener) {
        refreshButton.addActionListener(listener);
    }
}
