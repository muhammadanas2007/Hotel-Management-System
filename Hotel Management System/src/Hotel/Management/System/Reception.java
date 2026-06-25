package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.util.Date;

public class Reception extends JFrame {
    private JPanel contentArea;
    private int contentWidth;
    private int contentHeight;

    Reception() {
        setTitle("Reception");
        setLayout(null);
        setSize(1180, 660);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        int sidebarWidth = 250;
        contentWidth = 1180 - sidebarWidth;
        contentHeight = 660;

        JPanel sidebar = UiHelper.createSidebarPanel();
        sidebar.setBounds(0, 0, sidebarWidth, 660);
        add(sidebar);

        JLabel sideTitle = new JLabel("Reception");
        sideTitle.setBounds(20, 20, 180, 30);
        sideTitle.setFont(UiHelper.TITLE_FONT);
        sideTitle.setForeground(Color.WHITE);
        sidebar.add(sideTitle);

        String[] labels = {
                "New Customer Form", "Room", "Department", "All Employee Info", "Customer Info",
                "Manager Info", "Check Out", "Update Check-In", "Update Room Status", "Pick Up Service",
                "Search Room"
        };

        JButton[] buttons = new JButton[labels.length];
        int y = 80;
        for (int i = 0; i < labels.length; i++) {
            buttons[i] = UiHelper.createSidebarButton(labels[i]);
            buttons[i].setBounds(20, y, 210, 34);
            sidebar.add(buttons[i]);
            y += 42;
        }

        JButton logoutButton = UiHelper.createDarkButton("Logout");
        logoutButton.setBounds(20, 585, 100, 36);
        sidebar.add(logoutButton);

        JButton backButton = UiHelper.createDarkButton("Back");
        backButton.setBounds(130, 585, 100, 36);
        sidebar.add(backButton);

        contentArea = UiHelper.createGradientPanel();
        contentArea.setBounds(sidebarWidth, 0, contentWidth, contentHeight);
        add(contentArea);

        showWelcome();

        buttons[0].addActionListener(e -> showNewCustomer());
        buttons[1].addActionListener(e -> showTable("Room Status", "select * from room", "icon/roomm.png"));
        buttons[2].addActionListener(e -> showTable("Departments", "select * from department", null));
        buttons[3].addActionListener(e -> showTable("All Employees", "select * from employee", null));
        buttons[4].addActionListener(e -> showTable("Customer Information", "select * from customer", null));
        buttons[5].addActionListener(e -> showTable("Manager Information", "select * from employee where job='Manager'", null));
        buttons[6].addActionListener(e -> showCheckOut());
        buttons[7].addActionListener(e -> showUpdateCheck());
        buttons[8].addActionListener(e -> showUpdateRoom());
        buttons[9].addActionListener(e -> showPickUp());
        buttons[10].addActionListener(e -> showSearchRoom());

        logoutButton.addActionListener(e -> System.exit(0));
        backButton.addActionListener(e -> {
            new Dashboard();
            dispose();
        });

        setVisible(true);
    }

    private void clearContent() {
        contentArea.removeAll();
        contentArea.repaint();
        contentArea.revalidate();
    }

    private JLabel createLabel(String text, int x, int y, int w) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, w, 30);
        l.setFont(UiHelper.LABEL_FONT);
        l.setForeground(UiHelper.TEXT_FG);
        return l;
    }

    private JTextField createField(int x, int y, int w) {
        JTextField f = UiHelper.createStyledField();
        f.setBounds(x, y, w, 30);
        return f;
    }

    private JLabel createValueLabel(int x, int y, int w) {
        JLabel l = new JLabel();
        l.setBounds(x, y, w, 30);
        l.setFont(UiHelper.INPUT_FONT);
        l.setForeground(UiHelper.TEXT_FG);
        return l;
    }

    private void loadAvailableDrivers(JComboBox<String> driverBox) {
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

    private void showWelcome() {
        clearContent();
        JLabel title = UiHelper.createTitleLabel("Reception");
        title.setBounds(30, 20, 220, 30);
        contentArea.add(title);
        contentArea.add(UiHelper.createSeparator(30, 58, contentWidth - 60));

        JLabel image = new JLabel(UiHelper.loadIcon("icon/a.gif", 500, 350));
        image.setBounds((contentWidth - 500) / 2, 120, 500, 350);
        contentArea.add(image);

        JLabel text = new JLabel("Select an option from the left panel", SwingConstants.CENTER);
        text.setBounds(180, 500, 500, 30);
        text.setFont(UiHelper.LABEL_FONT);
        text.setForeground(UiHelper.TEXT_FG);
        contentArea.add(text);

        contentArea.repaint();
        contentArea.revalidate();
    }

    private void showTable(String heading, String query, String iconPath) {
        clearContent();
        JLabel title = UiHelper.createTitleLabel(heading);
        title.setBounds(30, 20, 320, 30);
        contentArea.add(title);
        contentArea.add(UiHelper.createSeparator(30, 58, contentWidth - 60));
        if (iconPath != null) {
            JLabel icon = new JLabel(UiHelper.loadIcon(iconPath, 90, 90));
            icon.setBounds(contentWidth - 130, 10, 90, 90);
            contentArea.add(icon);
        }
        JTable table = new JTable();
        UiHelper.styleTable(table);
        contentArea.add(UiHelper.createTableScrollPane(table, 20, 80, contentWidth - 40, contentHeight - 160));
        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery(query);
            table.setModel(UiHelper.buildTableModel(rs));
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Unable to load data.");
        }
        JButton close = UiHelper.createDarkButton("Close");
        close.setBounds((contentWidth - 120) / 2, contentHeight - 55, 120, 32);
        close.addActionListener(e -> showWelcome());
        contentArea.add(close);
        contentArea.repaint();
        contentArea.revalidate();
    }

    private void showNewCustomer() {
        clearContent();
        JLabel title = UiHelper.createTitleLabel("New Customer Form");
        title.setBounds(30, 20, 320, 30);
        contentArea.add(title);
        contentArea.add(UiHelper.createSeparator(30, 58, contentWidth - 60));

        JLabel image = new JLabel(UiHelper.loadIcon("icon/customer.png", 190, 190));
        image.setBounds(contentWidth - 240, 140, 190, 190);
        contentArea.add(image);

        int lx = 40, fx = 250, fw = 210, rh = 30, gap = 12, y = 85;

        JLabel idL = createLabel("ID Type", lx, y, 180);
        contentArea.add(idL);
        JComboBox<String> idBox = new JComboBox<>(new String[]{"Passport", "CNIC", "Voter Id", "Driving License"});
        UiHelper.styleComboBox(idBox);
        idBox.setBounds(fx, y, fw, rh);
        contentArea.add(idBox);
        y += rh + gap;

        JLabel numL = createLabel("Number", lx, y, 180);
        contentArea.add(numL);
        JTextField num = createField(fx, y, fw);
        contentArea.add(num);
        y += rh + gap;

        JLabel nameL = createLabel("Name", lx, y, 180);
        contentArea.add(nameL);
        JTextField name = createField(fx, y, fw);
        contentArea.add(name);
        y += rh + gap;

        JLabel genderL = createLabel("Gender", lx, y, 180);
        contentArea.add(genderL);
        JRadioButton rm = new JRadioButton("Male");
        JRadioButton rf = new JRadioButton("Female");
        UiHelper.styleRadio(rm);
        UiHelper.styleRadio(rf);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rm);
        genderGroup.add(rf);
        rm.setBounds(fx, y, 80, rh);
        rf.setBounds(fx + 90, y, 90, rh);
        contentArea.add(rm);
        contentArea.add(rf);
        y += rh + gap;

        JLabel countryL = createLabel("Country", lx, y, 180);
        contentArea.add(countryL);
        JTextField country = createField(fx, y, fw);
        contentArea.add(country);
        y += rh + gap;

        JLabel pickupL = createLabel("Pick Up Car Service", lx, y, 180);
        contentArea.add(pickupL);
        JComboBox<String> pickupServiceBox = new JComboBox<>(new String[]{"NO", "YES"});
        UiHelper.styleComboBox(pickupServiceBox);
        pickupServiceBox.setBounds(fx, y, fw, rh);
        contentArea.add(pickupServiceBox);
        y += rh + gap;

        JLabel driverL = createLabel("Driver / Car / City", lx, y, 180);
        contentArea.add(driverL);
        JComboBox<String> driverBox = new JComboBox<>();
        UiHelper.styleComboBox(driverBox);
        driverBox.setBounds(fx, y, fw + 120, rh);
        driverBox.setEnabled(false);
        contentArea.add(driverBox);
        y += rh + gap;

        pickupServiceBox.addActionListener(e -> {
            if ("YES".equals(pickupServiceBox.getSelectedItem())) {
                driverBox.setEnabled(true);
                loadAvailableDrivers(driverBox);
            } else {
                driverBox.removeAllItems();
                driverBox.setEnabled(false);
            }
        });

        JLabel roomL = createLabel("Room Number", lx, y, 180);
        contentArea.add(roomL);
        Choice roomChoice = new Choice();
        roomChoice.setBounds(fx, y, fw, rh);
        roomChoice.setFont(UiHelper.INPUT_FONT);
        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select * from room where availability='Available'");
            while (rs.next()) roomChoice.add(rs.getString("roomnumber"));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        contentArea.add(roomChoice);
        y += rh + gap;

        JLabel ciL = createLabel("Check-In", lx, y, 180);
        contentArea.add(ciL);
        JLabel date = createValueLabel(fx, y, 300);
        date.setText(String.valueOf(new Date()));
        contentArea.add(date);
        y += rh + gap;

        JLabel depL = createLabel("Deposit", lx, y, 180);
        contentArea.add(depL);
        JTextField dep = createField(fx, y, fw);
        contentArea.add(dep);
        y += rh + gap + 10;

        JButton add = UiHelper.createAccentButton("Add Customer");
        add.setBounds(lx + 20, y, 160, 36);
        contentArea.add(add);
        JButton clear = UiHelper.createDarkButton("Clear");
        clear.setBounds(lx + 200, y, 110, 36);
        contentArea.add(clear);

        add.addActionListener(e -> {
            String gender = rm.isSelected() ? "Male" : rf.isSelected() ? "Female" : "";
            String pickupService = (String) pickupServiceBox.getSelectedItem();
            String pickupDriver = "";
            try {
                conn c = new conn();
                String room = roomChoice.getSelectedItem();
                if ("YES".equals(pickupService) && driverBox.getSelectedItem() != null) {
                    String selected = (String) driverBox.getSelectedItem();
                    if (!"No available driver".equals(selected)) {
                        pickupDriver = selected.split(" - ")[0].trim();
                    }
                }
                c.statement.executeUpdate(
                    "insert into customer(document, number, name, gender, country, roomnumber, checkintime, deposit, pickup_service, pickup_driver) values('"
                    + idBox.getSelectedItem() + "','" + num.getText() + "','" + name.getText() + "','"
                    + gender + "','" + country.getText() + "','" + room + "','" + date.getText() + "','"
                    + dep.getText() + "','" + pickupService + "','" + pickupDriver + "')"
                );
                c.statement.executeUpdate("update room set availability='Occupied' where roomnumber='" + room + "'");
                if ("YES".equals(pickupService) && !pickupDriver.isEmpty()) {
                    c.statement.executeUpdate("update driver set available='NO' where name='" + pickupDriver + "'");
                }
                JOptionPane.showMessageDialog(this, "Customer Added Successfully");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Unable to add customer.");
            }
        });

        clear.addActionListener(e -> {
            num.setText("");
            name.setText("");
            country.setText("");
            dep.setText("");
            genderGroup.clearSelection();
            pickupServiceBox.setSelectedIndex(0);
            driverBox.removeAllItems();
            driverBox.setEnabled(false);
        });

        contentArea.repaint();
        contentArea.revalidate();
    }

    private void showCheckOut() {
        clearContent();
        int lx = 40, vx = 260, vw = 320, rh = 30, gap = 12, y = 90;
        JLabel title = UiHelper.createTitleLabel("Check-Out");
        title.setBounds(30, 20, 220, 30);
        contentArea.add(title);
        contentArea.add(UiHelper.createSeparator(30, 58, contentWidth - 60));

        JLabel cid = createLabel("Customer ID", lx, y, 180);
        contentArea.add(cid);
        Choice ch = new Choice();
        ch.setBounds(vx, y, vw, rh);
        ch.setFont(UiHelper.INPUT_FONT);
        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select * from customer");
            while (rs.next()) ch.add(rs.getString("number"));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        contentArea.add(ch);
        y += rh + gap;

        JLabel roomT = createLabel("Room Number", lx, y, 180);
        contentArea.add(roomT);
        JLabel roomV = createValueLabel(vx, y, vw);
        contentArea.add(roomV);
        y += rh + gap;

        JLabel ciT = createLabel("Check-In Time", lx, y, 180);
        contentArea.add(ciT);
        JLabel ciV = createValueLabel(vx, y, vw + 100);
        contentArea.add(ciV);
        y += rh + gap;

        JLabel coT = createLabel("Check-Out Time", lx, y, 180);
        contentArea.add(coT);
        JLabel coV = createValueLabel(vx, y, vw + 170);
        coV.setText(String.valueOf(new Date()));
        contentArea.add(coV);
        y += rh + gap + 16;

        JButton check = UiHelper.createDarkButton("Check");
        check.setBounds(lx, y, 130, 35);
        contentArea.add(check);
        JButton cancel = UiHelper.createDarkButton("Cancel");
        cancel.setBounds(lx + 145, y, 130, 35);
        contentArea.add(cancel);
        JButton co = UiHelper.createAccentButton("Check-Out");
        co.setBounds(lx + 290, y, 140, 35);
        contentArea.add(co);

        check.addActionListener(e -> {
            try {
                conn c = new conn();
                ResultSet rs = c.statement.executeQuery("select * from customer where number='" + ch.getSelectedItem() + "'");
                if (rs.next()) {
                    roomV.setText(rs.getString("roomnumber"));
                    ciV.setText(rs.getString("checkintime"));
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Unable to load customer details.");
            }
        });

        co.addActionListener(e -> {
            try {
                conn c = new conn();
                String customerNo = ch.getSelectedItem();
                String roomNo = roomV.getText();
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
                JOptionPane.showMessageDialog(this, "Checked Out Successfully");
                showWelcome();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Unable to check out.");
            }
        });

        cancel.addActionListener(e -> showWelcome());
        contentArea.repaint();
        contentArea.revalidate();
    }

    private void showUpdateCheck() {
        clearContent();
        JLabel title = UiHelper.createTitleLabel("Update Check-In Details");
        title.setBounds(contentWidth - 900, 20, 340, 30);
        title.setBounds(30, 20, 340, 30);
        contentArea.add(title);
        contentArea.add(UiHelper.createSeparator(30, 58, contentWidth - 60));

        JLabel image = new JLabel(UiHelper.loadIcon("icon/updated.png", 200, 200));
        image.setBounds(contentWidth - 250, 110, 200, 200);
        contentArea.add(image);

        int lx = 40, fx = 260, fw = 210, rh = 30, gap = 12, y = 90;
        JLabel cid = createLabel("Customer ID", lx, y, 180);
        contentArea.add(cid);
        Choice cch = new Choice();
        cch.setBounds(fx, y, fw, rh);
        cch.setFont(UiHelper.INPUT_FONT);
        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select * from customer");
            while (rs.next()) cch.add(rs.getString("number"));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        contentArea.add(cch);
        y += rh + gap;

        JLabel roomL = createLabel("Room Number", lx, y, 180);
        contentArea.add(roomL);
        JTextField room = createField(fx, y, fw);
        contentArea.add(room);
        y += rh + gap;

        JLabel nameL = createLabel("Name", lx, y, 180);
        contentArea.add(nameL);
        JTextField name = createField(fx, y, fw);
        contentArea.add(name);
        y += rh + gap;

        JLabel ciL = createLabel("Checked-In", lx, y, 180);
        contentArea.add(ciL);
        JTextField ci = createField(fx, y, fw);
        contentArea.add(ci);
        y += rh + gap;

        JLabel depL = createLabel("Amount Paid (Rs)", lx, y, 180);
        contentArea.add(depL);
        JTextField dep = createField(fx, y, fw);
        contentArea.add(dep);
        y += rh + gap;

        JLabel penL = createLabel("Pending (Rs)", lx, y, 180);
        contentArea.add(penL);
        JTextField pen = createField(fx, y, fw);
        pen.setEditable(false);
        contentArea.add(pen);
        y += rh + gap + 10;

        JButton load = UiHelper.createDarkButton("Load");
        load.setBounds(lx, y, 120, 35);
        contentArea.add(load);
        JButton upd = UiHelper.createAccentButton("Update");
        upd.setBounds(lx + 135, y, 120, 35);
        contentArea.add(upd);
        JButton cancel = UiHelper.createDarkButton("Cancel");
        cancel.setBounds(lx + 270, y, 120, 35);
        contentArea.add(cancel);

        load.addActionListener(e -> {
            try {
                conn c = new conn();
                ResultSet rs = c.statement.executeQuery("select * from customer where number='" + cch.getSelectedItem() + "'");
                if (rs.next()) {
                    room.setText(rs.getString("roomnumber"));
                    name.setText(rs.getString("name"));
                    ci.setText(rs.getString("checkintime"));
                    dep.setText(rs.getString("deposit"));
                }
                ResultSet rr = c.statement.executeQuery("select * from room where roomnumber='" + room.getText() + "'");
                if (rr.next()) {
                    String priceText = rr.getString("price");
                    if (priceText != null && priceText.matches("\\d+")) {
                        int price = Integer.parseInt(priceText);
                        int deposit = Integer.parseInt(dep.getText().trim().isEmpty() ? "0" : dep.getText().trim());
                        pen.setText(String.valueOf(price - deposit));
                    } else {
                        pen.setText("");
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Unable to load check-in details.");
            }
        });

        upd.addActionListener(e -> {
            try {
                conn c = new conn();
                c.statement.executeUpdate("update customer set roomnumber='" + room.getText() + "', name='" + name.getText() + "', checkintime='" + ci.getText() + "', deposit='" + dep.getText() + "' where number='" + cch.getSelectedItem() + "'");
                JOptionPane.showMessageDialog(this, "Updated Successfully");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Unable to update check-in details.");
            }
        });

        cancel.addActionListener(e -> showWelcome());
        contentArea.repaint();
        contentArea.revalidate();
    }

    private void showUpdateRoom() {
        clearContent();
        JLabel title = UiHelper.createTitleLabel("Update Room Status");
        title.setBounds(30, 20, 300, 30);
        contentArea.add(title);
        contentArea.add(UiHelper.createSeparator(30, 58, contentWidth - 60));

        JLabel image = new JLabel(UiHelper.loadIcon("icon/update.png", 200, 200));
        image.setBounds(contentWidth - 250, 110, 200, 200);
        contentArea.add(image);

        int lx = 40, fx = 260, fw = 210, rh = 30, gap = 12, y = 90;
        JLabel cid = createLabel("Customer ID (Optional)", lx, y, 180);
        contentArea.add(cid);
        Choice ch = new Choice();
        ch.setBounds(fx, y, fw, rh);
        ch.setFont(UiHelper.INPUT_FONT);
        ch.add("");
        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select * from customer");
            while (rs.next()) ch.add(rs.getString("number"));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        contentArea.add(ch);
        y += rh + gap;

        JLabel roomL = createLabel("Room Number", lx, y, 180);
        contentArea.add(roomL);
        JTextField room = createField(fx, y, fw);
        contentArea.add(room);
        y += rh + gap;

        JLabel avaL = createLabel("Availability", lx, y, 180);
        contentArea.add(avaL);
        JComboBox<String> availabilityBox = new JComboBox<>(new String[]{"Available", "Occupied"});
        UiHelper.styleComboBox(availabilityBox);
        availabilityBox.setBounds(fx, y, fw, rh);
        contentArea.add(availabilityBox);
        y += rh + gap;

        JLabel cleanL = createLabel("Clean Status", lx, y, 180);
        contentArea.add(cleanL);
        JComboBox<String> cleanBox = new JComboBox<>(new String[]{"Cleaned", "Dirty"});
        UiHelper.styleComboBox(cleanBox);
        cleanBox.setBounds(fx, y, fw, rh);
        contentArea.add(cleanBox);
        y += rh + gap + 10;

        JButton load = UiHelper.createDarkButton("Load");
        load.setBounds(lx, y, 120, 35);
        contentArea.add(load);
        JButton upd = UiHelper.createAccentButton("Update");
        upd.setBounds(lx + 135, y, 120, 35);
        contentArea.add(upd);
        JButton cancel = UiHelper.createDarkButton("Cancel");
        cancel.setBounds(lx + 270, y, 120, 35);
        contentArea.add(cancel);

        load.addActionListener(e -> {
            try {
                conn c = new conn();
                String roomNo = room.getText().trim();
                if (roomNo.isEmpty() && ch.getSelectedItem() != null && !ch.getSelectedItem().trim().isEmpty()) {
                    ResultSet cr = c.statement.executeQuery("select * from customer where number='" + ch.getSelectedItem() + "'");
                    if (cr.next()) {
                        roomNo = cr.getString("roomnumber");
                        room.setText(roomNo);
                    }
                }
                if (roomNo.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter a room number or select a customer ID.");
                    return;
                }
                ResultSet rr = c.statement.executeQuery("select * from room where roomnumber='" + roomNo + "'");
                if (rr.next()) {
                    availabilityBox.setSelectedItem(rr.getString("availability"));
                    cleanBox.setSelectedItem(rr.getString("cleaning_status"));
                } else {
                    JOptionPane.showMessageDialog(this, "Room not found.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Unable to load room details.");
            }
        });

        upd.addActionListener(e -> {
            try {
                String roomNo = room.getText().trim();
                if (roomNo.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter a room number first.");
                    return;
                }
                conn c = new conn();
                c.statement.executeUpdate(
                    "update room set availability='" + availabilityBox.getSelectedItem() +
                    "', cleaning_status='" + cleanBox.getSelectedItem() +
                    "' where roomnumber='" + roomNo + "'"
                );
                JOptionPane.showMessageDialog(this, "Updated Successfully");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Unable to update room status.");
            }
        });

        cancel.addActionListener(e -> showWelcome());
        contentArea.repaint();
        contentArea.revalidate();
    }

    private void showPickUp() {
        clearContent();
        JLabel title = UiHelper.createTitleLabel("Pick Up Service");
        title.setBounds(30, 20, 260, 30);
        contentArea.add(title);
        contentArea.add(UiHelper.createSeparator(30, 58, contentWidth - 60));

        JLabel carLabel = createLabel("Type of Car", 30, 85, 120);
        contentArea.add(carLabel);

        JComboBox<String> carBox = new JComboBox<>();
        UiHelper.styleComboBox(carBox);
        carBox.setBounds(165, 82, 200, 30);
        contentArea.add(carBox);

        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select * from driver");
            while (rs.next()) carBox.addItem(rs.getString("carname"));
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        JTable table = new JTable();
        UiHelper.styleTable(table);
        contentArea.add(UiHelper.createTableScrollPane(table, 20, 130, contentWidth - 40, contentHeight - 210));
        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select * from driver");
            table.setModel(UiHelper.buildTableModel(rs));
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        JButton displayButton = UiHelper.createAccentButton("Display");
        displayButton.setBounds((contentWidth / 2) - 150, contentHeight - 58, 130, 35);
        contentArea.add(displayButton);
        JButton closeButton = UiHelper.createDarkButton("Close");
        closeButton.setBounds((contentWidth / 2) + 20, contentHeight - 58, 130, 35);
        contentArea.add(closeButton);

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

        closeButton.addActionListener(e -> showWelcome());
        contentArea.repaint();
        contentArea.revalidate();
    }

    private void showSearchRoom() {
        clearContent();
        JLabel title = UiHelper.createTitleLabel("Search Room");
        title.setBounds(30, 20, 260, 30);
        contentArea.add(title);
        contentArea.add(UiHelper.createSeparator(30, 58, contentWidth - 60));

        JLabel bedLabel = createLabel("Bed Type", 30, 85, 100);
        contentArea.add(bedLabel);
        JComboBox<String> bedBox = new JComboBox<>(new String[]{"Single Bed", "Double Bed"});
        UiHelper.styleComboBox(bedBox);
        bedBox.setBounds(145, 82, 150, 30);
        contentArea.add(bedBox);

        JCheckBox availableOnlyBox = new JCheckBox("Only Display Available");
        availableOnlyBox.setBounds(315, 82, 220, 30);
        availableOnlyBox.setFont(UiHelper.INPUT_FONT);
        availableOnlyBox.setForeground(UiHelper.TEXT_FG);
        availableOnlyBox.setBackground(UiHelper.BG_PANEL);
        availableOnlyBox.setOpaque(true);
        contentArea.add(availableOnlyBox);

        JTable table = new JTable();
        UiHelper.styleTable(table);
        contentArea.add(UiHelper.createTableScrollPane(table, 20, 130, contentWidth - 40, contentHeight - 210));

        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select * from room");
            table.setModel(UiHelper.buildTableModel(rs));
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        JButton searchButton = UiHelper.createAccentButton("Search");
        searchButton.setBounds((contentWidth / 2) - 150, contentHeight - 58, 130, 35);
        contentArea.add(searchButton);
        JButton closeButton = UiHelper.createDarkButton("Close");
        closeButton.setBounds((contentWidth / 2) + 20, contentHeight - 58, 130, 35);
        contentArea.add(closeButton);

        searchButton.addActionListener(e -> {
            try {
                conn c = new conn();
                String bed = (String) bedBox.getSelectedItem();
                String query = "select * from room where bed_type='" + bed + "'";
                String queryAvailable = "select * from room where availability='Available' and bed_type='" + bed + "'";
                ResultSet rs = c.statement.executeQuery(availableOnlyBox.isSelected() ? queryAvailable : query);
                table.setModel(UiHelper.buildTableModel(rs));
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Unable to load rooms.");
            }
        });

        closeButton.addActionListener(e -> showWelcome());
        contentArea.repaint();
        contentArea.revalidate();
    }

    public static void main(String[] args) {
        new Reception();
    }
}
