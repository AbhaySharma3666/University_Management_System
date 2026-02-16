import Project.ConnectionProvider;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Teacher_Update_Details extends JFrame {
    private JPanel teacherupdatedetailsPanel;
    private JLabel namelable;
    private JLabel Emplabel;
    private JTextField tfAddress;
    private JTextField tfEmail;
    private JLabel class12lable;
    private JTextField tfQualification;
    private JLabel fatherlable;
    private JLabel DOBlable;
    private JTextField tfPhone;
    private JLabel class10lable;
    private JLabel addharlable;
    private JTextField tfDepartment;
    private JButton UpdateButton;
    private JButton cancelButton;
    private JComboBox cempId;

    Teacher_Update_Details(JFrame parent){
        setUndecorated(true);
        setSize(800,600);
        setLocationRelativeTo(parent);
        add(teacherupdatedetailsPanel);

        try{
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("Select * from teacher");
            while( rs.next()){
                cempId.addItem(rs.getString("empId"));
            }
        }catch (Exception ee){
            ee.printStackTrace();
        }

        try{
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            String query = "Select * from teacher where empId = '"+ cempId.getSelectedItem()+"'";
            ResultSet rs = st.executeQuery(query);
            while(rs.next()){
                namelable.setText(rs.getString("name"));
                fatherlable.setText(rs.getString("fname"));
                Emplabel.setText(rs.getString("empId"));
                DOBlable.setText(rs.getString("dob"));
                tfAddress.setText(rs.getString("address"));
                tfPhone.setText(rs.getString("phone"));
                tfEmail.setText(rs.getString("email"));
                class10lable.setText(rs.getString("class_x"));
                class12lable.setText(rs.getString("class_xii"));
                addharlable.setText(rs.getString("aadhar"));
                tfQualification.setText(rs.getString("education"));
                tfDepartment.setText(rs.getString("department"));

            }

        }catch (Exception ee){
            ee.printStackTrace();
        }

        UpdateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String empID = Emplabel.getText();
                String address = tfAddress.getText();
                String phone = tfPhone.getText();
                String email = tfEmail.getText();
                String qualification = tfQualification.getText();
                String department = tfDepartment.getText();

                try {
                    String query =
                            "update teacher set address='" + address + "',phone='" + phone + "',email='" + email +"'," +
                                    "education='" +qualification + "', department='" + department + "'";
                    Connection con = ConnectionProvider.getCon();
                    Statement stmt = con.createStatement();
                    stmt.executeUpdate(query);

                    JOptionPane.showMessageDialog(null,
                            "Teacher Details Updated Successfully");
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


        cempId.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    try {
                        Connection con = ConnectionProvider.getCon();
                        Statement st = con.createStatement();
                        String query = "SELECT * FROM teacher WHERE empId = '" + cempId.getSelectedItem() + "'";
                        ResultSet rs = st.executeQuery(query);
                        if (rs.next()) {
                            namelable.setText(rs.getString("name"));
                            fatherlable.setText(rs.getString("fname"));
                            Emplabel.setText(rs.getString("empId"));
                            DOBlable.setText(rs.getString("dob"));
                            tfAddress.setText(rs.getString("address"));
                            tfPhone.setText(rs.getString("phone"));
                            tfEmail.setText(rs.getString("email"));
                            class10lable.setText(rs.getString("class_x"));
                            class12lable.setText(rs.getString("class_xii"));
                            addharlable.setText(rs.getString("aadhar"));
                            tfQualification.setText(rs.getString("education"));
                            tfDepartment.setText(rs.getString("department"));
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
        new Teacher_Update_Details(null);
    }
}