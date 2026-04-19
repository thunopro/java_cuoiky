package ui;

import service.AuthService;
import util.UserSession;
import model.User;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    private final AuthService authService = new AuthService();

    public Dashboard() {
        setTitle("Recruitment and Applicant Screening System");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        headerPanel.setBackground(new Color(230, 240, 250));

        User currentUser = UserSession.getInstance().getCurrentUser();
        String userInfo = currentUser != null ? currentUser.getUsername() + " (" + currentUser.getRole() + ")" : "Unknown User";
        
        JLabel lblUser = new JLabel("Logged in as: " + userInfo);
        lblUser.setFont(new Font("Arial", Font.BOLD, 14));
        
        JButton btnLogout = new JButton("Logout");
        btnLogout.setBackground(new Color(255, 100, 100));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(e -> logout());

        headerPanel.add(lblUser, BorderLayout.WEST);
        headerPanel.add(btnLogout, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();

        // 1. Dashboard Tab
        tabbedPane.addTab("Dashboard", new DashboardPanel());

        // 2. Applicants Tab
        tabbedPane.addTab("Applicants", new ApplicantManagerPanel());

        // 3. Screening Tab
        tabbedPane.addTab("Screening", new ScreeningPanel());

        // 4. Reports Tab
        tabbedPane.addTab("Reports", new ReportsPanel());

        // 5. System Logs Tab (Admin only)
        if (currentUser != null && "Admin".equalsIgnoreCase(currentUser.getRole())) {
            tabbedPane.addTab("System Logs", new SystemLogsPanel());
        }

        add(tabbedPane, BorderLayout.CENTER);
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            authService.logout();
            this.dispose();
            new LoginFrame();
        }
    }
}

