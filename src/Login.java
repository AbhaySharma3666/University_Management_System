import Project.ConnectionProvider;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Login extends JFrame{
    private JPanel loginPanel;
    private JPanel innerPanel;
    private JTextField tfUsername;
    private JPasswordField pfPassword;
    private JButton loginButton;
    private JButton cancelButton;

    Login(JFrame parent) {
        setSize(500, 250);
        setUndecorated(true);
        setLocationRelativeTo(parent);

        add(loginPanel);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = tfUsername.getText();
                String password = new String(pfPassword.getPassword()); // Convert char[] to String

                // Database validation
                try {
                    Connection con = ConnectionProvider.getCon();
                    Statement st = con.createStatement();
                    String query = "SELECT * FROM login WHERE username='" + username + "' AND password='" + password + "'";
                    ResultSet rs = st.executeQuery(query);

                    if (rs.next()) {
                        // If login is successful, open the dashboard
                        setVisible(false);
                        new Dashboards(null).setVisible(true); // Pass the current frame as parent
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "Incorrect Username or Password");
                        setVisible(true);
                    }
                } catch (Exception ee) {
                    ee.printStackTrace();
                }
            }
        });

        // Cancel button action listener
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        setVisible(true);

}
    public static void main(String[] args) {
        new Login(null);
    }
}