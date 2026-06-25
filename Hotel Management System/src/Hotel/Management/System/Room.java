package Hotel.Management.System;
import javax.swing.*;
import java.sql.ResultSet;
public class Room extends JFrame {
    Room() {
        JPanel panel = UiHelper.createGradientPanel(); UiHelper.configureWindow(this, panel, 900, 580); add(panel); setTitle("Room Status");
        JLabel title = UiHelper.createTitleLabel("Room Status"); title.setBounds(20, 15, 220, 30); panel.add(title);
        panel.add(UiHelper.createSeparator(20, 52, 860));
        JLabel iconLabel = new JLabel(UiHelper.loadIcon("icon/roomm.png", 90, 90)); iconLabel.setBounds(780, 5, 90, 90); panel.add(iconLabel);
        JTable table = new JTable(); UiHelper.styleTable(table); panel.add(UiHelper.createTableScrollPane(table, 20, 70, 860, 440));
        try { conn c = new conn(); ResultSet rs = c.statement.executeQuery("select * from room"); table.setModel(UiHelper.buildTableModel(rs)); }
        catch (Exception e) { e.printStackTrace(); JOptionPane.showMessageDialog(this, "Unable to load rooms."); }
        JButton back = UiHelper.createDarkButton("Back"); back.setBounds(390, 525, 120, 32); back.addActionListener(e -> dispose()); panel.add(back);
        setVisible(true);
    }
    public static void main(String[] args) { new Room(); }
}
