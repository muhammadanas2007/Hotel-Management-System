package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddEmployee extends JFrame implements ActionListener {

    JTextField nameText, ageText, salaryText, phoneText, cnicText, emailText;
    JRadioButton radioButtonM, radioButtonF;
    JComboBox comboBox;
    JButton add, back;

    AddEmployee() {
        JPanel panel = UiHelper.createGradientPanel();
        UiHelper.configureWindow(this, panel, 860, 520);
        add(panel);

        JLabel title = UiHelper.createTitleLabel("Add Employee Details");
        title.setBounds(40, 12, 380, 32);
        panel.add(title);
        panel.add(UiHelper.createSeparator(0, 50, 860));

        int lx = 40, fx = 210, fw = 170, rh = 30, gap = 10, y = 62;

        addLabel(panel, "Name",   lx, y); nameText   = addField(panel, fx, y, fw, rh); y += rh + gap;
        addLabel(panel, "Age",    lx, y); ageText    = addField(panel, fx, y, fw, rh); y += rh + gap;

        addLabel(panel, "Gender", lx, y);
        radioButtonM = new JRadioButton("MALE");
        radioButtonM.setBounds(fx, y, 80, rh);
        UiHelper.styleRadio(radioButtonM);
        panel.add(radioButtonM);
        radioButtonF = new JRadioButton("FEMALE");
        radioButtonF.setBounds(fx + 85, y, 95, rh);
        UiHelper.styleRadio(radioButtonF);
        panel.add(radioButtonF);
        y += rh + gap;

        addLabel(panel, "Job", lx, y);
        comboBox = new JComboBox(new String[]{"Front Desk","Housekeeping","Kitchen Staff","Room Service","Manager","Accountant","Chef"});
        comboBox.setBounds(fx, y, fw, rh);
        UiHelper.styleComboBox(comboBox);
        panel.add(comboBox);
        y += rh + gap;

        addLabel(panel, "Salary", lx, y); salaryText = addField(panel, fx, y, fw, rh); y += rh + gap;
        addLabel(panel, "Phone",  lx, y); phoneText  = addField(panel, fx, y, fw, rh); y += rh + gap;
        addLabel(panel, "CNIC", lx, y); cnicText = addField(panel, fx, y, fw, rh); y += rh + gap;
        addLabel(panel, "Email",  lx, y); emailText  = addField(panel, fx, y, fw, rh); y += rh + gap + 8;

        add = UiHelper.createAccentButton("ADD");
        add.setBounds(lx, y, 120, 34);
        add.addActionListener(this);
        panel.add(add);

        back = UiHelper.createDarkButton("BACK");
        back.setBounds(lx + 130, y, 120, 34);
        back.addActionListener(this);
        panel.add(back);

        JLabel imgLabel = new JLabel(UiHelper.loadIcon("icon/addemp.png", 240, 280));
        imgLabel.setBounds(560, 70, 240, 280);
        panel.add(imgLabel);

        setUndecorated(true);
        setVisible(true);
    }

    private void addLabel(JPanel p, String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 160, 30);
        l.setFont(new Font("Serif", Font.BOLD, 17));
        l.setForeground(UiHelper.TEXT_FG);
        p.add(l);
    }

    private JTextField addField(JPanel p, int x, int y, int w, int h) {
        JTextField tf = UiHelper.createStyledField();
        tf.setBounds(x, y, w, h);
        p.add(tf);
        return tf;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add) {
            String name   = nameText.getText();
            String age    = ageText.getText();
            String salary = salaryText.getText();
            String phone  = phoneText.getText();
            String email  = emailText.getText();
            String cnic = cnicText.getText();
            String job    = (String) comboBox.getSelectedItem();
            String gender = radioButtonM.isSelected() ? "Male" : radioButtonF.isSelected() ? "Female" : null;
            try {
                conn c = new conn();
                c.statement.executeUpdate("insert into employee values('" + name + "','" + age + "','" + gender + "','" + job + "','" + salary + "','" + phone + "','" + email + "','" + cnic + "')");
                JOptionPane.showMessageDialog(null, "Employee Added");
                setVisible(false);
            } catch (Exception E) { E.printStackTrace(); }
        } else { setVisible(false); }
    }

    public static void main(String[] args) { new AddEmployee(); }
}
