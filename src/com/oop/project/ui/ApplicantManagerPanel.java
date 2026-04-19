package ui;

import model.Applicant;
import repository.ApplicantRepository;
import util.ValidatorUtil;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class ApplicantManagerPanel extends JPanel {

    private final JTextField txtId = new JTextField(15);
    private final JTextField txtName = new JTextField(20);
    private final JTextField txtEmail = new JTextField(20);
    private final JTextField txtPhone = new JTextField(15);
    private final JTextField txtPosition = new JTextField(20);
    private final JTextField txtSearch = new JTextField(20);
    private final JTextArea txtHrNote = new JTextArea(3, 20);

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Email", "Phone", "Position", "HR Note"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(tableModel);
    private final ApplicantRepository applicantRepository = new ApplicantRepository();

    private String selectedApplicantId = null;

    public ApplicantManagerPanel() {
        setLayout(new BorderLayout(10, 10));
        add(buildFormPanel(), BorderLayout.NORTH);
        add(buildTablePanel(), BorderLayout.CENTER);
        loadApplicants("");
    }

    private JPanel buildFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Applicant Profile Entry"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;
        addField(panel, gbc, row++, "Applicant ID:", txtId);
        addField(panel, gbc, row++, "Full Name:", txtName);
        addField(panel, gbc, row++, "Email:", txtEmail);
        addField(panel, gbc, row++, "Phone:", txtPhone);
        addField(panel, gbc, row++, "Position:", txtPosition);
        
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0;
        panel.add(new JLabel("HR Note:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(new JScrollPane(txtHrNote), gbc);
        row++;

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        JButton btnSave = new JButton("Save Profile");
        JButton btnDelete = new JButton("Delete Profile");
        JButton btnReset = new JButton("Clear Form");

        btnSave.addActionListener(this::onSave);
        btnDelete.addActionListener(this::onDelete);
        btnReset.addActionListener(e -> resetForm());

        buttons.add(btnSave);
        buttons.add(btnDelete);
        buttons.add(btnReset);

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(buttons, gbc);

        return panel;
    }

    private void addField(JPanel panel, GridBagConstraints gbc, int row, String label, JComponent field) {
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(field, gbc);
    }

    private JPanel buildTablePanel() {
        JPanel wrapper = new JPanel(new BorderLayout(4, 4));
        wrapper.setBorder(BorderFactory.createTitledBorder("Applicants Directory"));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
        JButton btnSearch = new JButton("Search");
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        wrapper.add(searchPanel, BorderLayout.NORTH);

        btnSearch.addActionListener(this::onSearch);
        txtSearch.addActionListener(this::onSearch);

        table.setAutoCreateRowSorter(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedApplicantId = table.getValueAt(row, 0).toString();
                    txtId.setText(selectedApplicantId);
                    txtName.setText(table.getValueAt(row, 1).toString());
                    txtEmail.setText(table.getValueAt(row, 2).toString());
                    txtPhone.setText(table.getValueAt(row, 3).toString());
                    txtPosition.setText(table.getValueAt(row, 4).toString());
                    Object hrNoteObj = table.getValueAt(row, 5);
                    txtHrNote.setText(hrNoteObj != null ? hrNoteObj.toString() : "");
                }
            }
        });
        wrapper.add(new JScrollPane(table), BorderLayout.CENTER);
        return wrapper;
    }

    private void onSave(ActionEvent event) {
        String applicantId = txtId.getText().trim();
        String fullName = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String position = txtPosition.getText().trim();
        String hrNote = txtHrNote.getText().trim();

        try {
            ValidatorUtil.validateEmail(email);
            ValidatorUtil.validatePhone(phone);

            Applicant applicant = new Applicant();
            applicant.setApplicantId(applicantId);
            applicant.setFullName(fullName);
            applicant.setEmail(email);
            applicant.setPhone(phone);
            applicant.setDesiredPosition(position);
            applicant.setHrNote(hrNote.isEmpty() ? null : hrNote);

            boolean success;
            if (selectedApplicantId != null && selectedApplicantId.equals(applicantId)) {
                // If they already have a score, preserve it.
                Applicant existing = getExistingApplicant(applicantId);
                if (existing != null) {
                    applicant.setEvaluationScore(existing.getEvaluationScore());
                    applicant.setStatus(existing.getStatus());
                }
                success = applicantRepository.update(applicant);
            } else {
                // New applicant defaults
                applicant.setEvaluationScore(0.0);
                applicant.setStatus("Review Required");
                success = applicantRepository.insert(applicant);
            }

            if (success) {
                JOptionPane.showMessageDialog(this, "Profile saved successfully.", "Info", JOptionPane.INFORMATION_MESSAGE);
                loadApplicants(txtSearch.getText().trim());
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save data. Duplicate ID?", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception ex) {
            String msg = ex.getMessage() != null ? ex.getMessage() : "Failed to save profile.";
            JOptionPane.showMessageDialog(this, msg, "Save Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private Applicant getExistingApplicant(String id) {
        List<Applicant> all = applicantRepository.searchApplicants("");
        for (Applicant a : all) {
            if (a.getApplicantId().equals(id)) return a;
        }
        return null;
    }

    private void onDelete(ActionEvent event) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a profile to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String applicantId = table.getValueAt(row, 0).toString();
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete profile " + applicantId + "?", "Confirm",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean result = applicantRepository.delete(applicantId);
            if (result) {
                JOptionPane.showMessageDialog(this, "Deleted successfully.");
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Delete failed or you don't have permission.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void loadApplicants(String keyword) {
        List<Applicant> applicants = applicantRepository.searchApplicants(keyword);
        tableModel.setRowCount(0);
        for (Applicant a : applicants) {
            tableModel.addRow(new Object[]{
                    a.getApplicantId(),
                    a.getFullName(),
                    a.getEmail(),
                    a.getPhone(),
                    a.getDesiredPosition(),
                    a.getHrNote()
            });
        }
    }

    private void onSearch(ActionEvent event) {
        String keyword = txtSearch.getText().trim();
        loadApplicants(keyword);
    }

    private void resetForm() {
        txtId.setText("");
        txtName.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        txtPosition.setText("");
        txtHrNote.setText("");
        selectedApplicantId = null;
        table.clearSelection();
        txtSearch.setText("");
        loadApplicants("");
    }
}
