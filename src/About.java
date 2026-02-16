import javax.swing.*;

public class About extends JFrame {

    private JPanel aboutPanel;

    About(JFrame parent){
        setUndecorated(true);
        setSize(700,500);
        setLocationRelativeTo(parent);
        add(aboutPanel);


        setVisible(true);
    }

    public static void main(String[] args) {
        new About(null);
    }
}