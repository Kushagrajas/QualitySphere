
-- QualitySphere Database Setup

-- Create database
CREATE DATABASE IF NOT EXISTS qualitysphere_db;

-- Select database
USE qualitysphere_db;

-- Create users table
CREATE TABLE IF NOT EXISTS users (
                                     id INT PRIMARY KEY AUTO_INCREMENT,
                                     username VARCHAR(50) NOT NULL,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    status VARCHAR(20)
    );

-- Insert sample users
INSERT INTO users (username, password, email, status)
VALUES
    ('standard_user', 'test123', 'standard@example.com', 'ACTIVE'),
    ('locked_user', 'test456', 'locked@example.com', 'LOCKED'),
    ('admin_user', 'admin123', 'admin@example.com', 'ACTIVE'),
    ('test_user', 'test789', 'test@example.com', 'INACTIVE'),
    ('guest_user', 'guest123', 'guest@example.com', 'ACTIVE');
