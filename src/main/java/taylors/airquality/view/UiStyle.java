package taylors.airquality.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.LayoutManager;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

final class UiStyle {
    static final Color BACKGROUND = new Color(0xF2F6FA);
    static final Color CARD = Color.WHITE;
    static final Color BORDER = new Color(0xC9D3DC);
    static final Color TEXT = new Color(0x2E3B45);
    static final String FONT_FAMILY = Font.SANS_SERIF;
    static final int TITLE_SIZE = 22;
    static final int SUBTITLE_SIZE = 12;
    static final int BODY_SIZE = 14;
    static final int GAP = 10;
    static final int PAGE_PADDING = 16;
    static final int PAGE_WIDTH = 900;
    static final int PAGE_HEIGHT = 620;
    static final int ROW_HEIGHT = 26;

    private UiStyle() {
    }

    static Font font(int style, int size) {
        return new Font(FONT_FAMILY, style, size);
    }

    static JComponent header(String title, String subtitle) {
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(font(Font.BOLD, TITLE_SIZE));
        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(font(Font.BOLD, SUBTITLE_SIZE));
        subtitleLabel.setForeground(TEXT);
        header.add(titleLabel);
        header.add(Box.createVerticalStrut(GAP));
        header.add(subtitleLabel);
        return header;
    }

    static JPanel card(String title, LayoutManager layout) {
        JPanel card = new JPanel(layout);
        card.setBackground(CARD);
        card.setBorder(titledBorder(title));
        return card;
    }

    static Border titledBorder(String title) {
        TitledBorder titled = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(BORDER), title);
        titled.setTitleFont(font(Font.BOLD, BODY_SIZE));
        return BorderFactory.createCompoundBorder(titled, new EmptyBorder(GAP, GAP, GAP, GAP));
    }

    static DefaultTableModel readOnlyModel(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    static JScrollPane tablePane(JTable table) {
        table.setRowHeight(ROW_HEIGHT);
        table.setFont(font(Font.PLAIN, BODY_SIZE));
        table.getTableHeader().setFont(font(Font.BOLD, BODY_SIZE));
        table.setFillsViewportHeight(true);
        table.setGridColor(BORDER);
        JScrollPane pane = new JScrollPane(table);
        pane.setBorder(BorderFactory.createLineBorder(BORDER));
        return pane;
    }

    static JPanel page() {
        JPanel page = new JPanel(new BorderLayout(GAP, GAP));
        page.setBackground(BACKGROUND);
        page.setBorder(new EmptyBorder(PAGE_PADDING, PAGE_PADDING, PAGE_PADDING, PAGE_PADDING));
        page.setPreferredSize(new Dimension(PAGE_WIDTH, PAGE_HEIGHT));
        return page;
    }
}
