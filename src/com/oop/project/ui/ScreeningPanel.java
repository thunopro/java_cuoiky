package ui;

import model.Applicant;
import repository.ApplicantRepository;
import service.EvaluationService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class ScreeningPanel extends JPanel {

    private final ApplicantRepository applicantRepo = new ApplicantRepository();
    private final EvaluationService evalService = new EvaluationService();

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Position", "Score", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(tableModel);
    
    private final JComboBox<String> cbStatusFilter = new JComboBox<>(new String[]{"All", "Approved", "Review Required", "Rejected", "Shortlisted"});
    
    private final JTextField txtScore = new JTextField(10);
    
    private String selectedApplicantId = null;

    public ScreeningPanel() {
        setLayout(new BorderLayout(10, 10));

        // Top Filter
        JPanel pnlFilter = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlFilter.setBorder(BorderFactory.createTitledBorder("Screening Filter"));
        pnlFilter.add(new JLabel("Filter by Status:"));
        pnlFilter.add(cbStatusFilter);
        
        JButton btnFilter = new JButton("Apply Filter");
        pnlFilter.add(btnFilter);
        btnFilter.addActionListener(e -> loadData((String) cbStatusFilter.getSelectedItem()));

        add(pnlFilter, BorderLayout.NORTH);

        // Center Table
        table.setAutoCreateRowSorter(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedApplicantId = table.getValueAt(row, 0).toString();
                    Object scoreObj = table.getValueAt(row, 3);
                    txtScore.setText(scoreObj != null ? scoreObj.toString() : "0.0");
                }
            }
        });
        
        JPanel pnlTable = new JPanel(new BorderLayout());
        pnlTable.setBorder(BorderFactory.createTitledBorder("Applicants to Evaluate"));
        pnlTable.add(new JScrollPane(table), BorderLayout.CENTER);
        add(pnlTable, BorderLayout.CENTER);

        // Bottom Eval
        JPanel pnlEval = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        pnlEval.setBorder(BorderFactory.createTitledBorder("Evaluation Input"));
        pnlEval.add(new JLabel("Evaluation Score (0-10):"));
        pnlEval.add(txtScore);

        JButton btnSubmit = new JButton("Submit Score");
        btnSubmit.setBackground(new Color(0, 123, 255));
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.addActionListener(e -> submitEval());
        pnlEval.add(btnSubmit);

        JButton btnShortlist = new JButton("Mark as Shortlisted");
        btnShortlist.setBackground(new Color(255, 193, 7));
        btnShortlist.addActionListener(e -> markShortlisted());
        pnlEval.add(btnShortlist);

        add(pnlEval, BorderLayout.SOUTH);

        loadData("All");
    }

    private void loadData(String filterStatus) {
        List<Applicant> all = applicantRepo.searchApplicants("");
        tableModel.setRowCount(0);

        for (Applicant a : all) {
            boolean match = filterStatus.equals("All") || filterStatus.equals(a.getStatus());
            if (match) {
                tableModel.addRow(new Object[]{
                        a.getApplicantId(),
                        a.getFullName(),
                        a.getDesiredPosition(),
                        a.getEvaluationScore(),
                        a.getStatus()
                });
            }
        }
    }

    private void submitEval() {
        if (selectedApplicantId == null) {
            JOptionPane.showMessageDialog(this, "Please select an applicant from the table.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            double score = Double.parseDouble(txtScore.getText().trim());
            
            // Get full applicant from DB to avoid overwriting other fields
            Applicant applicant = getApplicantById(selectedApplicantId);
            if (applicant == null) return;

            evalService.evaluateApplicant(applicant, score);

            if (applicantRepo.update(applicant)) {
                JOptionPane.showMessageDialog(this, "Evaluation submitted successfully.\nNew Status: " + applicant.getStatus());
                loadData((String) cbStatusFilter.getSelectedItem());
                txtScore.setText("");
                selectedApplicantId = null;
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update database.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid score format. Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void markShortlisted() {
        if (selectedApplicantId == null) {
            JOptionPane.showMessageDialog(this, "Please select an applicant from the table.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Applicant applicant = getApplicantById(selectedApplicantId);
        if (applicant == null) return;

        applicant.setStatus("Shortlisted");
        
        if (applicantRepo.update(applicant)) {
            JOptionPane.showMessageDialog(this, applicant.getFullName() + " has been marked as Shortlisted!");
            loadData((String) cbStatusFilter.getSelectedItem());
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update database.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private Applicant getApplicantById(String id) {
        List<Applicant> all = applicantRepo.searchApplicants("");
        for (Applicant a : all) {
            if (a.getApplicantId().equals(id)) return a;
        }
        return null;
    }
}
