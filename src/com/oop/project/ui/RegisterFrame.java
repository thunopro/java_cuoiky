package ui;

import service.AuthService;
import exception.InvalidCredentialException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class RegisterFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cbRole;
    private JButton btnRegister, btnCancel;
    private JLabel lblStrength;
    private AuthService authService = new AuthService();

    public RegisterFrame() {
        setTitle("Register");
        setSize(550, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        //dòng nhập tài khoản
        gbc.gridx = 0; 
        gbc.gridy = 0; 
        add(new JLabel("Username:"), gbc);
        
        txtUsername = new JTextField(20);
        gbc.gridx = 1; 
        gbc.gridy = 0;
        add(txtUsername, gbc);

        //dòng nhập mật khẩu
        gbc.gridx = 0; 
        gbc.gridy = 1; 
        add(new JLabel("Password:"), gbc);
        
        txtPassword = new JPasswordField(20);
        gbc.gridx = 1; 
        gbc.gridy = 1;
        add(txtPassword, gbc);

        //hiển thị độ mạnh mật khẩu ngay khi nhập
        lblStrength = new JLabel(" ");
        lblStrength.setFont(new Font("Arial", Font.ITALIC, 11));
        gbc.gridx = 0; 
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        add(lblStrength, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; 
        gbc.gridy = 3; 
        add(new JLabel("Role:"), gbc);
        
        //chọn role
        String[] roles = {"HR_Staff", "Admin"};
        cbRole = new JComboBox<>(roles);
        gbc.gridx = 1; 
        gbc.gridy = 3;
        add(cbRole, gbc);

        JPanel buttonPanel = new JPanel();
        btnRegister = new JButton("Create Account");
        btnCancel = new JButton("Cancel");
        buttonPanel.add(btnRegister);
        buttonPanel.add(btnCancel);

        gbc.gridx = 0; 
        gbc.gridy = 4; 
        gbc.gridwidth = 2; 
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        add(buttonPanel, gbc);

        //DocumentListener để đánh giá độ mạnh mật khẩu khi người dùng nhập
        txtPassword.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { checkPassword(); }
            @Override
            public void removeUpdate(DocumentEvent e) { checkPassword(); }
            @Override
            public void changedUpdate(DocumentEvent e) { checkPassword(); }

            private void checkPassword() {
                String pass = new String(txtPassword.getPassword());
                if (pass.isEmpty()) {
                    lblStrength.setText(" ");
                    return;
                }
                try {
                    String strength = util.ValidatorUtil.evaluateCredentialStrength(pass);
                    lblStrength.setText("Strength: " + strength);
                    lblStrength.setForeground(new Color(0, 153, 0));
                } catch (InvalidCredentialException ex) {
                    lblStrength.setText("Warning: Password must be at least 8 characters, include 2 uppercases, 3 lowercases, 1 digit.");
                    lblStrength.setForeground(Color.RED);
                } catch (Exception ex) {
                    lblStrength.setText("Error");
                }
            }
        });

        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String user = txtUsername.getText();
                String pass = new String(txtPassword.getPassword());
                String role = (String) cbRole.getSelectedItem();

                try {
                    authService.registerUser(user, pass, role);
                    
                    JOptionPane.showMessageDialog(RegisterFrame.this, 
                        "Registration successful!", "Notification", JOptionPane.INFORMATION_MESSAGE);
                    RegisterFrame.this.dispose();

                } catch (InvalidCredentialException ex) {
                    JOptionPane.showMessageDialog(RegisterFrame.this, 
                        ex.getMessage() + "\n Password must be at least 8 characters, include 2 uppercases, 3 lowercases, 1 digit.", 
                        "Weak Password", JOptionPane.WARNING_MESSAGE);
                    txtPassword.requestFocus();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(RegisterFrame.this, 
                        ex.getMessage(), "Error:", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnCancel.addActionListener(e -> dispose());
    }
}