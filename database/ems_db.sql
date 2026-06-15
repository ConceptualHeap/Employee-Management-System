CREATE DATABASE IF NOT EXISTS ems_db;
USE ems_db;

CREATE TABLE Employees (
	emp_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(64) NOT NULL,
    email VARCHAR(64) NOT NULL UNIQUE,
    department VARCHAR(64),
    salary decimal(10, 2),
    phone varchar(16),
    joined_date date
);

CREATE TABLE Users (
	user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(64) NOT NULL UNIQUE,
    password VARCHAR(256) NOT NULL,
    role ENUM('ADMIN', 'EMPLOYEE') NOT NULL,
    emp_id INT REFERENCES Employees(emp_id)
);

-- default admin account --
INSERT INTO Users (username, password, role) VALUES ('admin', sha2('com.ems.admin', 256), 'ADMIN');