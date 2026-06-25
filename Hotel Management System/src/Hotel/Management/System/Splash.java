package Hotel.Management.System;

import javax.swing.*;

public class Splash extends JFrame {
    Splash() {
        setTitle("Hotel Management System");
        setLayout(null);
        setSize(860, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel(UiHelper.loadIcon("icon/cccc.gif", 860, 600));
        label.setBounds(0, 0, 860, 600);
        add(label);

        setVisible(true);

        Timer timer = new Timer(3000, e -> {
            new Login();
            dispose();
        });
        timer.setRepeats(false);
        timer.start();
    }

    public static void main(String[] args) {
        new Splash();
    }
}
