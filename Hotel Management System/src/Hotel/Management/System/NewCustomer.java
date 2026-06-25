package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class NewCustomer extends JFrame implements ActionListener {

    JComboBox<String> comboBox;
    JTextField textFieldNumber, TextName, TextCountry, TextDeposite;
    JRadioButton r1, r2;
    Choice roomChoice;
    JComboBox<String> pickupServiceBox, driverBox;
    JLabel date;
    JButton add, back;

    NewCustomer() {
        JPanel panel = UiHelper.createGradientPanel();
        UiHelper.configureWindow(this, panel, 860, 650);
        add(panel);
        setTitle("New Customer");

        JLabel title = UiHelper.createTitleLabel("New Customer Form");
        title.setBounds(40, 12, 340, 32);
        panel.add(title);
        panel.add(UiHelper.createSeparator(0, 50, 860));

        JLabel imgLabel = new JLabel(UiHelper.loadIcon("icon/customer.png", 200, 200));
        imgLabel.setBounds(600, 220, 200, 200);
        panel.add(imgLabel);

        int lx = 35, fx = 260, fw = 210, rh = 28, gap = 10, y = 62;

        addLabel(panel, "ID :", lx, y);
        comboBox = new JComboBox<>(new String[]{"Passport", "CNIC", "Voter Id", "Driving License"});
        comboBox.setBounds(fx, y, fw, rh);
        UiHelper.styleComboBox(comboBox);
        panel.add(comboBox);
        y += rh + gap;

        addLabel(panel, "Number :", lx, y);
        textFieldNumber = addField(panel, fx, y, fw, rh);
        y += rh + gap;

        addLabel(panel, "Name :", lx, y);
        TextName = addField(panel, fx, y, fw, rh);
        y += rh + gap;

        addLabel(panel, "Gender :", lx, y);
        r1 = new JRadioButton("Male");
        r1.setBounds(fx, y, 80, rh);
        UiHelper.styleRadio(r1);
        panel.add(r1);
        r2 = new JRadioButton("Female");
        r2.setBounds(fx + 85, y, 90, rh);
        UiHelper.styleRadio(r2);
        panel.add(r2);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(r1);
        genderGroup.add(r2);
        y += rh + gap;

        addLabel(panel, "Country :", lx, y);
        TextCountry = addField(panel, fx, y, fw, rh);
        y += rh + gap;

        addLabel(panel, "Pick Up Car Service :", lx, y);
        pickupServiceBox = new JComboBox<>(new String[]{"NO", "YES"});
        pickupServiceBox.setBounds(fx, y, fw, rh);
        UiHelper.styleComboBox(pickupServiceBox);
        panel.add(pickupServiceBox);
        y += rh + gap;

        addLabel(panel, "Driver / Car / City :", lx, y);
        driverBox = new JComboBox<>();
        driverBox.setBounds(fx, y, fw + 140, rh);
        UiHelper.styleComboBox(driverBox);
        driverBox.setEnabled(false);
        panel.add(driverBox);
        y += rh + gap;

        pickupServiceBox.addActionListener(e -> {
            if ("YES".equals(pickupServiceBox.getSelectedItem())) {
                driverBox.setEnabled(true);
                loadAvailableDrivers();
            } else {
                driverBox.removeAllItems();
                driverBox.setEnabled(false);
            }
        });

        addLabel(panel, "Allocated Room No. :", lx, y);
        roomChoice = new Choice();
        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select * from room where availability='Available'");
            while (rs.next()) {
                roomChoice.add(rs.getString("roomnumber"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        roomChoice.setBounds(fx, y, fw, rh);
        roomChoice.setFont(UiHelper.INPUT_FONT);
        roomChoice.setForeground(UiHelper.TEXT_FG);
        roomChoice.setBackground(UiHelper.FIELD_BG);
        panel.add(roomChoice);
        y += rh + gap;

        addLabel(panel, "Checked-In :", lx, y);
        date = new JLabel("" + new Date());
        date.setBounds(fx, y, 300, rh);
        date.setForeground(UiHelper.TEXT_FG);
        date.setFont(new Font("Tahoma", Font.PLAIN, 12));
        panel.add(date);
        y += rh + gap;

        addLabel(panel, "Deposit :", lx, y);
        TextDeposite = addField(panel, fx, y, fw, rh);
        y += rh + gap + 10;

        add = UiHelper.createAccentButton("ADD");
        add.setBounds(lx + 60, y, 120, 34);
        add.addActionListener(this);
        panel.add(add);

        back = UiHelper.createDarkButton("BACK");
        back.setBounds(lx + 200, y, 120, 34);
        back.addActionListener(this);
        panel.add(back);

        setLayout(null);
        setUndecorated(true);
        setVisible(true);
    }

    private void addLabel(JPanel p, String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 220, 28);
        l.setForeground(UiHelper.TEXT_FG);
        l.setFont(UiHelper.LABEL_FONT);
        p.add(l);
    }

    private JTextField addField(JPanel p, int x, int y, int w, int h) {
        JTextField tf = UiHelper.createStyledField();
        tf.setBounds(x, y, w, h);
        p.add(tf);
        return tf;
    }

    private void loadAvailableDrivers() {
        driverBox.removeAllItems();
        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select name, carname, location from driver where available='YES'");
            while (rs.next()) {
                driverBox.addItem(rs.getString("name") + " - " + rs.getString("carname") + " - " + rs.getString("location"));
            }
            if (driverBox.getItemCount() == 0) {
                driverBox.addItem("No available driver");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Unable to load available drivers.");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add) {
            conn c = new conn();
            String gender = r1.isSelected() ? "Male" : r2.isSelected() ? "Female" : null;
            String s1 = (String) comboBox.getSelectedItem();
            String s2 = textFieldNumber.getText();
            String s3 = TextName.getText();
            String s5 = TextCountry.getText();
            String roomNo = roomChoice.getSelectedItem();
            String s7 = date.getText();
            String s8 = TextDeposite.getText();
            String pickupService = (String) pickupServiceBox.getSelectedItem();
            String pickupDriver = "";

            try {
                if ("YES".equals(pickupService) && driverBox.getSelectedItem() != null) {
                    String selected = (String) driverBox.getSelectedItem();
                    if (!"No available driver".equals(selected)) {
                        pickupDriver = selected.split(" - ")[0].trim();
                    }
                }

                c.statement.executeUpdate(
                    "insert into customer(document, number, name, gender, country, roomnumber, checkintime, deposit, pickup_service, pickup_driver) values ('"
                    + s1 + "','" + s2 + "','" + s3 + "','" + gender + "','" + s5 + "','" + roomNo + "','" + s7 + "','" + s8 + "','" + pickupService + "','" + pickupDriver + "')"
                );
                c.statement.executeUpdate("update room set availability='Occupied' where roomnumber='" + roomNo + "'");
                if ("YES".equals(pickupService) && !pickupDriver.isEmpty()) {
                    c.statement.executeUpdate("update driver set available='NO' where name='" + pickupDriver + "'");
                }
                JOptionPane.showMessageDialog(null, "Added Successfully");
                setVisible(false);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Unable to add customer.");
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new NewCustomer();
    }
}
