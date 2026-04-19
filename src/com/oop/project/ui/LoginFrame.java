package ui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import service.AuthService;
import util.UserSession;

public class LoginFrame extends JFrame {
    private JLabel lblTitle, lblUser, lblPassword;
    private JTextField txtUser;
    private JPasswordField txtPassword;
    private JButton btnLogin, btnRegister;

    private AuthService authService = new AuthService();
    
    public LoginFrame() {
        this.setTitle("Login");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(400, 300);
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        lblTitle = new JLabel("LOGIN SYSTEM");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 20, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        this.add(lblTitle, gbc);

        lblUser = new JLabel("Username:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        this.add(lblUser, gbc);

        txtUser = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 10, 0);
        gbc.anchor = GridBagConstraints.WEST;
        this.add(txtUser, gbc);

        lblPassword = new JLabel("Password:");
        gbc.gridx = 0;
        gbc.gridy = 2; 
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST; 
        this.add(lblPassword, gbc);

        txtPassword = new JPasswordField(20);
        gbc.gridx = 1; 
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.WEST;
        this.add(txtPassword, gbc);

        JPanel buttonPanel = new JPanel();
        btnLogin = new JButton("Login");
        btnRegister = new JButton("Register");
        
        buttonPanel.add(btnLogin);
        buttonPanel.add(btnRegister);

        gbc.gridx = 0; 
        gbc.gridy = 3; 
        gbc.gridwidth = 2; 
        gbc.insets = new Insets(10, 0, 0, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        this.add(buttonPanel, gbc);

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = txtUser.getText();
                String password = new String(txtPassword.getPassword());

                try {
                    authService.login(username, password);
                    JOptionPane.showMessageDialog(LoginFrame.this, "Login successful.");
                    LoginFrame.this.dispose();
                    
                    // Show Dashboard instead of nothing
                    Dashboard dashboard = new Dashboard();
                    dashboard.setVisible(true);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(LoginFrame.this, 
                        ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    txtPassword.setText("");
                }
            }
        });

        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                RegisterFrame registerScreen = new RegisterFrame();
                registerScreen.setVisible(true);
            }
        }); 

        this.setVisible(true);
    } 
}