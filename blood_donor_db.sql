-- BloodCare - Blood Donor Management System
-- MySQL database script
-- Creates the schema used by donor registration/login and admin login.

CREATE DATABASE IF NOT EXISTS blood_donor_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE blood_donor_db;

CREATE TABLE IF NOT EXISTS donors (
    donor_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    age TINYINT UNSIGNED NOT NULL,
    gender ENUM('Male', 'Female', 'Other') NOT NULL,
    blood_group ENUM('A+', 'A-', 'B+', 'B-', 'AB+', 'AB-', 'O+', 'O-') NOT NULL,
    city VARCHAR(100) NOT NULL,
    address TEXT NOT NULL,
    is_available BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT chk_donor_age CHECK (age BETWEEN 18 AND 100)
);

CREATE TABLE IF NOT EXISTS admins (
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_donors_blood_group_city
    ON donors (blood_group, city);

CREATE INDEX idx_donors_availability
    ON donors (is_available);

-- Create an administrator account through your application or insert
-- a securely generated password hash. Do not store a plain-text password.
--
-- Example:
-- INSERT INTO admins (full_name, email, password_hash)
-- VALUES ('System Administrator', 'admin@example.com', '<SECURE_PASSWORD_HASH>');
--
-- Donor records are added through the donor registration page.
