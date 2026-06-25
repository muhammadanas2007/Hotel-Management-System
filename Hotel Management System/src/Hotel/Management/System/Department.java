package Hotel.Management.System;
import javax.swing.*;
import java.sql.ResultSet;
public class Department extends JFrame {
    Department() {
        JPanel panel = UiHelper.createGradientPanel();
        UiHelper.configureWindow(this, panel, 700, 500);
        add(panel); setTitle("Departments");
        JLabel title = UiHelper.createTitleLabel("Departments"); title.setBounds(20, 15, 250, 30); panel.add(title);
        panel.add(UiHelper.createSeparator(20, 52, 660));
        JTable table = new JTable(); UiHelper.styleTable(table);
        panel.add(UiHelper.createTableScrollPane(table, 20, 70, 660, 360));
        try { conn c = new conn(); ResultSet rs = c.statement.executeQuery("select * from department"); table.setModel(UiHelper.buildTableModel(rs)); }
        catch (Exception e) { e.printStackTrace(); JOptionPane.showMessageDialog(this, "Unable to load departments."); }
        JButton back = UiHelper.createDarkButton("Back"); back.setBounds(290, 445, 120, 32); back.addActionListener(e -> dispose()); panel.add(back);
        setVisible(true);
    }
    public static void main(String[] args) { new Department(); }
}
