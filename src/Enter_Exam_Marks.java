import Project.ConnectionProvider;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Enter_Exam_Marks extends JFrame{
    private JPanel enterexammarksPanel;
    private JComboBox csemester;
    private JTextField tfsub1;
    private JTextField tfmark1;
    private JTextField tfsub2;
    private JTextField tfmark2;
    private JTextField tfsub3;
    private JTextField tfmark3;
    private JTextField tfsub4;
    private JTextField tfmark4;
    private JTextField tfsub5;
    private JTextField tfmark5;
    private JComboBox crollno;
    private JButton submitButton;
    private JButton backButton;

    Enter_Exam_Marks(JFrame parent){
        setUndecorated(true);
        setSize(900,400);
        setLocationRelativeTo(parent);
        add(enterexammarksPanel);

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


        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    Connection con = ConnectionProvider.getCon();
                    Statement st = con.createStatement();

                    String query1 =
                            "insert into subject values ('"+crollno.getSelectedItem()+"','"+csemester.getSelectedItem()+"','"+tfsub1.getText()+"','"+tfsub2.getText()+"','"+tfsub3.getText()+"','"+tfsub4.getText()+"','"+tfsub5.getText()+"')";
                    String query2 =
                            "insert into marks values ('"+crollno.getSelectedItem()+"','"+csemester.getSelectedItem()+
                                    "','"+tfmark1.getText()+"','"+tfmark2.getText()+"','"+tfmark3.getText()+"','"+tfmark4.getText()+"','"+tfmark5.getText()+"')";

                    st.executeUpdate(query1);
                        st.executeUpdate(query2);

                    JOptionPane.showMessageDialog(null,"Marks Inserted Sucessfully");

                }catch (Exception ee){
                    ee.printStackTrace();
                }
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        setVisible(true);
    }

    public static void main(String[] args) {
        new Enter_Exam_Marks(null);
    }
}