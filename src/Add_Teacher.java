import Project.ConnectionProvider;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Random;

public class Add_Teacher extends JFrame{
    private JPanel teacherPanel;
    private JTextField tfName;
    private JTextField tfFName;
    private JTextField tfEmail;
    private JTextField tfClassXll;
    private JTextField tfPhone;
    private JTextField tfClassX;
    private JTextField tfAddhar;
    private JComboBox cbQualification;
    private JComboBox cbdep;
    private JButton submitButton;
    private JButton cancelButton;
    private JDateChooser JDateChooser1;
    private JTextField tfAddress;
    private JLabel empidLabel;

    Random ran = new Random();
    long first4 = Math.abs((ran.nextLong() % 9000L) + 1000L);

    Add_Teacher(JFrame parent){

        setUndecorated(true);
        setSize(800,600);
        setLocationRelativeTo(parent);
        add(teacherPanel);

        empidLabel.setText("101"+first4); ;

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = tfName.getText();
                String fname = tfFName.getText();
                String empid = empidLabel.getText();
                String dob = ((JTextField)JDateChooser1.getDateEditor().getUiComponent()).getText();
                String address = tfAddress.getText();
                String phone = tfPhone.getText();
                String email = tfEmail.getText();
                String x = tfClassX.getText();
                String xii = tfClassXll.getText();
                String addhar = tfAddhar.getText();
                String qualification = (String) cbQualification.getSelectedItem();
                String dep = (String) cbdep.getSelectedItem();

                try {
                    String query = "insert into teacher values ('" + name + "', '" + fname + "', '" + empid + "', '" + dob + "', '" + address + "', '" + phone + "', '" + email + "', '" + x + "', '" + xii + "', '" + addhar + "', '" + qualification + "', '" + dep + "')";


                    Connection con = ConnectionProvider.getCon();
                    Statement stmt = con.createStatement();
                    stmt.executeUpdate(query);

                    JOptionPane.showMessageDialog(null,
                            "Teacher Details Inserted Successfully");
                    setVisible(false);

                } catch (Exception ee){
                    ee.printStackTrace();
                }
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setVisible(true);
    }

    private void createUIComponents() {
        // Initialize custom components here
        JDateChooser1 = new JDateChooser();  // Custom creation for the date chooser
    }

    public static void main(String[] args) {
        new Add_Teacher(null);
    }
}