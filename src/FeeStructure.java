import Project.ConnectionProvider;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class FeeStructure extends JFrame{
    private JPanel feestructurePanel;
    private JTable table1;
    private JButton cancelButton;

    FeeStructure(JFrame parent){
        setUndecorated(true);
        setSize(1000,700);
        setLocationRelativeTo(parent);
        add(feestructurePanel);

        try{
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("Select * from fee");
            table1.setModel(DbUtils.resultSetToTableModel(rs));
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
        new FeeStructure(null);
    }
}