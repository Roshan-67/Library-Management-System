CREATE DATABASE IF NOT EXISTS lms;
USE lms;

CREATE TABLE IF NOT EXISTS books (
  id INT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  status ENUM('available','issued') NOT NULL DEFAULT 'available'
);

INSERT INTO books (id, name, status) VALUES
(102, 'Mathematics', 'available'),
(109, 'DSA', 'available'),
(111, 'OS', 'available'),
(112, 'COA', 'available')
ON DUPLICATE KEY UPDATE name=VALUES(name), status=VALUES(status);
