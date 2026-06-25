package Hotel.Management.System;
import javax.swing.*;
import java.sql.ResultSet;
public class ManagerInfo extends JFrame {
    ManagerInfo() {
        JPanel panel = UiHelper.createGradientPanel(); UiHelper.configureWindow(this, panel, 1000, 600); add(panel); setTitle("Manager Information");
        JLabel title = UiHelper.createTitleLabel("Manager Information"); title.setBounds(20, 15, 300, 30); panel.add(title);
        panel.add(UiHelper.createSeparator(20, 52, 960));
        JTable table = new JTable(); UiHelper.styleTable(table); panel.add(UiHelper.createTableScrollPane(table, 20, 70, 960, 450));
        try { conn c = new conn(); ResultSet rs = c.statement.executeQuery("select * from employee where job='Manager'"); table.setModel(UiHelper.buildTableModel(rs)); }
        catch (Exception e) { e.printStackTrace(); JOptionPane.showMessageDialog(this, "Unable to load managers."); }
        JButton back = UiHelper.createDarkButton("Back"); back.setBounds(440, 540, 120, 32); back.addActionListener(e -> dispose()); panel.add(back);
        setVisible(true);
    }
    public static void main(String[] args) { new ManagerInfo(); }
}
