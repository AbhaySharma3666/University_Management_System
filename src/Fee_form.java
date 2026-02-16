import Project.ConnectionProvider;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Fee_form extends JFrame{
    private JPanel feeformPanel;
    private JComboBox csemester;
    private JComboBox cbBranch;
    private JComboBox cbCourse;
    private JLabel labelpayable;
    private JLabel labelfathername;
    private JLabel labelname;
    private JButton updateButton;
    private JLabel labelimage;
    private JButton paybutton;
    private JButton backbutton;
    private JComboBox crollno;

    Fee_form(JFrame parent){
        setUndecorated(true);
        setSize(700,500);
        setLocationRelativeTo(parent);
        add(feeformPanel);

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
                labelname.setText(rs.getString("name"));
                labelfathername.setText(rs.getString("fname"));
            }

        }catch (Exception ee){
            ee.printStackTrace();
        }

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
                            labelname.setText(rs.getString("name"));
                            labelfathername.setText(rs.getString("fname"));
                        }
                    } catch (Exception ee) {
                        ee.printStackTrace();
                    }
                }
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String course = (String) cbCourse.getSelectedItem();
                String semester = (String) csemester.getSelectedItem();

                try{
                    Connection con = ConnectionProvider.getCon();
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("select * from fee where course = '"+course+"'");
                    while(rs.next()){
                        labelpayable.setText(rs.getString(semester));
                    }
                }catch (Exception ee){
                    ee.printStackTrace();
                }
            }
        });
        paybutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String rollno = (String) crollno.getSelectedItem();
                String course = (String) cbCourse.getSelectedItem();
                String semester = (String) csemester.getSelectedItem();
                String branch = (String) cbBranch.getSelectedItem();
                String total =labelpayable.getText();

                try{
                    Connection con = ConnectionProvider.getCon();
                    Statement st = con.createStatement();
                    String query = "insert into collegefee values('"+rollno+"','"+course+"','"+branch+"','"+semester+
                            "','"+total+"')";
                    st.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"College fee submitted successfully");
                    setVisible(false);
                }catch (Exception ee){
                    ee.printStackTrace();
                }

            }
        });
        backbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        setVisible(true);
    }

    public static void main(String[] args) {
        new Fee_form(null);
    }
}