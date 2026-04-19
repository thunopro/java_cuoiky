DROP DATABASE IF EXISTS recruitment_db;
CREATE DATABASE recruitment_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE recruitment_db;

-- =============================================
-- =============================================
CREATE TABLE users (
    username VARCHAR(50) NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'HR_STAFF') NOT NULL,
    PRIMARY KEY (username)
);

-- =============================================
-- Bảng APPLICANTS
-- =============================================
CREATE TABLE applicants (
    applicant_id VARCHAR(20) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    desired_position VARCHAR(50),
    evaluation_score DOUBLE DEFAULT 0.0,
    status ENUM('Approved', 'Review Required', 'Rejected', 'Shortlisted') DEFAULT 'Review Required',
    credential_strength VARCHAR(10),
    hr_note TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (applicant_id),
    UNIQUE (email)
);

-- =============================================
-- Bảng SYSTEM_LOGS
-- =============================================
CREATE TABLE system_logs (
    log_id INT AUTO_INCREMENT,
    username VARCHAR(50),
    action VARCHAR(50),
    timestamp DATETIME DEFAULT CURRENT_TIMESTAMP,
    details TEXT,
    PRIMARY KEY (log_id),
    FOREIGN KEY (username) REFERENCES users(username) ON DELETE SET NULL
);
