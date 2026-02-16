import Project.ConnectionProvider;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Student_Leave extends JFrame{

    private JPanel studentleavePanel;
    private JComboBox crollno;
    private JDateChooser JDateChooser1;
    private JButton btnSubmit;
    private JButton btnCancel;
    private JComboBox ctime;

    Student_Leave(JFrame parent){

        setUndecorated(true);
        setSize(500,350);
        setLocationRelativeTo(parent);
        add(studentleavePanel);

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

        setVisible(true);
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String rollno = (String) crollno.getSelectedItem();
                String date = ((JTextField) JDateChooser1.getDateEditor().getUiComponent()).getText();
                String duration = (String) ctime.getSelectedItem();

                String query = "insert into studentleave value ('"+rollno+"','"+date+"','"+duration+"')";

                try{
                    Connection con = ConnectionProvider.getCon();
                    Statement st = con.createStatement();
                    st.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,
                            "Leave Confirmed");
                    setVisible(false);

                }catch (Exception ee){
                    ee.printStackTrace();
                }

            }
        });
        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
    }

    private void createUIComponents() {
        // Initialize custom components here
        JDateChooser1 = new JDateChooser();  // Custom creation for the date chooser
    }

    public static void main(String[] args) {
        new Student_Leave(null);
    }
}