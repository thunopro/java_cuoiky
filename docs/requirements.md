5 Project 5: Recruitment and Applicant Screening System
5.1 Problem Description
A company’s HR department requires a screening tool to evaluate applicants based on
personal information and credential strength. The current manual workflow results in
inconsistent validation, weak password checks, missing information, and no centralized
record of applicant evaluations. In addition, there is no login mechanism, allowing unre-
stricted access to applicant data and validation results.
The upgraded system must operate as a complete applicant screening platform and
provide:
• Secure login and role-based access restrictions
• Applicant profile management
• Automated credential and password validation
• Custom exception handling for validation failures
• Screening result reports and logging
• Search, filtering, and applicant status classification
• Persistent storage using sequential files
• A full Java Swing GUI for all workflows
5.2 Functional Requirements
FR-0: Login and Authentication
• FR-0.1: The system shall provide a login screen requiring username and password.
• FR-0.2: The system shall validate credentials using a stored user file.
• FR-0.3: The system shall support multiple user roles (Admin, HR Staff).
• FR-0.4: Only Admin users shall be allowed to delete applicant records or view
system logs.
• FR-0.5: The system shall log successful logins and logouts.
FR-1: Applicant Management
• FR-1.1: The system shall allow creating, updating, and deleting applicant profiles.
• FR-1.2: Applicant profiles shall include name, ID, email, phone, and desired posi-
tion.
• FR-1.3: The system shall validate phone number and email formats.
• FR-1.4: The system shall allow searching applicants by name, ID, or desired posi-
tion.
FR-2: Credential and Password Validation
• FR-2.1: The system shall validate passwords using the following rules:
– At least 2 uppercase letters
– At least 3 lowercase letters
– At least 1 digit
– Minimum length requirement
• FR-2.2: The system shall validate credential strength using Character class meth-
ods.
• FR-2.3: When validation fails, the system shall throw a Custom Checked Exception
(InvalidCredentialException).
• FR-2.4: The system shall classify applicant credential strength (Strong, Moderate,
Weak).
FR-3: Screening and Evaluation
• FR-3.1: The system shall compute an evaluation score for each applicant based on
predefined HR rules.
• FR-3.2: The system shall categorize applicants (Approved, Review Required, Re-
jected) based on their evaluation scores.
• FR-3.3: The system shall generate a screening report summarizing validation results
and category.
• FR-3.4: The system shall maintain an audit log for all screening actions and vali-
dation failures.
FR-4: Additional Core Features
• FR-4.1: The system shall allow exporting applicant screening results to CSV.
• FR-4.2: The system shall allow adding HR notes or comments to each applicant.
• FR-4.3: The system shall prevent duplicate applicant IDs.
• FR-4.4: The system shall provide a feature to mark applicants as “Shortlisted” for
further interviews.
FR-5: Dashboard and Search
• FR-5.1: The system shall display all applicants in a sortable list (name, ID, score,
category).
• FR-5.2: The system shall filter applicants by category (Approved, Review Required,
Rejected).
• FR-5.3: The system shall support keyword search across applicant names, IDs, and
positions.
• FR-5.4: The system shall provide summary statistics (total applicants, approval
rate, rejection rate).
FR-6: Persistence and GUI Requirements
• FR-6.1: The system shall store applicant profiles and screening results using Se-
quential File I/O.
• FR-6.2: The system shall store user login credentials in an encoded file.
• FR-6.3: The GUI shall include tabs for Applicants, Screening, Reports, and Dash-
board.
• FR-6.4: The GUI shall show validation errors and custom exception messages using
JOptionPane.
• FR-6.5: The GUI shall update evaluation results and classifications in real time.