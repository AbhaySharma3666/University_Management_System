
import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame implements Runnable{

    Thread t;

    Splash() {

        // Load and scale the image
        setUndecorated(true);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/home.png"));
        Image i2 = i1.getImage().getScaledInstance(1000, 700, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);

        // Start the thread
        t = new Thread(this);
        t.start();

        setVisible(true);

        // Animate the window opening effect
        int x = 1;
        for (int i = 2; i <= 600; i += 4, x += 1) {
            setLocation(650 - (i + x) / 2, 370 - (i / 2));
            setSize(i + 3 * x, i + x / 2);

            try {
                Thread.sleep(10);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void run() {
        try {
            Thread.sleep(4000);
            setVisible(false);
            new Login(null);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Splash();
    }
}