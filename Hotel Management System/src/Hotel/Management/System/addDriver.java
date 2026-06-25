package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class addDriver extends JFrame implements ActionListener {
    JTextField nameText, ageText, carCText, carNText, locText;
    JComboBox comboBox, comboBox1;
    JButton add, back;

    addDriver() {
        JPanel panel = UiHelper.createGradientPanel();
        UiHelper.configureWindow(this, panel, 860, 500);
        add(panel);

        JLabel title = UiHelper.createTitleLabel("Add Driver Details");
        title.setBounds(40, 12, 340, 32);
        panel.add(title);
        panel.add(UiHelper.createSeparator(0, 50, 860));

        int lx = 40, fx = 210, fw = 170, rh = 30, gap = 10, y = 62;

        addLabel(panel, "Name",        lx, y); nameText = addField(panel, fx, y, fw, rh); y += rh + gap;
        addLabel(panel, "Age",         lx, y); ageText  = addField(panel, fx, y, fw, rh); y += rh + gap;

        addLabel(panel, "Gender",      lx, y);
        comboBox = new JComboBox(new String[]{"Male", "Female"});
        comboBox.setBounds(fx, y, fw, rh);
        UiHelper.styleComboBox(comboBox);
        panel.add(comboBox);
        y += rh + gap;

        addLabel(panel, "Car Company", lx, y); carCText = addField(panel, fx, y, fw, rh); y += rh + gap;
        addLabel(panel, "Car Name",    lx, y); carNText = addField(panel, fx, y, fw, rh); y += rh + gap;

        addLabel(panel, "Available",   lx, y);
        comboBox1 = new JComboBox(new String[]{"YES", "NO"});
        comboBox1.setBounds(fx, y, fw, rh);
        UiHelper.styleComboBox(comboBox1);
        panel.add(comboBox1);
        y += rh + gap;

        addLabel(panel, "Location",    lx, y); locText  = addField(panel, fx, y, fw, rh); y += rh + gap + 8;

        add = UiHelper.createAccentButton("ADD");
        add.setBounds(lx, y, 120, 34);
        add.addActionListener(this);
        panel.add(add);

        back = UiHelper.createDarkButton("BACK");
        back.setBounds(lx + 130, y, 120, 34);
        back.addActionListener(this);
        panel.add(back);

        JLabel imgLabel = new JLabel(UiHelper.loadIcon("icon/license.png", 260, 260));
        imgLabel.setBounds(540, 100, 260, 260);
        panel.add(imgLabel);

        setUndecorated(true);
        setVisible(true);
    }

    private void addLabel(JPanel p, String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 160, 30);
        l.setFont(new Font("Serif", Font.BOLD, 17));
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
        if (e.getSource() == add) {
            String name      = nameText.getText();
            String age       = ageText.getText();
            String gender    = (String) comboBox.getSelectedItem();
            String company   = carCText.getText();
            String carname   = carNText.getText();
            String available = (String) comboBox1.getSelectedItem();
            String location  = locText.getText();
            try {
                conn c = new conn();
                c.statement.executeUpdate("insert into driver values('" + name + "','" + age + "','" + gender + "','" + company + "','" + carname + "','" + available + "','" + location + "')");
                JOptionPane.showMessageDialog(null, "Driver Added");
                setVisible(false);
            } catch (Exception E) { E.printStackTrace(); }
        } else { setVisible(false); }
    }

    public static void main(String[] args) { new addDriver(); }
}
