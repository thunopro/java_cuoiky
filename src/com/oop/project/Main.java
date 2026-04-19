import ui.Dashboard;
import util.DatabaseConnection;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        System.out.println("Đang kiểm tra kết nối Database...");
        Connection testConn = DatabaseConnection.getConnection();
        
        if (testConn != null) {
            System.out.println("✅ KẾT NỐI DATABASE THÀNH CÔNG!");
            try (java.sql.Statement stmt = testConn.createStatement()) {
                stmt.execute("ALTER TABLE applicants MODIFY COLUMN status ENUM('Pending', 'Approved', 'Review Required', 'Rejected', 'Shortlisted') DEFAULT 'Pending'");
                System.out.println("✅ Đã tự động cập nhật Database Schema cho ENUM Shortlisted!");
            } catch (Exception ex) {
               // Bỏ qua nếu lỗi (ví dụ: thiếu quyền ALTER)
            }
            SwingUtilities.invokeLater(() -> {
                try {
                    for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                        if ("Nimbus".equals(info.getName())) {
                            UIManager.setLookAndFeel(info.getClassName());
                            break;
                        }
                    }
                } catch (Exception e) {}
                
                // Tự động bypass LoginFrame
                // Cài đặt giả quyền Admin cho mục đích test
                model.User mockAdmin = new model.User();
                mockAdmin.setUsername("admin"); // PHẢI khớp với tài khoản trong bảng users
                mockAdmin.setRole("Admin");
                util.UserSession.getInstance().setCurrentUser(mockAdmin);
                
                new Dashboard().setVisible(true);
            });
        } else {
            System.out.println("❌ Kết nối thất bại! Hãy kiểm tra lại MySQL.");
        }
    }
}