package model;

import java.sql.Timestamp;

public class Applicant {
    private String applicantId;
    private String fullName;
    private String email;
    private String phone;
    private String desiredPosition;
    private double evaluationScore;
    private String status;
    private String hrNote;
    private Timestamp createdAt;

    public Applicant() {
    }

    public Applicant(String applicantId, String fullName, String email, String phone,
                     String desiredPosition, double evaluationScore, String status,
                     String hrNote, Timestamp createdAt) {
        this.applicantId = applicantId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.desiredPosition = desiredPosition;
        this.evaluationScore = evaluationScore;
        this.status = status;
        this.hrNote = hrNote;
        this.createdAt = createdAt;
    }

    public String getApplicantId() {
        return applicantId;
    }

    public void setApplicantId(String applicantId) {
        this.applicantId = applicantId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDesiredPosition() {
        return desiredPosition;
    }

    public void setDesiredPosition(String desiredPosition) {
        this.desiredPosition = desiredPosition;
    }

    public double getEvaluationScore() {
        return evaluationScore;
    }

    public void setEvaluationScore(double evaluationScore) {
        this.evaluationScore = evaluationScore;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getHrNote() {
        return hrNote;
    }

    public void setHrNote(String hrNote) {
        this.hrNote = hrNote;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Applicant{" +
                "applicantId='" + applicantId + '\'' +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", desiredPosition='" + desiredPosition + '\'' +
                ", evaluationScore=" + evaluationScore +
                ", status='" + status + '\'' +
                ", hrNote='" + hrNote + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}