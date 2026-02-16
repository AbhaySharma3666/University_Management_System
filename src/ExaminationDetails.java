import Project.ConnectionProvider;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Stack;

public class ExaminationDetails extends JFrame{
    private JTextField tfrollno;
    private JButton resultButton;
    private JButton backButton;
    private JTable table1;
    private JPanel examinationdetailPael;

    ExaminationDetails(JFrame parent){
        setUndecorated(true);
        setSize(1000,475);
        setLocationRelativeTo(parent);
        add(examinationdetailPael);

        try{
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("Select * from student");
            table1.setModel(DbUtils.resultSetToTableModel(rs));
        }catch (Exception e){
            e.printStackTrace();
        }

        table1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                int row = table1.getSelectedRow();
                tfrollno.setText(table1.getModel().getValueAt(row,2).toString());
            }
        });
        resultButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new Marks(tfrollno.getText(),null);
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
        new ExaminationDetails(null);
    }
}