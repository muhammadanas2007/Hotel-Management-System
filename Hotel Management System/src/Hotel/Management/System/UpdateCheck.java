package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class UpdateCheck extends JFrame {
    UpdateCheck() {
        JPanel panel = UiHelper.createGradientPanel();
        UiHelper.configureWindow(this, panel, 860, 480);
        add(panel);

        JLabel title = UiHelper.createTitleLabel("Update Check-In Details");
        title.setBounds(40, 12, 380, 32);
        panel.add(title);
        panel.add(UiHelper.createSeparator(0, 50, 860));

        JLabel imgLbl = new JLabel(UiHelper.loadIcon("icon/updated.png", 220, 220));
        imgLbl.setBounds(590, 110, 220, 220);
        panel.add(imgLbl);

        int lx = 25, fx = 220, fw = 180, rh = 28, gap = 10, y = 62;

        addLabel(panel, "ID :",                  lx, y);
        Choice c = new Choice();
        c.setBounds(fx, y, fw, rh);
        c.setFont(UiHelper.INPUT_FONT);
        c.setForeground(UiHelper.TEXT_FG);
        c.setBackground(UiHelper.FIELD_BG);
        try {
            conn C = new conn();
            ResultSet rs = C.statement.executeQuery("select * from customer");
            while (rs.next()) c.add(rs.getString("number"));
        } catch (Exception e) { e.printStackTrace(); }
        panel.add(c);
        y += rh + gap;

        addLabel(panel, "Room Number :",         lx, y); JTextField tf3 = addField(panel, fx, y, fw, rh); y += rh + gap;
        addLabel(panel, "Name :",                lx, y); JTextField tf4 = addField(panel, fx, y, fw, rh); y += rh + gap;
        addLabel(panel, "Checked-in :",          lx, y); JTextField tf5 = addField(panel, fx, y, fw, rh); y += rh + gap;
        addLabel(panel, "Amount Paid (Rs) :",    lx, y); JTextField tf6 = addField(panel, fx, y, fw, rh); y += rh + gap;
        addLabel(panel, "Pending Amount (Rs) :", lx, y);
        JTextField tf7 = UiHelper.createStyledField();
        tf7.setBounds(fx, y, fw, rh);
        tf7.setEditable(false);
        panel.add(tf7);
        y += rh + gap + 10;

        panel.add(UiHelper.createSeparator(lx, y - 6, 550));

        JButton checkBtn  = UiHelper.createDarkButton("Check");
        checkBtn.setBounds(lx,        y, 120, 34);
        panel.add(checkBtn);

        JButton updateBtn = UiHelper.createAccentButton("Update");
        updateBtn.setBounds(lx + 130, y, 120, 34);
        panel.add(updateBtn);

        JButton backBtn   = UiHelper.createDarkButton("Back");
        backBtn.setBounds(lx + 260,   y, 120, 34);
        panel.add(backBtn);

        checkBtn.addActionListener(e -> {
            try {
                conn C = new conn();

                ResultSet rs2 = C.statement.executeQuery(
                        "select * from room where roomnumber = '" + tf3.getText() + "'"
                );

                while (rs2.next()) {
                    String priceText = rs2.getString("price");
                    String cleanStatusText = rs2.getString("cleaning_status");
                    String depositText = tf6.getText().trim();

                    // old corrupted rows ko handle karo
                    if ((priceText == null || !priceText.matches("\\d+")) &&
                            cleanStatusText != null && cleanStatusText.matches("\\d+")) {
                        priceText = cleanStatusText;
                    }

                    int price = Integer.parseInt(priceText);
                    int deposit = depositText.isEmpty() ? 0 : Integer.parseInt(depositText);
                    int pending = price - deposit;
                    tf7.setText(String.valueOf(pending));
                }


            } catch (Exception E) { E.printStackTrace(); }
        });

        updateBtn.addActionListener(e -> {
            try {
                conn C = new conn();
                C.statement.executeUpdate("update customer set room='" + tf3.getText() + "',name='" + tf4.getText() + "',checkintime='" + tf5.getText() + "',deposit='" + tf6.getText() + "' where number='" + c.getSelectedItem() + "'");
                JOptionPane.showMessageDialog(null, "Updated Successfully");
                setVisible(false);
            } catch (Exception E) { E.printStackTrace(); }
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

    public static void main(String[] args) { new UpdateCheck(); }
}
