package views.Employee;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InOutPatient extends JFrame implements ActionListener{
    private JLabel searchLabel;
    private JTextField searchField;
    private JButton searchButton;
    private JTable table;
    private JButton Back;
    private JPanel panel;
    public InOutPatient(){
        super("In/Out Patient");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1500, 1000);       
        this.setLocationRelativeTo(null);
        this.setLayout(null);
        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.panel.setBounds(0, 0, 1500, 1000);
        this.searchLabel = new JLabel("Search:");
        this.searchLabel.setBounds(50, 50, 100, 30);
        this.searchLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        this.searchLabel.setForeground(Color.BLUE);
        this.panel.add(this.searchLabel);
        this.searchField = new JTextField();
        this.searchField.setBounds(150, 50, 200, 30);
        this.searchField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        this.panel.add(this.searchField);
        this.searchButton = new JButton("Search");
        this.searchButton.setBounds(350, 50, 100, 30);
        this.searchButton.setFont(new Font("Times New Roman", Font.BOLD, 20));
        this.searchButton.setForeground(Color.BLUE);
        this.searchButton.setOpaque(true);
        this.searchButton.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        this.searchButton.addActionListener(this);
        this.panel.add(this.searchButton);

        this.table = new JTable();
        this.table.setBounds(50, 100, 1400, 550);
        this.panel.add(this.table);
        
        this.Back = new JButton("Back");
        this.Back.setBounds(500, 50, 100, 30);
        this.Back.setFont(new Font("Times New Roman", Font.BOLD, 20));
        this.Back.setForeground(Color.BLUE);
        this.Back.setOpaque(true);
        this.Back.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        this.Back.addActionListener(this);
        this.panel.add(this.Back);
        add(this.panel);
        this.setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == this.Back){
            this.dispose();
            new EmployeeGUI();
        }
    }   
    public static void main(String[] args) {
        new InOutPatient();
    }
}
