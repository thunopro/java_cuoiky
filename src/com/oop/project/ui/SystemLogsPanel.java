package ui;

import model.SystemLog;
import repository.LogRepository;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.text.SimpleDateFormat;

public class SystemLogsPanel extends JPanel {

    private final LogRepository logRepo = new LogRepository();
    private final DefaultTableModel tableModel;
    private final JTable table;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public SystemLogsPanel() {
        setLayout(new BorderLayout(10, 10));

        // Create table model
        tableModel = new DefaultTableModel(new String[]{"Log ID", "Username", "Action", "Timestamp", "Details"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setAutoCreateRowSorter(true); // FR-5.1 equivalent for logs
        
        // Header
        JPanel pnlHeader = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnRefresh = new JButton("Refresh Logs");
        btnRefresh.addActionListener(e -> loadLogs());
        pnlHeader.add(new JLabel("System Audit Logs"));
        pnlHeader.add(btnRefresh);

        add(pnlHeader, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadLogs();
    }

    private void loadLogs() {
        List<SystemLog> logs = logRepo.getAllLogs();
        tableModel.setRowCount(0);
        for (SystemLog log : logs) {
            String timestampStr = log.getTimestamp() != null ? dateFormat.format(log.getTimestamp()) : "";
            tableModel.addRow(new Object[]{
                    log.getLogId(),
                    log.getUsername(),
                    log.getAction(),
                    timestampStr,
                    log.getDetails()
            });
        }
    }
}
