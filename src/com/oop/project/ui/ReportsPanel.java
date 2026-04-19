package ui;

import model.Applicant;
import repository.ApplicantRepository;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ReportsPanel extends JPanel {

    private final ApplicantRepository applicantRepo = new ApplicantRepository();

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Position", "Score", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(tableModel);
    
    // Stats labels
    private final JLabel lblTotal = new JLabel("0");
    private final JLabel lblApproved = new JLabel("0.0%");
    private final JLabel lblRejected = new JLabel("0.0%");

    public ReportsPanel() {
        setLayout(new BorderLayout(10, 10));

        // --- TOP: Summary Statistics (FR-5.4) ---
        JPanel pnlStats = new JPanel(new GridLayout(1, 3, 10, 10));
        pnlStats.setBorder(BorderFactory.createTitledBorder("Summary Statistics (FR-5.4)"));
        
        pnlStats.add(createStatCard("Total Applicants", lblTotal, new Color(0, 123, 255)));
        pnlStats.add(createStatCard("Approval Rate", lblApproved, new Color(40, 167, 69)));
        pnlStats.add(createStatCard("Rejection Rate", lblRejected, new Color(220, 53, 69)));
        
        add(pnlStats, BorderLayout.NORTH);

        // --- CENTER: Preview Table ---
        table.setAutoCreateRowSorter(true);
        JPanel pnlTable = new JPanel(new BorderLayout());
        pnlTable.setBorder(BorderFactory.createTitledBorder("Screening Results Preview"));
        pnlTable.add(new JScrollPane(table), BorderLayout.CENTER);
        add(pnlTable, BorderLayout.CENTER);

        // --- BOTTOM: Export ---
        JPanel pnlBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnRefresh = new JButton("Refresh Data");
        btnRefresh.addActionListener(e -> loadData());
        
        JButton btnExport = new JButton("Export to CSV (FR-4.1)");
        btnExport.setBackground(new Color(40, 167, 69));
        btnExport.setForeground(Color.WHITE);
        btnExport.addActionListener(e -> exportToCsv());
        
        pnlBottom.add(btnRefresh);
        pnlBottom.add(btnExport);
        add(pnlBottom, BorderLayout.SOUTH);

        loadData();
    }
    
    private JPanel createStatCard(String title, JLabel valueLabel, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        
        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitle.setForeground(Color.DARK_GRAY);
        
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valueLabel.setForeground(color);
        
        card.add(lblTitle, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        card.setPreferredSize(new Dimension(150, 80));
        
        return card;
    }

    private void loadData() {
        List<Applicant> all = applicantRepo.searchApplicants("");
        tableModel.setRowCount(0);

        int total = all.size();
        int approvedCount = 0;
        int rejectedCount = 0;

        for (Applicant a : all) {
            tableModel.addRow(new Object[]{
                    a.getApplicantId(),
                    a.getFullName(),
                    a.getDesiredPosition(),
                    a.getEvaluationScore(),
                    a.getStatus()
            });
            
            if ("Approved".equals(a.getStatus())) {
                approvedCount++;
            } else if ("Rejected".equals(a.getStatus())) {
                rejectedCount++;
            }
        }
        
        // Update stats
        lblTotal.setText(String.valueOf(total));
        if (total > 0) {
            double appRate = (double) approvedCount / total * 100;
            double rejRate = (double) rejectedCount / total * 100;
            lblApproved.setText(String.format("%.1f%%", appRate));
            lblRejected.setText(String.format("%.1f%%", rejRate));
        } else {
            lblApproved.setText("0.0%");
            lblRejected.setText("0.0%");
        }
    }

    private void exportToCsv() {
        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No data to export.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Specify a file to save CSV");   
        
        int userSelection = fileChooser.showSaveDialog(this);
         
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            String filePath = fileToSave.getAbsolutePath();
            if (!filePath.endsWith(".csv")) {
                filePath += ".csv";
            }
            
            try (FileWriter fw = new FileWriter(filePath)) {
                fw.write("ID,Name,Position,Score,Status\n");
                
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    fw.write(String.format("%s,%s,%s,%s,%s\n",
                        tableModel.getValueAt(i, 0),
                        escapeCsv((String) tableModel.getValueAt(i, 1)),
                        escapeCsv((String) tableModel.getValueAt(i, 2)),
                        tableModel.getValueAt(i, 3),
                        escapeCsv((String) tableModel.getValueAt(i, 4))
                    ));
                }
                JOptionPane.showMessageDialog(this, "Exported successfully to " + filePath, "Success", JOptionPane.INFORMATION_MESSAGE);
                
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Failed to export: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private String escapeCsv(String str) {
        if (str == null) return "";
        if (str.contains(",") || str.contains("\"") || str.contains("\n")) {
            return "\"" + str.replace("\"", "\"\"") + "\"";
        }
        return str;
    }
}
