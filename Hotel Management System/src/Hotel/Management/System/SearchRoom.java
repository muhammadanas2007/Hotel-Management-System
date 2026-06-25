package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class SearchRoom extends JFrame implements ActionListener {
    private JCheckBox availableOnlyBox;
    private JComboBox<String> bedChoice;
    private JTable table;
    private JButton searchButton;
    private JButton backButton;

    SearchRoom() {
        JPanel panel = UiHelper.createGradientPanel();
        UiHelper.configureWindow(this, panel, 860, 520);
        add(panel);
        setTitle("Search Room");

        JLabel title = UiHelper.createTitleLabel("Search For Room");
        title.setBounds(20, 15, 260, 30);
        panel.add(title);
        panel.add(UiHelper.createSeparator(20, 52, 820));

        JLabel bedLabel = new JLabel("Bed Type:");
        bedLabel.setBounds(20, 70, 100, 26);
        bedLabel.setFont(UiHelper.LABEL_FONT);
        bedLabel.setForeground(UiHelper.TEXT_FG);
        panel.add(bedLabel);

        bedChoice = new JComboBox<>(new String[]{"Single Bed", "Double Bed"});
        bedChoice.setBounds(130, 68, 150, 30);
        UiHelper.styleComboBox(bedChoice);
        panel.add(bedChoice);

        availableOnlyBox = new JCheckBox("Only Display Available");
        availableOnlyBox.setBounds(300, 68, 220, 30);
        availableOnlyBox.setFont(UiHelper.INPUT_FONT);
        availableOnlyBox.setForeground(UiHelper.TEXT_FG);
        availableOnlyBox.setBackground(UiHelper.BG_PANEL);
        availableOnlyBox.setOpaque(true);
        panel.add(availableOnlyBox);

        table = new JTable();
        UiHelper.styleTable(table);
        panel.add(UiHelper.createTableScrollPane(table, 20, 110, 820, 330));

        loadTable("select * from room");

        searchButton = UiHelper.createAccentButton("Search");
        searchButton.setBounds(270, 455, 140, 34);
        searchButton.addActionListener(this);
        panel.add(searchButton);

        backButton = UiHelper.createDarkButton("Back");
        backButton.setBounds(430, 455, 140, 34);
        backButton.addActionListener(this);
        panel.add(backButton);

        setVisible(true);
    }

    private void loadTable(String query) {
        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery(query);
            table.setModel(UiHelper.buildTableModel(rs));
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Unable to load rooms.");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            String bed = (String) bedChoice.getSelectedItem();
            String query = "select * from room where bed_type='" + bed + "'";
            String queryAvailable = "select * from room where availability='Available' and bed_type='" + bed + "'";
            loadTable(availableOnlyBox.isSelected() ? queryAvailable : query);
        } else {
            dispose();
        }
    }

    public static void main(String[] args) {
        new SearchRoom();
    }
}
