package Hotel.Management.System;
import javax.swing.*;
import java.sql.ResultSet;
public class CustomerInfo extends JFrame {
    CustomerInfo() {
        JPanel panel = UiHelper.createGradientPanel(); UiHelper.configureWindow(this, panel, 1000, 600); add(panel); setTitle("Customer Information");
        JLabel title = UiHelper.createTitleLabel("Customer Information"); title.setBounds(20, 15, 320, 30); panel.add(title);
        panel.add(UiHelper.createSeparator(20, 52, 960));
        JTable table = new JTable(); UiHelper.styleTable(table); panel.add(UiHelper.createTableScrollPane(table, 20, 70, 960, 450));
        try { conn c = new conn(); ResultSet rs = c.statement.executeQuery("select * from customer"); table.setModel(UiHelper.buildTableModel(rs)); }
        catch (Exception e) { e.printStackTrace(); JOptionPane.showMessageDialog(this, "Unable to load customers."); }
        JButton back = UiHelper.createDarkButton("Back"); back.setBounds(440, 540, 120, 32); back.addActionListener(e -> dispose()); panel.add(back);
        setVisible(true);
    }
    public static void main(String[] args) { new CustomerInfo(); }
}
