package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JTextField     textField1;
    JPasswordField passwordField1;
    JButton b1, b2;

    Login() {
        JPanel panel = UiHelper.createGradientPanel();
        UiHelper.configureWindow(this, panel, 560, 270);
        add(panel);

        // Title
        JLabel title = UiHelper.createTitleLabel("Hotel Login");
        title.setBounds(40, 8, 220, 32);
        panel.add(title);

        // Username
        JLabel label1 = new JLabel("Username");
        label1.setBounds(40, 52, 100, 26);
        label1.setFont(UiHelper.LABEL_FONT);
        label1.setForeground(UiHelper.TEXT_FG);
        panel.add(label1);

        textField1 = UiHelper.createStyledField();
        textField1.setBounds(150, 52, 160, 30);
        panel.add(textField1);

        // Password
        JLabel label2 = new JLabel("Password");
        label2.setBounds(40, 100, 100, 26);
        label2.setFont(UiHelper.LABEL_FONT);
        label2.setForeground(UiHelper.TEXT_FG);
        panel.add(label2);

        passwordField1 = UiHelper.createStyledPasswordField();
        passwordField1.setBounds(150, 100, 160, 30);
        panel.add(passwordField1);

        // Buttons
        b1 = UiHelper.createAccentButton("Login");
        b1.setBounds(40, 160, 130, 34);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = UiHelper.createDarkButton("Cancel");
        b2.setBounds(185, 160, 130, 34);
        b2.addActionListener(this);
        panel.add(b2);

        // Decorative image
        JLabel imgLabel = new JLabel(UiHelper.loadIcon("icon/login.png", 200, 240));
        imgLabel.setBounds(330, 10, 200, 240);
        panel.add(imgLabel);

        // Separator
        panel.add(UiHelper.createSeparator(30, 48, 300));

        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            try {
                conn c    = new conn();
                String user = textField1.getText();
                String pass = passwordField1.getText();
                String q  = "select * from login where username = '" + user + "' and password = '" + pass + "'";
                ResultSet rs = c.statement.executeQuery(q);
                if (rs.next()) { new Dashboard(); setVisible(false); }
                else JOptionPane.showMessageDialog(null, "Invalid credentials.");
            } catch (Exception E) { E.printStackTrace(); }
        } else {
            System.exit(102);
        }
    }

    public static void main(String[] args) { new Login(); }
}
