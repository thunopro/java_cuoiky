USE recruitment_db;

-- 1. Seed USERS
INSERT INTO users (username, password, role) VALUES 
('admin', 'HRadmin01', 'ADMIN'),
('hr_manager', 'HRmana01', 'HR_STAFF'),
('staff01', 'HRstaff01', 'HR_STAFF');

-- 2. Seed APPLICANTS
INSERT INTO applicants (applicant_id, full_name, email, phone, desired_position, evaluation_score, status, credential_strength, hr_note) VALUES 
('AP001', 'Phan Đăng Vũ', 'vu.phan@email.com', '0912345678', 'Java Developer', 8.5, 'Approved', 'Strong', 'Good English'),
('AP002', 'Vũ Quốc Huy', 'huy.vu@email.com', '0987654321', 'Tester', 6.0, 'Review Required', 'Moderate', 'Need training'),
('AP003', 'Nguyễn Khắc Thụ', 'thu.nguyen@email.com', '0909009009', 'PM', 9.2, 'Approved', 'Strong', 'Leadership'),
('AP004', 'Trần Khải Vân', 'van.tran@email.com', '0918181818', 'Frontend', 4.5, 'Rejected', 'Weak', 'Weak skills');


-- 3. Seed LOGS
INSERT INTO system_logs (username, action, timestamp, details) VALUES 
('admin', 'LOGIN', '2025-12-20 08:00:00', 'Admin logged in'),
('hr_manager', 'LOGIN', '2025-12-20 08:30:00', 'HR logged in'),
('hr_manager', 'CREATE_APPLICANT', '2025-12-20 09:15:00', 'Created AP001'),
('hr_manager', 'SCREENING', '2025-12-20 09:20:00', 'Screened AP001'),
('admin', 'DELETE_APPLICANT', '2025-12-21 14:00:00', 'Deleted spam data'),
('staff01', 'LOGIN_FAIL', '2025-12-22 10:00:00', 'Wrong password');
