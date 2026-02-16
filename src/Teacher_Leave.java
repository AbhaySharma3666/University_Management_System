import Project.ConnectionProvider;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Teacher_Leave extends JFrame{
    private JComboBox crollno;
    private JDateChooser JDateChooser1;
    private JComboBox ctime;
    private JButton btnSubmit;
    private JButton btnCancel;
    private JPanel teacherleavePanel;

    Teacher_Leave(JFrame parent){

        setUndecorated(true);
        setSize(500,350);
        setLocationRelativeTo(parent);
        add(teacherleavePanel);

        try{
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("Select * from teacher");
            while( rs.next()){
                crollno.addItem(rs.getString("empId"));
            }
        }catch (Exception ee){
            ee.printStackTrace();
        }


        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String empId = (String) crollno.getSelectedItem();
                String date = ((JTextField) JDateChooser1.getDateEditor().getUiComponent()).getText();
                String duration = (String) ctime.getSelectedItem();

                String query = "insert into teacherleave value ('"+empId+"','"+date+"','"+duration+"')";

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
        setVisible(true);
    }

    private void createUIComponents() {
        // Initialize custom components here
        JDateChooser1 = new JDateChooser();  // Custom creation for the date chooser
    }

    public static void main(String[] args) {
        new Teacher_Leave(null);
    }
}