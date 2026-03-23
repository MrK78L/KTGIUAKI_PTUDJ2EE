-- Database Setup Script for Course Registration System

-- Create database if not exists
CREATE DATABASE IF NOT EXISTS course_registration;
USE course_registration;

-- Create role table
CREATE TABLE IF NOT EXISTS role (
    role_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create student table
CREATE TABLE IF NOT EXISTS student (
    student_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    full_name VARCHAR(100),
    oauth2_id VARCHAR(255),
    oauth2_provider VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_username (username),
    INDEX idx_email (email),
    INDEX idx_oauth2_id (oauth2_id)
);

-- Create student_role junction table
CREATE TABLE IF NOT EXISTS student_role (
    student_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (student_id, role_id),
    FOREIGN KEY (student_id) REFERENCES student(student_id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES role(role_id) ON DELETE CASCADE
);

-- Create category table
CREATE TABLE IF NOT EXISTS category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    description LONGTEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_name (name)
);

-- Create course table
CREATE TABLE IF NOT EXISTS course (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(200) NOT NULL,
    description LONGTEXT,
    image LONGTEXT,
    credits INT NOT NULL,
    lecturer VARCHAR(100) NOT NULL,
    category_id BIGINT NOT NULL,
    max_students INT DEFAULT 50,
    enrolled_count INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES category(id) ON DELETE CASCADE,
    INDEX idx_name (name),
    INDEX idx_lecturer (lecturer),
    INDEX idx_category (category_id)
);

-- Create enrollment table
CREATE TABLE IF NOT EXISTS enrollment (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    enroll_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    grade VARCHAR(2),
    status VARCHAR(20) DEFAULT 'ACTIVE',
    UNIQUE KEY unique_student_course (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES student(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES course(id) ON DELETE CASCADE,
    INDEX idx_student (student_id),
    INDEX idx_course (course_id),
    INDEX idx_status (status)
);

-- Insert default roles
INSERT INTO role (name) VALUES ('ADMIN');
INSERT INTO role (name) VALUES ('STUDENT');

-- Insert sample categories
INSERT INTO category (name, description) VALUES ('Tin học', 'Các học phần về Tin học');
INSERT INTO category (name, description) VALUES ('Kỹ thuật', 'Các học phần về kỹ thuật');
INSERT INTO category (name, description) VALUES ('Kinh doanh', 'Các học phần về kinh doanh');
INSERT INTO category (name, description) VALUES ('Ngoại ngữ', 'Các học phần về ngoại ngữ');
INSERT INTO category (name, description) VALUES ('Khoa học', 'Các học phần về khoa học');

-- Add indexes for performance optimization
ALTER TABLE course ADD FULLTEXT INDEX ft_course_search (name, lecturer, description);
