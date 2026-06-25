package Hotel.Management.System;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.Vector;

final class UiHelper {
    static final Color BG_PANEL = new Color(245, 247, 250);
    static final Color SIDEBAR_BG = new Color(52, 73, 94);
    static final Color ACCENT = new Color(41, 128, 185);
    static final Color ACCENT_DARK = new Color(32, 99, 155);
    static final Color TEXT_FG = new Color(33, 37, 41);
    static final Color FIELD_BG = Color.WHITE;
    static final Font TITLE_FONT = new Font("SansSerif", Font.BOLD, 22);
    static final Font LABEL_FONT = new Font("SansSerif", Font.BOLD, 14);
    static final Font INPUT_FONT = new Font("SansSerif", Font.PLAIN, 14);
    static final Font BUTTON_FONT = new Font("SansSerif", Font.BOLD, 13);
    static final Font HEADER_FONT = new Font("SansSerif", Font.BOLD, 13);

    private UiHelper() {}

    static void configureWindow(JFrame frame, JPanel panel, int width, int height) {
        frame.setLayout(null);
        frame.setSize(width, height);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        if (panel != null) panel.setBounds(0, 0, width, height);
    }

    static JPanel createGradientPanel() {
        JPanel panel = new JPanel(null);
        panel.setBackground(BG_PANEL);
        return panel;
    }

    static JPanel createSidebarPanel() {
        JPanel panel = new JPanel(null);
        panel.setBackground(SIDEBAR_BG);
        return panel;
    }

    static JPanel createCardPanel() {
        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(new Color(210, 214, 218), 1, true));
        return panel;
    }

    static JButton createAccentButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(ACCENT);
        btn.setForeground(Color.WHITE);
        btn.setFont(BUTTON_FONT);
        btn.setBorder(new LineBorder(ACCENT_DARK, 1, true));
        return btn;
    }

    static JButton createDarkButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(108, 117, 125));
        btn.setForeground(Color.WHITE);
        btn.setFont(BUTTON_FONT);
        btn.setBorder(new LineBorder(new Color(90, 98, 104), 1, true));
        return btn;
    }

    static JButton createSidebarButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(73, 94, 115));
        btn.setForeground(Color.WHITE);
        btn.setFont(BUTTON_FONT);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(new LineBorder(new Color(113, 133, 153), 1, true));
        return btn;
    }

    static JTextField createStyledField() {
        JTextField tf = new JTextField();
        tf.setFont(INPUT_FONT);
        tf.setForeground(TEXT_FG);
        tf.setBackground(FIELD_BG);
        tf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(190, 196, 202), 1, true),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        return tf;
    }

    static JPasswordField createStyledPasswordField() {
        JPasswordField pf = new JPasswordField();
        pf.setFont(INPUT_FONT);
        pf.setForeground(TEXT_FG);
        pf.setBackground(FIELD_BG);
        pf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(190, 196, 202), 1, true),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        return pf;
    }

    static JLabel createTitleLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(TITLE_FONT);
        lbl.setForeground(TEXT_FG);
        return lbl;
    }

    static JLabel createSeparator(int x, int y, int width) {
        JLabel sep = new JLabel();
        sep.setBounds(x, y, width, 2);
        sep.setOpaque(true);
        sep.setBackground(new Color(210, 214, 218));
        return sep;
    }

    static void styleComboBox(JComboBox<?> cb) {
        cb.setFont(INPUT_FONT);
        cb.setForeground(TEXT_FG);
        cb.setBackground(FIELD_BG);
    }

    static void styleRadio(JRadioButton r) {
        r.setFont(INPUT_FONT);
        r.setForeground(TEXT_FG);
        r.setBackground(BG_PANEL);
    }

    static void styleTable(JTable table) {
        table.setFont(INPUT_FONT);
        table.setForeground(TEXT_FG);
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(220, 225, 230));
        table.setRowHeight(26);
        table.setSelectionBackground(new Color(214, 234, 248));
        table.setSelectionForeground(TEXT_FG);
        if (table.getTableHeader() != null) {
            table.getTableHeader().setFont(HEADER_FONT);
            table.getTableHeader().setBackground(new Color(230, 233, 237));
            table.getTableHeader().setForeground(TEXT_FG);
            table.getTableHeader().setReorderingAllowed(false);
        }
    }

    static JScrollPane createTableScrollPane(JTable table, int x, int y, int w, int h) {
        JScrollPane sp = new JScrollPane(table,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        sp.setBounds(x, y, w, h);
        sp.getViewport().setBackground(Color.WHITE);
        sp.setBorder(new LineBorder(new Color(180, 186, 191), 1, true));
        return sp;
    }

    static DefaultTableModel buildTableModel(ResultSet rs) throws Exception {
        ResultSetMetaData meta = rs.getMetaData();
        int columnCount = meta.getColumnCount();
        Vector<String> columns = new Vector<>();
        for (int i = 1; i <= columnCount; i++) columns.add(meta.getColumnLabel(i));
        Vector<Vector<Object>> data = new Vector<>();
        while (rs.next()) {
            Vector<Object> row = new Vector<>();
            for (int i = 1; i <= columnCount; i++) row.add(rs.getObject(i));
            data.add(row);
        }
        return new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
    }

    static ImageIcon loadIcon(String path, int w, int h) {
        java.net.URL url = UiHelper.class.getClassLoader().getResource(path);
        if (url == null) url = ClassLoader.getSystemResource(path);
        if (url == null) url = Thread.currentThread().getContextClassLoader().getResource(path);
        if (url == null) return new ImageIcon();
        Image img = new ImageIcon(url).getImage();
        if (w > 0 && h > 0) img = img.getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }
}
