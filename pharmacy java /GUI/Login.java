package GUI;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Login extends JFrame implements ActionListener {

    private JPanel panel;

    private JLabel userLabel, passLabel, titleLabel;
    private JTextField userTF;
    private JPasswordField passPF;
    private JButton loginBtn, exitBtn;

    private Font labelFont = new Font("Arial", Font.BOLD, 16);
    private Font titleFont = new Font("Arial", Font.BOLD, 22);
  

    public Login() {

        super("Login Page");

        this.setSize(400, 300);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.setLocationRelativeTo(null);

       
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 240, 250));
        this.setContentPane(panel);

       
        titleLabel = new JLabel("Pharmacy Login");
        titleLabel.setBounds(100, 20, 200, 30);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(new Color(41, 128, 185));
        panel.add(titleLabel);

        
        userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 80, 120, 25);
        userLabel.setFont(labelFont);
        panel.add(userLabel);

        userTF = new JTextField();
        userTF.setBounds(180, 80, 150, 25);
        panel.add(userTF);

 
        passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 120, 120, 25);
        passLabel.setFont(labelFont);
        panel.add(passLabel);

        passPF = new JPasswordField();
        passPF.setBounds(180, 120, 150, 25);
        passPF.setEchoChar('*');
        panel.add(passPF);




      
        loginBtn = new JButton("Login");
        loginBtn.setFont(new Font("Arial", Font.BOLD, 16));
        loginBtn.setBounds(70, 180, 100, 35);
        loginBtn.setBackground(new Color(46, 204, 113));
        loginBtn.setForeground(Color.BLACK);
        loginBtn.setOpaque(true);
        loginBtn.setBorderPainted(false);
        loginBtn.addActionListener(this);
        panel.add(loginBtn);

        
        exitBtn = new JButton("Exit");
        exitBtn.setFont(new Font("Arial", Font.BOLD, 16));
        exitBtn.setBounds(220, 180, 100, 35);
        exitBtn.setBackground(new Color(46, 204, 113));
        exitBtn.setForeground(Color.BLACK);
        exitBtn.setOpaque(true);
        exitBtn.setBorderPainted(false);
        exitBtn.addActionListener(this);
        panel.add(exitBtn);

        this.setVisible(true);
    }


   @Override
    public void actionPerformed(ActionEvent e) {

    if (e.getSource() == loginBtn) {

        String user = userTF.getText();
        String pass = passPF.getText();

        if (user.equals("admin") && pass.equals("1234")) {

            this.setTitle("Login Successful!");

            this.setVisible(false);

            new PharmacyManagementGUI();
        }
    }

    else if (e.getSource() == exitBtn) {

        this.setVisible(false);
    }
}
} 