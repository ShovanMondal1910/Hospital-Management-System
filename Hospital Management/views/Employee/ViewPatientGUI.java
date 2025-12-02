package views.Employee;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
public class ViewPatientGUI extends JFrame implements ActionListener {
    private JButton Back;
    //private JTable patientTable;
    private JPanel panel;

    public ViewPatientGUI() {
        super("View Patient");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1500, 1000);
        this.setLocationRelativeTo(null);


        this.panel = new JPanel();
        this.panel.setLayout(null);

        this.Back = new JButton("Back");
        this.Back.setBounds(1250, 10, 200, 40);
        this.Back.setFont(new Font("Times New Roman", Font.BOLD, 20));
        this.Back.setForeground(Color.BLUE);
        this.Back.setOpaque(true);
        this.Back.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        this.Back.addActionListener(this);
        this.panel.add(Back);

        // Patient Table
       // String[] columnNames = { "Name","Patient ID", "Name","Date of Birth","Gender","Blood Group","Address","Phone Number", "Email", "Emergency Contact Phone"};
        



        this.add(panel);
        this.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.Back) {
            this.dispose(); // Close the current window
            new PatientManagementGUI(); // Open the Patient Management GUI
        }
    }
    public static void main(String[] args) {
        new ViewPatientGUI();
    }
}
