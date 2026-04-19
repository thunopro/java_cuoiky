package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.SystemLog;
import util.DatabaseConnection;

public class LogRepository {
    public boolean save(SystemLog log) {
        boolean isSuccess = false;
        String sql = "INSERT INTO system_logs (username, action, timestamp, details) VALUES (?, ?, NOW(), ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, log.getUsername());
            pstmt.setString(2, log.getAction());
            pstmt.setString(3, log.getDetails());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                isSuccess = true;
                System.out.println("Đã ghi log thành công: " + log.getAction());
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi ghi log hệ thống: " + e.getMessage());
            e.printStackTrace();
        }
        return isSuccess;
    }

    public java.util.List<SystemLog> getAllLogs() {
        java.util.List<SystemLog> logs = new java.util.ArrayList<>();
        String sql = "SELECT * FROM system_logs ORDER BY timestamp DESC";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                java.sql.ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                SystemLog log = new SystemLog();
                log.setLogId(rs.getInt("log_id"));
                log.setUsername(rs.getString("username"));
                log.setAction(rs.getString("action"));
                log.setTimestamp(rs.getTimestamp("timestamp"));
                log.setDetails(rs.getString("details"));
                logs.add(log);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách log: " + e.getMessage());
            e.printStackTrace();
        }
        return logs;
    }
}