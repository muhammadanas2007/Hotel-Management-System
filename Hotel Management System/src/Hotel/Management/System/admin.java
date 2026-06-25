package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class admin extends JFrame implements ActionListener {

    JButton add_Employee, add_Room, add_Drivers, logout, back;

    // The right-side content host
    JPanel contentArea;

    admin() {
        int W = 1240, H = 660;
        int SIDE_W = 260;
        int CONT_W = W - SIDE_W;

        // ── Sidebar ───────────────────────────────────────────────────────
        JPanel sidebar = UiHelper.createSidebarPanel();
        sidebar.setBounds(0, 0, SIDE_W, H);

        // Sidebar title
        JLabel title = UiHelper.createTitleLabel("Admin Panel");
        title.setBounds(20, 18, SIDE_W - 30, 34);
        sidebar.add(title);
        sidebar.add(UiHelper.createSeparator(10, 58, SIDE_W - 20));

        // ── Three action cards in sidebar ─────────────────────────────────
        int cardW = SIDE_W - 40, cardH = 140;
        int cardX = 20;

        // Employee card
        JPanel c1 = UiHelper.createCardPanel();
        c1.setBounds(cardX, 74, cardW, cardH);
        JLabel img1 = new JLabel(UiHelper.loadIcon("icon/employees.png", 60, 60));
        img1.setBounds(10, 10, 60, 60);
        c1.add(img1);
        JLabel lbl1 = new JLabel("Employee");
        lbl1.setFont(new Font("Tahoma", Font.BOLD, 13));
        lbl1.setForeground(UiHelper.TEXT_FG);
        lbl1.setBounds(78, 18, 110, 22);
        c1.add(lbl1);
        add_Employee = UiHelper.createAccentButton("Add Employee");
        add_Employee.setBounds(10, 90, cardW - 20, 34);
        add_Employee.addActionListener(this);
        c1.add(add_Employee);
        sidebar.add(c1);

        // Room card
        JPanel c2 = UiHelper.createCardPanel();
        c2.setBounds(cardX, 230, cardW, cardH);
        JLabel img2 = new JLabel(UiHelper.loadIcon("icon/room.png", 60, 60));
        img2.setBounds(10, 10, 60, 60);
        c2.add(img2);
        JLabel lbl2 = new JLabel("Room");
        lbl2.setFont(new Font("Tahoma", Font.BOLD, 13));
        lbl2.setForeground(UiHelper.TEXT_FG);
        lbl2.setBounds(78, 18, 110, 22);
        c2.add(lbl2);
        add_Room = UiHelper.createAccentButton("Add Room");
        add_Room.setBounds(10, 90, cardW - 20, 34);
        add_Room.addActionListener(this);
        c2.add(add_Room);
        sidebar.add(c2);

        // Driver card
        JPanel c3 = UiHelper.createCardPanel();
        c3.setBounds(cardX, 386, cardW, cardH);
        JLabel img3 = new JLabel(UiHelper.loadIcon("icon/driver.png", 60, 60));
        img3.setBounds(10, 10, 60, 60);
        c3.add(img3);
        JLabel lbl3 = new JLabel("Driver");
        lbl3.setFont(new Font("Tahoma", Font.BOLD, 13));
        lbl3.setForeground(UiHelper.TEXT_FG);
        lbl3.setBounds(78, 18, 110, 22);
        c3.add(lbl3);
        add_Drivers = UiHelper.createAccentButton("Add Driver");
        add_Drivers.setBounds(10, 90, cardW - 20, 34);
        add_Drivers.addActionListener(this);
        c3.add(add_Drivers);
        sidebar.add(c3);

        // Logout / Back at bottom of sidebar
        logout = UiHelper.createDarkButton("Logout");
        logout.setBounds(cardX, H - 52, (cardW - 10) / 2, 36);
        logout.addActionListener(this);
        sidebar.add(logout);

        back = UiHelper.createDarkButton("Back");
        back.setBounds(cardX + (cardW - 10) / 2 + 10, H - 52, (cardW - 10) / 2, 36);
        back.addActionListener(this);
        sidebar.add(back);

        // ── Content area (right side) ─────────────────────────────────────
        contentArea = UiHelper.createGradientPanel();
        contentArea.setBounds(SIDE_W, 0, CONT_W, H);
        showWelcome(CONT_W, H);

        add(sidebar);
        add(contentArea);

        setLayout(null);
        UiHelper.configureWindow(this, null, W, H);
        setUndecorated(true);
        setVisible(true);
    }

    // Welcome screen shown before any button is clicked
    private void showWelcome(int w, int h) {
        contentArea.removeAll();

        JLabel gif = new JLabel(UiHelper.loadIcon("icon/a.gif", 340, 340));
        gif.setBounds((w - 340) / 2, (h - 340) / 2 - 30, 340, 340);
        contentArea.add(gif);

        JLabel hint = new JLabel("Select an action from the left panel", SwingConstants.CENTER);
        hint.setFont(new Font("Tahoma", Font.ITALIC, 15));
        hint.setForeground(new Color(180, 180, 180));
        hint.setBounds(0, h - 80, w, 30);
        contentArea.add(hint);

        contentArea.revalidate();
        contentArea.repaint();
    }

    // Embed AddEmployee form inside contentArea
    private void showAddEmployee(int w, int h) {
        contentArea.removeAll();

        JLabel title = UiHelper.createTitleLabel("Add Employee Details");
        title.setBounds(40, 18, 400, 34);
        contentArea.add(title);
        contentArea.add(UiHelper.createSeparator(0, 58, w));

        int lx = 40, fx = 230, fw = 200, rh = 32, gap = 12, y = 72;

        JTextField[] fields = new JTextField[6];
        String[] fLabels = {"Name", "Age", "Salary", "Phone", "CNIC", "Email"};

        addLbl(contentArea, "Name",   lx, y); fields[0] = addFld(contentArea, fx, y, fw, rh); y += rh + gap;
        addLbl(contentArea, "Age",    lx, y); fields[1] = addFld(contentArea, fx, y, fw, rh); y += rh + gap;

        addLbl(contentArea, "Gender", lx, y);
        JRadioButton rm = new JRadioButton("Male");
        JRadioButton rf = new JRadioButton("Female");
        UiHelper.styleRadio(rm); UiHelper.styleRadio(rf);
        ButtonGroup bg = new ButtonGroup(); bg.add(rm); bg.add(rf);
        rm.setBounds(fx, y, 90, rh);
        rf.setBounds(fx + 95, y, 100, rh);
        contentArea.add(rm); contentArea.add(rf);
        y += rh + gap;

        addLbl(contentArea, "Job", lx, y);
        JComboBox<String> jobBox = new JComboBox<>(new String[]{"Front Desk","Housekeeping","Kitchen Staff","Room Service","Manager","Accountant","Chef"});
        jobBox.setBounds(fx, y, fw, rh);
        UiHelper.styleComboBox(jobBox);
        contentArea.add(jobBox);
        y += rh + gap;

        addLbl(contentArea, "Salary", lx, y); fields[2] = addFld(contentArea, fx, y, fw, rh); y += rh + gap;
        addLbl(contentArea, "Phone",  lx, y); fields[3] = addFld(contentArea, fx, y, fw, rh); y += rh + gap;
        addLbl(contentArea, "CNIC", lx, y); fields[4] = addFld(contentArea, fx, y, fw, rh); y += rh + gap;
        addLbl(contentArea, "Email",  lx, y); fields[5] = addFld(contentArea, fx, y, fw, rh); y += rh + gap + 10;

        JButton saveBtn = UiHelper.createAccentButton("ADD EMPLOYEE");
        saveBtn.setBounds(lx, y, 180, 38);
        contentArea.add(saveBtn);

        JButton clrBtn = UiHelper.createDarkButton("Clear");
        clrBtn.setBounds(lx + 195, y, 110, 38);
        contentArea.add(clrBtn);

        // Decorative image
        JLabel img = new JLabel(UiHelper.loadIcon("icon/addemp.png", 260, 300));
        img.setBounds(w - 300, (h - 300) / 2, 260, 300);
        contentArea.add(img);

        saveBtn.addActionListener(e -> {
            String gender = rm.isSelected() ? "Male" : rf.isSelected() ? "Female" : null;
            try {
                conn c = new conn();
                c.statement.executeUpdate("insert into employee values('" +
                    fields[0].getText() + "','" + fields[1].getText() + "','" + gender + "','" +
                    jobBox.getSelectedItem() + "','" + fields[2].getText() + "','" +
                    fields[3].getText() + "','" + fields[5].getText() + "','" + fields[4].getText() + "')");
                JOptionPane.showMessageDialog(null, "Employee Added Successfully");
                for (JTextField f : fields) f.setText("");
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        clrBtn.addActionListener(e -> { for (JTextField f : fields) f.setText(""); bg.clearSelection(); });

        contentArea.revalidate();
        contentArea.repaint();
    }

    // Embed AddRoom form inside contentArea
    private void showAddRoom(int w, int h) {
        contentArea.removeAll();

        JLabel title = UiHelper.createTitleLabel("Add Room");
        title.setBounds(40, 18, 300, 34);
        contentArea.add(title);
        contentArea.add(UiHelper.createSeparator(0, 58, w));

        int lx = 40, fx = 230, fw = 200, rh = 32, gap = 14, y = 72;

        addLbl(contentArea, "Room Number", lx, y);
        JTextField roomNo = addFld(contentArea, fx, y, fw, rh); y += rh + gap;

        addLbl(contentArea, "Availability", lx, y);
        JComboBox<String> ava = new JComboBox<>(new String[]{"Available","Occupied"});
        ava.setBounds(fx, y, fw, rh); UiHelper.styleComboBox(ava); contentArea.add(ava); y += rh + gap;

        addLbl(contentArea, "Price", lx, y);
        JTextField price = addFld(contentArea, fx, y, fw, rh); y += rh + gap;

        addLbl(contentArea, "Cleaning Status", lx, y);
        JComboBox<String> clean = new JComboBox<>(new String[]{"Cleaned","Dirty"});
        clean.setBounds(fx, y, fw, rh); UiHelper.styleComboBox(clean); contentArea.add(clean); y += rh + gap;

        addLbl(contentArea, "Bed Type", lx, y);
        JComboBox<String> bed = new JComboBox<>(new String[]{"Single Bed","Double Bed"});
        bed.setBounds(fx, y, fw, rh); UiHelper.styleComboBox(bed); contentArea.add(bed); y += rh + gap + 10;

        JButton saveBtn = UiHelper.createAccentButton("ADD ROOM");
        saveBtn.setBounds(lx, y, 160, 38);
        contentArea.add(saveBtn);

        JButton clrBtn = UiHelper.createDarkButton("Clear");
        clrBtn.setBounds(lx + 175, y, 110, 38);
        contentArea.add(clrBtn);

        JLabel img = new JLabel(UiHelper.loadIcon("icon/roomser.png", 270, 270));
        img.setBounds(w - 310, (h - 270) / 2, 270, 270);
        contentArea.add(img);

        saveBtn.addActionListener(e -> {
            try {
                conn c = new conn();
                c.statement.executeUpdate(
                        "insert into room(roomnumber, availability, price, cleaning_status, bed_type) values('"
                                + roomNo.getText() + "','"
                                + ava.getSelectedItem() + "','"
                                + price.getText() + "','"
                                + clean.getSelectedItem() + "','"
                                + bed.getSelectedItem() + "')"
                );
                JOptionPane.showMessageDialog(null, "Room Added Successfully");
                roomNo.setText(""); price.setText("");
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        clrBtn.addActionListener(e -> { roomNo.setText(""); price.setText(""); });

        contentArea.revalidate();
        contentArea.repaint();
    }

    // Embed AddDriver form inside contentArea
    private void showAddDriver(int w, int h) {
        contentArea.removeAll();

        JLabel title = UiHelper.createTitleLabel("Add Driver Details");
        title.setBounds(40, 18, 340, 34);
        contentArea.add(title);
        contentArea.add(UiHelper.createSeparator(0, 58, w));

        int lx = 40, fx = 230, fw = 200, rh = 32, gap = 12, y = 72;

        addLbl(contentArea, "Name",        lx, y); JTextField name    = addFld(contentArea, fx, y, fw, rh); y += rh + gap;
        addLbl(contentArea, "Age",         lx, y); JTextField age     = addFld(contentArea, fx, y, fw, rh); y += rh + gap;

        addLbl(contentArea, "Gender", lx, y);
        JComboBox<String> gender = new JComboBox<>(new String[]{"Male","Female"});
        gender.setBounds(fx, y, fw, rh); UiHelper.styleComboBox(gender); contentArea.add(gender); y += rh + gap;

        addLbl(contentArea, "Car Company", lx, y); JTextField carC    = addFld(contentArea, fx, y, fw, rh); y += rh + gap;
        addLbl(contentArea, "Car Name",    lx, y); JTextField carN    = addFld(contentArea, fx, y, fw, rh); y += rh + gap;

        addLbl(contentArea, "Available", lx, y);
        JComboBox<String> avail = new JComboBox<>(new String[]{"YES","NO"});
        avail.setBounds(fx, y, fw, rh); UiHelper.styleComboBox(avail); contentArea.add(avail); y += rh + gap;

        addLbl(contentArea, "Location",    lx, y); JTextField loc     = addFld(contentArea, fx, y, fw, rh); y += rh + gap + 10;

        JButton saveBtn = UiHelper.createAccentButton("ADD DRIVER");
        saveBtn.setBounds(lx, y, 160, 38);
        contentArea.add(saveBtn);

        JButton clrBtn = UiHelper.createDarkButton("Clear");
        clrBtn.setBounds(lx + 175, y, 110, 38);
        contentArea.add(clrBtn);

        JLabel img = new JLabel(UiHelper.loadIcon("icon/license.png", 270, 270));
        img.setBounds(w - 310, (h - 270) / 2, 270, 270);
        contentArea.add(img);

        saveBtn.addActionListener(e -> {
            try {
                conn c = new conn();
                c.statement.executeUpdate("insert into driver values('" + name.getText() + "','" +
                    age.getText() + "','" + gender.getSelectedItem() + "','" +
                    carC.getText() + "','" + carN.getText() + "','" +
                    avail.getSelectedItem() + "','" + loc.getText() + "')");
                JOptionPane.showMessageDialog(null, "Driver Added Successfully");
                name.setText(""); age.setText(""); carC.setText(""); carN.setText(""); loc.setText("");
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        clrBtn.addActionListener(e -> {
            name.setText(""); age.setText(""); carC.setText(""); carN.setText(""); loc.setText("");
        });

        contentArea.revalidate();
        contentArea.repaint();
    }

    private void addLbl(JPanel p, String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 180, 32);
        l.setFont(UiHelper.LABEL_FONT);
        l.setForeground(UiHelper.TEXT_FG);
        p.add(l);
    }

    private JTextField addFld(JPanel p, int x, int y, int w, int h) {
        JTextField tf = UiHelper.createStyledField();
        tf.setBounds(x, y, w, h);
        p.add(tf);
        return tf;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int contW = 1240 - 260;
        int contH = 660;
        if      (e.getSource() == add_Employee) showAddEmployee(contW, contH);
        else if (e.getSource() == add_Room)     showAddRoom(contW, contH);
        else if (e.getSource() == add_Drivers)  showAddDriver(contW, contH);
        else if (e.getSource() == logout)       System.exit(102);
        else if (e.getSource() == back)        { new Dashboard(); setVisible(false); }
    }

    public static void main(String[] args) { new admin(); }
}
