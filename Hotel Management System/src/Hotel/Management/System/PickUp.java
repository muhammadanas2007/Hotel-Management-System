package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class PickUp extends JFrame {
    PickUp() {
        JPanel panel = UiHelper.createGradientPanel();
        UiHelper.configureWindow(this, panel, 860, 560);
        add(panel);
        setTitle("Pick Up Service");

        JLabel title = UiHelper.createTitleLabel("Pick Up Service");
        title.setBounds(20, 15, 260, 30);
        panel.add(title);
        panel.add(UiHelper.createSeparator(20, 52, 820));

        JLabel carLabel = new JLabel("Type of Car:");
        carLabel.setBounds(20, 70, 120, 26);
        carLabel.setFont(UiHelper.LABEL_FONT);
        carLabel.setForeground(UiHelper.TEXT_FG);
        panel.add(carLabel);

        JComboBox<String> carBox = new JComboBox<>();
        carBox.setBounds(145, 68, 200, 30);
        UiHelper.styleComboBox(carBox);
        panel.add(carBox);

        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select * from driver");
            while (rs.next()) {
                carBox.addItem(rs.getString("carname"));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        JTable table = new JTable();
        UiHelper.styleTable(table);
        panel.add(UiHelper.createTableScrollPane(table, 20, 110, 820, 380));

        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select * from driver");
            table.setModel(UiHelper.buildTableModel(rs));
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        JButton displayButton = UiHelper.createAccentButton("Display");
        displayButton.setBounds(265, 505, 140, 34);
        panel.add(displayButton);

        JButton backButton = UiHelper.createDarkButton("Back");
        backButton.setBounds(425, 505, 140, 34);
        panel.add(backButton);

        displayButton.addActionListener(e -> {
            try {
                conn c = new conn();
                ResultSet rs = c.statement.executeQuery("select * from driver where carname='" + carBox.getSelectedItem() + "'");
                table.setModel(UiHelper.buildTableModel(rs));
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Unable to load drivers.");
            }
        });

        backButton.addActionListener(e -> dispose());
        setVisible(true);
    }

    public static void main(String[] args) {
        new PickUp();
    }
}
