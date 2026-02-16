import Project.ConnectionProvider;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Student_Leave_Details extends  JFrame{
    private JPanel studentleavedetailsPanel;
    private JComboBox crollno;
    private JTable table1;
    private JButton btnSearch;
    private JButton btnPrint;
    private JButton btnCancel;

    Student_Leave_Details(JFrame parent){
        setUndecorated(true);
        setSize(600,550);
        setLocationRelativeTo(parent);
        add(studentleavedetailsPanel);

        try{
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("Select * from studentleave");
            while( rs.next()){
                crollno.addItem(rs.getString("rollno"));
            }
        }catch (Exception ee){
            ee.printStackTrace();
        }

        try{
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("Select * from studentleave");
            table1.setModel(DbUtils.resultSetToTableModel(rs));
        }catch (Exception eee){
            eee.printStackTrace();
        }


        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String query = "Select * from studentleave where rollno = '" + crollno.getSelectedItem() + "'";
                try{
                    Connection con = ConnectionProvider.getCon();
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(query);
                    table1.setModel(DbUtils.resultSetToTableModel(rs));
                }catch (Exception ee){
                    ee.printStackTrace();
                }
            }
        });
        btnPrint.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    table1.print();
                }catch (Exception ee ){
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

    public static void main(String[] args) {
        new Student_Leave_Details(null);
    }
}