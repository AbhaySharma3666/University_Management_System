import Project.ConnectionProvider;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Teacher_Details extends JFrame{
    private JPanel teacherdetailsPanel;
    private JComboBox cemplId;
    private JButton btnSearch;
    private JButton btnPrint;
    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnCancel;
    private JTable table1;


    Teacher_Details(JFrame parent){
        setUndecorated(true);
        setSize(900,550);
        setLocationRelativeTo(parent);
        add(teacherdetailsPanel);

        try{
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("Select * from teacher");
            while( rs.next()){
                cemplId.addItem(rs.getString("empId"));
            }
        }catch (Exception ee){
            ee.printStackTrace();
        }

        try{
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("Select * from teacher");
            table1.setModel(DbUtils.resultSetToTableModel(rs));
        }catch (Exception eee){
            eee.printStackTrace();
        }


        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String query = "Select * from teacher where empId = '" + cemplId.getSelectedItem() + "'";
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
                new Add_Teacher(null);
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
//                new Update_Teacher(null);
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
        new Teacher_Details(null);
    }
}