import Project.ConnectionProvider;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Marks extends JFrame {

    String rollno;
    private JPanel marksPamel;
    private JLabel labelroll;
    private JLabel labelsemester;
    private JLabel labelsub1;
    private JLabel labelsub2;
    private JLabel labelsub3;
    private JLabel labelsub4;
    private JLabel labelsub5;
    private JLabel labelmark1;
    private JLabel labelmark2;
    private JLabel labelmark3;
    private JLabel labelmark4;
    private JLabel labelmark5;
    private JButton cancelButton;

    Marks(String rollno,JFrame parent){
        this.rollno = rollno;

        setUndecorated(true);
        setSize(400,350);
        setLocationRelativeTo(parent);
        add(marksPamel);

        labelroll.setText(rollno);

        try{
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            ResultSet rs1 = st.executeQuery("select * from subject where rollno = '"+rollno+"'");
            while (rs1.next()){
                labelsemester.setText(rs1.getString("semester"));
                labelsub1.setText(rs1.getString("subject1"));
                labelsub2.setText(rs1.getString("subject2"));
                labelsub3.setText(rs1.getString("subject3"));
                labelsub4.setText(rs1.getString("subject4"));
                labelsub5.setText(rs1.getString("subject5"));
            }
            ResultSet rs2 = st.executeQuery("select * from marks where rollno = '"+rollno+"'");
            while (rs2.next()){
                System.out.println(rs2);
                labelmark1.setText(rs2.getString("marks1"));
                labelmark2.setText(rs2.getString("marks2"));
                labelmark3.setText(rs2.getString("marks3"));
                labelmark4.setText(rs2.getString("marks4"));
                labelmark5.setText(rs2.getString("marks5"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        setVisible(true);
    }

    public static void main(String[] args) {
        new Marks("",null);
    }
}