package util;

import java.sql.Connection;
import java.sql.Statement;

public class RunSQL {
    public static void main(String[] args) {
        System.out.println("Executing SQL to update applicants table...");
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.executeUpdate("UPDATE applicants SET status = 'Review Required' WHERE status = 'Pending'");
            System.out.println("Updated existing Pending records to Review Required.");
            
            stmt.executeUpdate("ALTER TABLE applicants MODIFY COLUMN status ENUM('Approved', 'Review Required', 'Rejected', 'Shortlisted') DEFAULT 'Review Required'");
            System.out.println("Altered table applicants to remove Pending.");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
