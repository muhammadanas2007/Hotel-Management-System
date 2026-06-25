package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddRoom extends JFrame implements ActionListener {
    JTextField t2, t4;
    JComboBox t3, t5, t6;
    JButton b1, b2;

    AddRoom() {
        JPanel panel = UiHelper.createGradientPanel();
        UiHelper.configureWindow(this, panel, 860, 460);
        add(panel);

        JLabel title = UiHelper.createTitleLabel("Add Room");
        title.setBounds(40, 12, 260, 32);
        panel.add(title);
        panel.add(UiHelper.createSeparator(0, 50, 860));

        int lx = 40, fx = 220, fw = 170, rh = 30, gap = 12, y = 62;

        addLabel(panel, "Room Number",    lx, y); t2 = addField(panel, fx, y, fw, rh); y += rh + gap;

        addLabel(panel, "Availability",   lx, y);
        t3 = new JComboBox(new String[]{"Available", "Occupied"});
        t3.setBounds(fx, y, fw, rh);
        UiHelper.styleComboBox(t3);
        panel.add(t3);
        y += rh + gap;

        addLabel(panel, "Price",lx, y); t4 = addField(panel, fx, y, fw, rh); y += rh + gap;

        addLabel(panel, "Cleaning Status", lx, y);
        t5 = new JComboBox(new String[]{"Cleaned", "Dirty"});
        t5.setBounds(fx, y, fw, rh);
        UiHelper.styleComboBox(t5);
        panel.add(t5);
        y += rh + gap;

        addLabel(panel, "Bed Type",       lx, y);
        t6 = new JComboBox(new String[]{"Single Bed", "Double Bed"});
        t6.setBounds(fx, y, fw, rh);
        UiHelper.styleComboBox(t6);
        panel.add(t6);
        y += rh + gap + 10;

        b1 = UiHelper.createAccentButton("Add");
        b1.setBounds(lx, y, 120, 34);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = UiHelper.createDarkButton("Back");
        b2.setBounds(lx + 130, y, 120, 34);
        b2.addActionListener(this);
        panel.add(b2);

        JLabel imgLabel = new JLabel(UiHelper.loadIcon("icon/roomser.png", 260, 260));
        imgLabel.setBounds(540, 80, 260, 260);
        panel.add(imgLabel);

        setUndecorated(true);
        setVisible(true);
    }

    private void addLabel(JPanel p, String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 175, 30);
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

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            try {
                conn c = new conn();

                c.statement.executeUpdate(
                        "insert into room(roomnumber, availability, price, cleaning_status, bed_type) values('"
                                + t2.getText() + "','"
                                + t3.getSelectedItem() + "','"
                                + t4.getText() + "','"
                                + t5.getSelectedItem() + "','"
                                + t6.getSelectedItem() + "')"
                );
                JOptionPane.showMessageDialog(null, "Room Successfully Added");
                setVisible(false);
            } catch (Exception E) { E.printStackTrace(); }
        } else { setVisible(false); }
    }

    public static void main(String[] args) { new AddRoom(); }
}
