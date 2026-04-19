USE recruitment_db;

-- Nếu có bản ghi nào đang là Pending, ta update nó thành Review Required trước khi Alter để tránh lỗi Data Truncation
UPDATE applicants SET status = 'Review Required' WHERE status = 'Pending';

-- Thay đổi cột status để loại bỏ Pending và set default
ALTER TABLE applicants MODIFY COLUMN status ENUM('Approved', 'Review Required', 'Rejected', 'Shortlisted') DEFAULT 'Review Required';
