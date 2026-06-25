package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame implements ActionListener {

    JButton rec, add;

    Dashboard() {
        super("HOTEL MANAGEMENT SYSTEM");

        int W = 1240;
        int H = 660;

        // Background GIF ko full frame par stretch karke draw karne ke liye
        java.net.URL bgUrl = UiHelper.class.getClassLoader().getResource("icon/Dashboard.gif");
        if (bgUrl == null) {
            bgUrl = ClassLoader.getSystemResource("icon/Dashboard.gif");
        }
        if (bgUrl == null) {
            bgUrl = Thread.currentThread().getContextClassLoader().getResource("icon/Dashboard.gif");
        }

        ImageIcon bgIcon = (bgUrl != null) ? new ImageIcon(bgUrl) : new ImageIcon();

        JPanel bgPanel = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (bgIcon.getImage() != null) {
                    g.drawImage(bgIcon.getImage(), 0, 0, getWidth(), getHeight(), this);
                }
            }
        };

        bgPanel.setBounds(0, 0, W, H);
        setContentPane(bgPanel);

        // centred card positions
        int cardW = 230;
        int cardH = 260;
        int spacing = 120;
        int totalW = cardW * 2 + spacing;
        int startX = (W - totalW) / 2;
        int cardY = (H - cardH) / 2 - 20;

        // Reception card
        JPanel recCard = UiHelper.createCardPanel();
        recCard.setBounds(startX, cardY, cardW, cardH);

        JLabel recImg = new JLabel(UiHelper.loadIcon("icon/Reception.png", 170, 160));
        recImg.setBounds((cardW - 170) / 2, 14, 170, 160);
        recCard.add(recImg);

        rec = UiHelper.createAccentButton("RECEPTION");
        rec.setBounds(15, 186, cardW - 30, 40);
        rec.addActionListener(this);
        recCard.add(rec);

        // Admin card
        JPanel adminCard = UiHelper.createCardPanel();
        adminCard.setBounds(startX + cardW + spacing, cardY, cardW, cardH);

        JLabel adminImg = new JLabel(UiHelper.loadIcon("icon/boss.png", 170, 160));
        adminImg.setBounds((cardW - 170) / 2, 14, 170, 160);
        adminCard.add(adminImg);

        add = UiHelper.createAccentButton("ADMIN");
        add.setBounds(15, 186, cardW - 30, 40);
        add.addActionListener(this);
        adminCard.add(add);

        // Title overlay
        JLabel title = new JLabel("HOTEL MANAGEMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setBounds(0, cardY - 60, W, 40);

        // Close button
        JButton closeBtn = UiHelper.createDarkButton("Close");
        closeBtn.setBounds((W - 130) / 2, H - 50, 130, 36);
        closeBtn.addActionListener(e -> System.exit(0));

        // Add all components on background panel
        bgPanel.add(title);
        bgPanel.add(recCard);
        bgPanel.add(adminCard);
        bgPanel.add(closeBtn);

        setLayout(null);
        UiHelper.configureWindow(this, null, W, H);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == rec) {
            new Reception();
            setVisible(false);
        } else {
            new Login2();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}