import Project.ConnectionProvider;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Student_Details extends JFrame{
    private JButton btnSearch;
    private JButton btnPrint;
    private JButton btnAdd;
    private JPanel studentdetailsPanel;
    private JButton btnUpdate;
    private JButton btnCancel;
    private JTable table1;
    private JComboBox crollno;

    Student_Details(JFrame parent){
        setUndecorated(true);
        setSize(900,550);
        setLocationRelativeTo(parent);
        add(studentdetailsPanel);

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
            ResultSet rs = st.executeQuery("Select * from student");
            table1.setModel(DbUtils.resultSetToTableModel(rs));
        }catch (Exception eee){
            eee.printStackTrace();
        }


        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String query = "Select * from student where rollno = '" + crollno.getSelectedItem() + "'";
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

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new Add_Student(null);
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
//                new Update_Student(null);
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
        new Student_Details(null);
    }
}