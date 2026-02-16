import Project.ConnectionProvider;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Student_Update_Details extends JFrame{
    private JPanel studentupdatedetailsPanel;
    private JLabel RollNolabel;
    private JTextField tfAddress;
    private JTextField tfEmail;
    private JComboBox cbCourse;
    private JTextField tfPhone;
    private JComboBox cbBranch;
    private JButton UpdateButton;
    private JButton cancelButton;
    private JLabel namelable;
    private JLabel fatherlable;
    private JLabel DOBlable;
    private JLabel class12lable;
    private JLabel addharlable;
    private JLabel class10lable;
    private JComboBox crollno;
    private JTextField tfCourse;
    private JTextField tfBranch;

    Student_Update_Details(JFrame parent){
        setUndecorated(true);
        setSize(800,600);
        setLocationRelativeTo(parent);
        add(studentupdatedetailsPanel);

        try{
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("Select * from student");
            while( rs.next()){
                crollno.addItem(rs.getString("rollno"));
            }
        }catch (Exception ee){
            ee.printStackTrace();
        }

        try{
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            String query = "Select * from student where rollno = '"+crollno.getSelectedItem()+"'";
            ResultSet rs = st.executeQuery(query);
            while(rs.next()){
                namelable.setText(rs.getString("name"));
                fatherlable.setText(rs.getString("fname"));
                RollNolabel.setText(rs.getString("rollno"));
                DOBlable.setText(rs.getString("dob"));
                tfAddress.setText(rs.getString("address"));
                tfPhone.setText(rs.getString("phone"));
                tfEmail.setText(rs.getString("email"));
                class10lable.setText(rs.getString("class_x"));
                class12lable.setText(rs.getString("class_xii"));
                addharlable.setText(rs.getString("aadhar"));
                tfCourse.setText(rs.getString("course"));
                tfBranch.setText(rs.getString("branch"));

            }

        }catch (Exception ee){
            ee.printStackTrace();
        }

        UpdateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String rollno = RollNolabel.getText();
                String address = tfAddress.getText();
                String phone = tfPhone.getText();
                String email = tfEmail.getText();
                String course = tfCourse.getText();
                String branch = tfBranch.getText();

                try {
                    String query =
                            "update student set address='" + address + "',phone='" + phone + "',email='" + email +"'," +
                                    "course='" +course + "', branch='" + branch + "'";
                    Connection con = ConnectionProvider.getCon();
                    Statement stmt = con.createStatement();
                    stmt.executeUpdate(query);

                    JOptionPane.showMessageDialog(null,
                            "Student Details Updated Successfully");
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


        crollno.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    try {
                        Connection con = ConnectionProvider.getCon();
                        Statement st = con.createStatement();
                        String query = "SELECT * FROM student WHERE rollno = '" + crollno.getSelectedItem() + "'";
                        ResultSet rs = st.executeQuery(query);

                        if (rs.next()) {
                            namelable.setText(rs.getString("name"));
                            fatherlable.setText(rs.getString("fname"));
                            DOBlable.setText(rs.getString("dob"));
                            tfAddress.setText(rs.getString("address"));
                            tfPhone.setText(rs.getString("phone"));
                            tfEmail.setText(rs.getString("email"));
                            class10lable.setText(rs.getString("class_x"));
                            class12lable.setText(rs.getString("class_xii"));
                            addharlable.setText(rs.getString("aadhar"));
                            tfCourse.setText(rs.getString("course"));
                            tfBranch.setText(rs.getString("branch"));
                        }
                    } catch (Exception ee) {
                        ee.printStackTrace();
                    }
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Student_Update_Details(null);
    }
}