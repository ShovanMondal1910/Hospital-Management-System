package views.Employee;

import javax.swing.*;

public class Appoinment extends JFrame{
    
    private JPanel panel;
    public Appoinment(){
        super("Appoinment");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1500, 1000);
        this.setLocationRelativeTo(null);
        this.setLayout(null);

        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.panel.setBounds(0, 0, 800, 600);

        add(this.panel);
        this.setVisible(true);
        
    }
    public static void main(String[] args) {
        new Appoinment();
    }
}
