CREATE DATABASE IF NOT EXISTS helpdesk_db;
USE helpdesk_db;

CREATE TABLE IF NOT EXISTS tickets (
  id INT AUTO_INCREMENT PRIMARY KEY,
  requester VARCHAR(100) NOT NULL,
  subject VARCHAR(180) NOT NULL,
  category VARCHAR(60) NOT NULL,
  priority ENUM('Low','Medium','High') NOT NULL DEFAULT 'Medium',
  description TEXT NOT NULL,
  status ENUM('Open','In Progress','Resolved') NOT NULL DEFAULT 'Open',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO tickets (requester, subject, category, priority, description, status)
VALUES
('Demo User','Unable to login','Account','High','Password reset is not working','Open'),
('Demo User','Wi-Fi connectivity','Network','Medium','Laptop cannot connect to campus Wi-Fi','In Progress');
