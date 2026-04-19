package ui;

import model.Applicant;
import repository.ApplicantRepository;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class DashboardPanel extends JPanel {

    private final JLabel lblTotal = new JLabel("0");
    private final JLabel lblApproved = new JLabel("0");
    private final JLabel lblRejected = new JLabel("0");
    private final JLabel lblReview = new JLabel("0");
    private final JLabel lblApprovalRate = new JLabel("0%");

    private final ApplicantRepository applicantRepo = new ApplicantRepository();

    public DashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 246, 250)); // Light grey background
        
        JLabel title = new JLabel("Overview System Statistics");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBorder(new EmptyBorder(25, 30, 10, 30));
        add(title, BorderLayout.NORTH);

        JPanel pnlCards = new JPanel(new GridLayout(2, 3, 20, 20));
        pnlCards.setBackground(new Color(245, 246, 250));
        pnlCards.setBorder(new EmptyBorder(20, 30, 20, 30));

        pnlCards.add(createCard("Total Applicants", lblTotal, new Color(130, 204, 221)));
        pnlCards.add(createCard("Approved", lblApproved, new Color(120, 224, 143)));
        pnlCards.add(createCard("Rejected", lblRejected, new Color(250, 152, 126)));
        pnlCards.add(createCard("Review Required", lblReview, new Color(250, 211, 144)));
        pnlCards.add(createCard("Approval Rate", lblApprovalRate, new Color(106, 176, 76)));

        add(pnlCards, BorderLayout.CENTER);

        JButton btnRefresh = new JButton("🔄 Refresh Data");
        btnRefresh.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRefresh.setFocusPainted(false);
        btnRefresh.addActionListener(e -> refreshData());
        
        JPanel pnlBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnlBottom.setBackground(new Color(245, 246, 250));
        pnlBottom.setBorder(new EmptyBorder(0, 0, 20, 30));
        pnlBottom.add(btnRefresh);
        
        add(pnlBottom, BorderLayout.SOUTH);

        refreshData();
    }

    private JPanel createCard(String title, JLabel valueLabel, Color bgColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblTitle.setForeground(new Color(100, 100, 100));

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        valueLabel.setForeground(bgColor.darker());

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        
        // Add a colored bar at the bottom
        JPanel colorBar = new JPanel();
        colorBar.setBackground(bgColor);
        colorBar.setPreferredSize(new Dimension(100, 5));
        card.add(colorBar, BorderLayout.SOUTH);

        return card;
    }

    public void refreshData() {
        List<Applicant> all = applicantRepo.searchApplicants("");
        int total = all.size();
        int approved = 0;
        int rejected = 0;
        int review = 0;

        for (Applicant a : all) {
            String status = a.getStatus();
            if ("Approved".equals(status)) {
                approved++;
            } else if ("Rejected".equals(status)) {
                rejected++;
            } else if ("Review Required".equals(status)) {
                review++;
            }
        }

        lblTotal.setText(String.valueOf(total));
        lblApproved.setText(String.valueOf(approved));
        lblRejected.setText(String.valueOf(rejected));
        lblReview.setText(String.valueOf(review));

        if (total > 0) {
            double rate = (approved * 100.0) / total;
            lblApprovalRate.setText(String.format("%.1f%%", rate));
        } else {
            lblApprovalRate.setText("0%");
        }
    }
}
