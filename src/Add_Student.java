import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Random;

import Project.ConnectionProvider;
import com.toedter.calendar.JDateChooser;

public class Add_Student extends JFrame{

    private JPanel addstudentPanel;
    private JTextField tfName;
    private JTextField tfFName;
    private JLabel RollNolabel;
    private JDateChooser JDateChooser1;
    private JTextField tfAddress;
    private JTextField tfPhone;
    private JTextField tfEmail;
    private JTextField tfClassX;
    private JTextField tfClassXll;
    private JTextField tfAddhar;
    private JComboBox cbCourse;
    private JComboBox cbBranch;
    private JButton submitButton;
    private JButton cancelButton;


    Random ran = new Random();
    long first4 = Math.abs((ran.nextLong() % 9000L) + 1000L);

    Add_Student(JFrame parent){

        setUndecorated(true);
        setSize(800,600);
        setLocationRelativeTo(parent);
        add(addstudentPanel);

        RollNolabel.setText("5456"+first4); ;

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = tfName.getText();
                String fname = tfFName.getText();
                String rollno = RollNolabel.getText();
                String dob = ((JTextField)JDateChooser1.getDateEditor().getUiComponent()).getText();
                String address = tfAddress.getText();
                String phone = tfPhone.getText();
                String email = tfEmail.getText();
                String x = tfClassX.getText();
                String xii = tfClassXll.getText();
                String addhar = tfAddhar.getText();
                String course = (String) cbCourse.getSelectedItem();
                String branch = (String) cbBranch.getSelectedItem();

                try {
                    String query = "insert into student values ('" + name + "', '" + fname + "', '" + rollno + "', '" + dob + "', '" + address + "', '" + phone + "', '" + email + "', '" + x + "', '" + xii + "', '" + addhar + "', '" + course + "', '" + branch + "')";


                    Connection con = ConnectionProvider.getCon();
                    Statement stmt = con.createStatement();
                    stmt.executeUpdate(query);

                    JOptionPane.showMessageDialog(null,
                            "Student Details Inserted Successfully");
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
        new Add_Student(null);
    }
}