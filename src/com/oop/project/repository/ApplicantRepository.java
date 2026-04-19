package repository;

import model.Applicant;
import util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

public class ApplicantRepository {

    public boolean insert(Applicant applicant) throws SQLException {
        String sql = "INSERT INTO applicants (applicant_id, full_name, email, phone, desired_position, "
                + "evaluation_score, status, hr_note) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, applicant.getApplicantId());
            pstmt.setString(2, applicant.getFullName());
            pstmt.setString(3, applicant.getEmail());
            pstmt.setString(4, applicant.getPhone());
            pstmt.setString(5, applicant.getDesiredPosition());
            pstmt.setDouble(6, applicant.getEvaluationScore());
            pstmt.setString(7, applicant.getStatus());
            pstmt.setString(8, applicant.getHrNote());

            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            if (e instanceof SQLIntegrityConstraintViolationException || e.getErrorCode() == 1062
                    || "23000".equals(e.getSQLState())) {
                throw new SQLException("Duplicate applicant ID or email. Please use a unique value.", e);
            }
            throw e;
        }
    }

    public boolean update(Applicant applicant) {
        String sql = "UPDATE applicants SET full_name = ?, email = ?, phone = ?, desired_position = ?, "
                + "evaluation_score = ?, status = ?, hr_note = ? "
                + "WHERE applicant_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, applicant.getFullName());
            pstmt.setString(2, applicant.getEmail());
            pstmt.setString(3, applicant.getPhone());
            pstmt.setString(4, applicant.getDesiredPosition());
            pstmt.setDouble(5, applicant.getEvaluationScore());
            pstmt.setString(6, applicant.getStatus());
            pstmt.setString(7, applicant.getHrNote());
            pstmt.setString(8, applicant.getApplicantId());

            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error updating applicant: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(String applicantId) {
        String sql = "DELETE FROM applicants WHERE applicant_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, applicantId);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting applicant: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public List<Applicant> searchApplicants(String keyword) {
        List<Applicant> results = new ArrayList<>();
        String sql = "SELECT * FROM applicants WHERE full_name LIKE ? OR applicant_id LIKE ? OR desired_position LIKE ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String likeKeyword = "%" + keyword + "%";
            pstmt.setString(1, likeKeyword);
            pstmt.setString(2, likeKeyword);
            pstmt.setString(3, likeKeyword);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    results.add(mapApplicant(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error searching applicants: " + e.getMessage());
            e.printStackTrace();
        }
        return results;
    }

    private Applicant mapApplicant(ResultSet rs) throws SQLException {
        Applicant applicant = new Applicant();
        applicant.setApplicantId(rs.getString("applicant_id"));
        applicant.setFullName(rs.getString("full_name"));
        applicant.setEmail(rs.getString("email"));
        applicant.setPhone(rs.getString("phone"));
        applicant.setDesiredPosition(rs.getString("desired_position"));
        applicant.setEvaluationScore(rs.getDouble("evaluation_score"));
        applicant.setStatus(rs.getString("status"));
        applicant.setHrNote(rs.getString("hr_note"));
        applicant.setCreatedAt(rs.getTimestamp("created_at"));
        return applicant;
    }
}

