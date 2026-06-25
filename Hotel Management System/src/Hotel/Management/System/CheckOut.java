package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.util.Date;

public class CheckOut extends JFrame {
    CheckOut() {
        JPanel panel = UiHelper.createGradientPanel();
        UiHelper.configureWindow(this, panel, 760, 400);
        add(panel);

        JLabel title = UiHelper.createTitleLabel("Check-Out");
        title.setBounds(40, 12, 260, 32);
        panel.add(title);
        panel.add(UiHelper.createSeparator(0, 50, 760));

        int lx = 30, vx = 220, vw = 280, rh = 28, gap = 12, y = 62;

        addLabel(panel, "Customer Id", lx, y, vx);
        Choice customerChoice = new Choice();
        customerChoice.setBounds(vx, y, vw, rh);
        customerChoice.setFont(UiHelper.INPUT_FONT);
        customerChoice.setForeground(UiHelper.TEXT_FG);
        customerChoice.setBackground(UiHelper.FIELD_BG);
        panel.add(customerChoice);
        y += rh + gap;

        addLabel(panel, "Room Number", lx, y, vx);
        JLabel roomLabel = new JLabel();
        roomLabel.setBounds(vx, y, vw, rh);
        roomLabel.setFont(UiHelper.LABEL_FONT);
        roomLabel.setForeground(UiHelper.TEXT_FG);
        panel.add(roomLabel);
        y += rh + gap;

        addLabel(panel, "Check-In Time", lx, y, vx);
        JLabel checkInLabel = new JLabel();
        checkInLabel.setBounds(vx, y, 360, rh);
        checkInLabel.setFont(new Font("Tahoma", Font.BOLD, 13));
        checkInLabel.setForeground(UiHelper.TEXT_FG);
        panel.add(checkInLabel);
        y += rh + gap;

        addLabel(panel, "Check-Out Time", lx, y, vx);
        JLabel checkOutTimeLabel = new JLabel("" + new Date());
        checkOutTimeLabel.setBounds(vx, y, 400, rh);
        checkOutTimeLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
        checkOutTimeLabel.setForeground(UiHelper.TEXT_FG);
        panel.add(checkOutTimeLabel);
        y += rh + gap + 15;

        panel.add(UiHelper.createSeparator(lx, y - 8, 700));

        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select * from customer");
            while (rs.next()) {
                customerChoice.add(rs.getString("number"));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        JButton checkBtn = UiHelper.createDarkButton("Check");
        checkBtn.setBounds(lx, y, 130, 34);
        panel.add(checkBtn);

        JButton backBtn = UiHelper.createDarkButton("Back");
        backBtn.setBounds(lx + 140, y, 130, 34);
        panel.add(backBtn);

        JButton checkOutBtn = UiHelper.createAccentButton("Check-Out");
        checkOutBtn.setBounds(lx + 280, y, 130, 34);
        panel.add(checkOutBtn);

        checkBtn.addActionListener(e -> {
            try {
                conn c = new conn();
                ResultSet rs = c.statement.executeQuery("select * from customer where number='" + customerChoice.getSelectedItem() + "'");
                while (rs.next()) {
                    roomLabel.setText(rs.getString("roomnumber"));
                    checkInLabel.setText(rs.getString("checkintime"));
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        checkOutBtn.addActionListener(e -> {
            try {
                conn c = new conn();
                String customerNo = customerChoice.getSelectedItem();
                String roomNo = roomLabel.getText();
                String depositText = "0";
                String pickupService = "";
                String pickupDriver = "";

                ResultSet customerRs = c.statement.executeQuery("select * from customer where number='" + customerNo + "'");
                if (customerRs.next()) {
                    depositText = customerRs.getString("deposit");
                    pickupService = customerRs.getString("pickup_service");
                    pickupDriver = customerRs.getString("pickup_driver");
                }

                ResultSet roomRs = c.statement.executeQuery("select * from room where roomnumber='" + roomNo + "'");
                if (roomRs.next()) {
                    String priceText = roomRs.getString("price");
                    if (priceText == null || !priceText.matches("\\d+")) {
                        JOptionPane.showMessageDialog(this, "Invalid room price found. Please fix room data first.");
                        return;
                    }
                    int price = Integer.parseInt(priceText);
                    int deposit = (depositText == null || depositText.trim().isEmpty()) ? 0 : Integer.parseInt(depositText.trim());
                    int pending = price - deposit;
                    if (pending > 0) {
                        JOptionPane.showMessageDialog(this, "Please pay your dues before check-out. Pending amount: Rs " + pending);
                        return;
                    }
                }

                c.statement.executeUpdate("delete from customer where number='" + customerNo + "'");
                c.statement.executeUpdate("update room set availability='Available' where roomnumber='" + roomNo + "'");

                if (pickupService != null && pickupService.equalsIgnoreCase("YES") && pickupDriver != null && !pickupDriver.isEmpty()) {
                    c.statement.executeUpdate("update driver set available='YES' where name='" + pickupDriver.trim() + "'");
                }

                JOptionPane.showMessageDialog(this, "Done");
                setVisible(false);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        backBtn.addActionListener(e -> setVisible(false));
        setUndecorated(true);
        setLayout(null);
        setVisible(true);
    }

    private void addLabel(JPanel p, String text, int x, int y, int vx) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, vx - x - 5, 28);
        l.setFont(UiHelper.LABEL_FONT);
        l.setForeground(UiHelper.TEXT_FG);
        p.add(l);
    }

    public static void main(String[] args) {
        new CheckOut();
    }
}
