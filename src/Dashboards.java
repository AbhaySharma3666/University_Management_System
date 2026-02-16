
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboards extends JFrame {
    private JPanel dashbordPanel;
    private JMenuBar menubar;
    private JMenu information_menu;
    private JMenu details_menu;
    private JMenu leave_menu;
    private JMenu leavedetails_menu;
    private JMenu exam_menu;
    private JMenu update_menu;
    private JMenu fee_menu;
    private JMenu utility_menu;
    private JMenu exit_menu;
    private JMenuItem btnteacher_info;
    private JMenuItem btnstudent_info;
    private JMenuItem btnteacher_detail;
    private JMenuItem btnstudent_detail;
    private JMenuItem btnFaculty_applyleave;
    private JMenuItem btnstudent_applyleave;
    private JMenuItem btnFaculty_leave_details;
    private JMenuItem btnstudent_leave_details;
    private JMenuItem btnexamination_results;
    private JMenuItem btnenter_marks;
    private JMenuItem btnupdate_faculty_details;
    private JMenuItem btnupdate_student_details;
    private JMenuItem btnfee_structure;
    private JMenuItem btnstudent_fee_form;
    private JMenuItem btnotepad;
    private JMenuItem btncalculator;
    private JMenuItem btnlogout;
    private JMenuItem btnexit_application;
    private JLabel igfhh;
    private JMenu about_menu;
    private JMenuItem btnabout;

    Dashboards (JFrame parent) {
        setTitle("Dashboard");
        setSize(1540,820);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        add(dashbordPanel);

        btnteacher_info.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Add_Teacher(null);
            }
        });
        btnstudent_info.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Add_Student(null);

            }
        });

        btnteacher_detail.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Teacher_Details(null);
            }
        });
        btnstudent_detail.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Student_Details(null);
            }
        });

        btnFaculty_applyleave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Teacher_Leave(null);
            }
        });
        btnstudent_applyleave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Student_Leave(null);
            }
        });

        btnFaculty_leave_details.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Teacher_Leave_Details(null);
            }
        });
        btnstudent_leave_details.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Student_Leave_Details(null);
            }
        });

        btnexamination_results.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ExaminationDetails(null);
            }
        });
        btnenter_marks.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Enter_Exam_Marks(null);
            }
        });

        btnupdate_faculty_details.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Teacher_Update_Details(null);
            }
        });
        btnupdate_student_details.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Student_Update_Details(null);
            }
        });

        btnfee_structure.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new FeeStructure(null);
            }
        });
        btnstudent_fee_form.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Fee_form(null);
            }
        });

        btnotepad.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    Runtime.getRuntime().exec("notepad.exe");
                }catch (Exception ee){
                    ee.printStackTrace();
                }
            }
        });
        btncalculator.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    Runtime.getRuntime().exec("calc.exe");
                }catch (Exception ee){
                    ee.printStackTrace();
                }
            }
        });

        btnabout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new About(null);
            }
        });

        btnlogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int a = JOptionPane.showConfirmDialog(null,
                        "Do you really want to logout",
                        "Select", JOptionPane.YES_NO_OPTION);
                if (a == 0) {
                    setVisible(false);
                    new Login(null).setVisible(true);
                }
            }
        });
        btnexit_application.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int a = JOptionPane.showConfirmDialog(null,
                        "Do you really want to Close Application",
                        "Select", JOptionPane.YES_NO_OPTION);
                if (a == 0) {
                    System.exit(0);
                }
            }
        });


        setVisible(true);
    }

    public static void main(String[] args) {
        new Dashboards(null);
    }
}