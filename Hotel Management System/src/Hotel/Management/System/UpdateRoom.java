package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class UpdateRoom extends JFrame {

    UpdateRoom() {
        JPanel panel = UiHelper.createGradientPanel();
        UiHelper.configureWindow(this, panel, 860, 430);
        add(panel);

        JLabel title = UiHelper.createTitleLabel("Update Room Status");
        title.setBounds(40, 12, 340, 32);
        panel.add(title);
        panel.add(UiHelper.createSeparator(0, 50, 860));

        JLabel imgLbl = new JLabel(UiHelper.loadIcon("icon/update.png", 220, 220));
        imgLbl.setBounds(590, 80, 220, 220);
        panel.add(imgLbl);

        int lx = 25, fx = 220, fw = 180, rh = 28, gap = 10, y = 62;

        addLabel(panel, "Customer ID (Optional) :", lx, y);
        Choice customerChoice = new Choice();
        customerChoice.setBounds(fx, y, fw, rh);
        customerChoice.setFont(UiHelper.INPUT_FONT);
        customerChoice.setForeground(UiHelper.TEXT_FG);
        customerChoice.setBackground(UiHelper.FIELD_BG);
        customerChoice.add("");

        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select * from customer");
            while (rs.next()) {
                customerChoice.add(rs.getString("number"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        panel.add(customerChoice);
        y += rh + gap;

        addLabel(panel, "Room Number :", lx, y);
        JTextField roomField = addField(panel, fx, y, fw, rh);
        y += rh + gap;

        addLabel(panel, "Availability :", lx, y);
        JComboBox<String> availabilityBox = new JComboBox<>(new String[]{"Available", "Occupied"});
        availabilityBox.setBounds(fx, y, fw, rh);
        UiHelper.styleComboBox(availabilityBox);
        panel.add(availabilityBox);
        y += rh + gap;

        addLabel(panel, "Clean Status :", lx, y);
        JComboBox<String> cleanBox = new JComboBox<>(new String[]{"Cleaned", "Dirty"});
        cleanBox.setBounds(fx, y, fw, rh);
        UiHelper.styleComboBox(cleanBox);
        panel.add(cleanBox);
        y += rh + gap + 10;

        panel.add(UiHelper.createSeparator(lx, y - 6, 550));

        JButton loadBtn = UiHelper.createDarkButton("Load");
        loadBtn.setBounds(lx, y, 120, 34);
        panel.add(loadBtn);

        JButton updateBtn = UiHelper.createAccentButton("Update");
        updateBtn.setBounds(lx + 130, y, 120, 34);
        panel.add(updateBtn);

        JButton backBtn = UiHelper.createDarkButton("Back");
        backBtn.setBounds(lx + 260, y, 120, 34);
        panel.add(backBtn);

        loadBtn.addActionListener(e -> {
            try {
                conn c = new conn();
                String roomNo = roomField.getText().trim();

                if (roomNo.isEmpty() && customerChoice.getSelectedItem() != null
                        && !customerChoice.getSelectedItem().trim().isEmpty()) {

                    ResultSet rs = c.statement.executeQuery(
                            "select * from customer where number='" + customerChoice.getSelectedItem() + "'"
                    );

                    if (rs.next()) {
                        roomNo = rs.getString("roomnumber");
                        roomField.setText(roomNo);
                    }
                }

                if (roomNo.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Please enter a room number or select a customer ID.");
                    return;
                }

                ResultSet rs2 = c.statement.executeQuery(
                        "select * from room where roomnumber='" + roomNo + "'"
                );

                if (rs2.next()) {
                    availabilityBox.setSelectedItem(rs2.getString("availability"));
                    cleanBox.setSelectedItem(rs2.getString("cleaning_status"));
                } else {
                    JOptionPane.showMessageDialog(this, "Room not found.");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Unable to load room details.");
            }
        });

        updateBtn.addActionListener(e -> {
            try {
                String roomNo = roomField.getText().trim();

                if (roomNo.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter a room number first.");
                    return;
                }

                conn c = new conn();
                c.statement.executeUpdate(
                        "update room set availability='" + availabilityBox.getSelectedItem()
                                + "', cleaning_status='" + cleanBox.getSelectedItem()
                                + "' where roomnumber='" + roomNo + "'"
                );

                JOptionPane.showMessageDialog(this, "Updated Successfully");
                setVisible(false);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Unable to update room status.");
            }
        });

        backBtn.addActionListener(e -> setVisible(false));

        setUndecorated(true);
        setLayout(null);
        setVisible(true);
    }

    private void addLabel(JPanel p, String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 195, 28);
        l.setFont(UiHelper.LABEL_FONT);
        l.setForeground(UiHelper.TEXT_FG);
        p.add(l);
    }

    private JTextField addField(JPanel p, int x, int y, int w, int h) {
        JTextField tf = UiHelper.createStyledField();
        tf.setBounds(x, y, w, h);
        p.add(tf);
        return tf;
    }

    public static void main(String[] args) {
        new UpdateRoom();
    }
}
