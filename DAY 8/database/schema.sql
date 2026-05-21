-- Create Database
CREATE DATABASE IF NOT EXISTS hospital_db;
USE hospital_db;

-- Users Table for Authentication
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('admin', 'receptionist') NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Patients Table
CREATE TABLE patients (
    patient_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender ENUM('Male', 'Female', 'Other') NOT NULL,
    phone VARCHAR(15) NOT NULL,
    email VARCHAR(100),
    address TEXT,
    blood_group VARCHAR(5),
    emergency_contact VARCHAR(15),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Doctors Table
CREATE TABLE doctors (
    doctor_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    specialization VARCHAR(100) NOT NULL,
    qualification VARCHAR(100),
    phone VARCHAR(15) NOT NULL,
    email VARCHAR(100),
    experience_years INT,
    consultation_fee DECIMAL(10,2),
    available_days VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Appointments Table
CREATE TABLE appointments (
    appointment_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_date DATE NOT NULL,
    appointment_time TIME NOT NULL,
    status ENUM('scheduled', 'completed', 'cancelled', 'no_show') DEFAULT 'scheduled',
    symptoms TEXT,
    remarks TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id) ON DELETE CASCADE
);

-- Medical Records Table
CREATE TABLE medical_records (
    record_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_id INT,
    diagnosis TEXT NOT NULL,
    prescription TEXT,
    test_results TEXT,
    notes TEXT,
    record_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id) ON DELETE CASCADE,
    FOREIGN KEY (appointment_id) REFERENCES appointments(appointment_id) ON DELETE SET NULL
);

-- Insert Sample Users
INSERT INTO users (username, password, role, full_name) VALUES
('admin', 'admin123', 'admin', 'System Administrator'),
('reception', 'recep123', 'receptionist', 'John Reception');

-- Insert Sample Patients
INSERT INTO patients (first_name, last_name, date_of_birth, gender, phone, email, address, blood_group, emergency_contact) VALUES
('John', 'Doe', '1985-03-15', 'Male', '9876543210', 'john.doe@email.com', '123 Main St, New York', 'O+', '9876543211'),
('Jane', 'Smith', '1990-07-22', 'Female', '9876543212', 'jane.smith@email.com', '456 Oak Ave, Los Angeles', 'A+', '9876543213'),
('Robert', 'Johnson', '1978-11-30', 'Male', '9876543214', 'robert.j@email.com', '789 Pine Rd, Chicago', 'B+', '9876543215');

-- Insert Sample Doctors
INSERT INTO doctors (first_name, last_name, specialization, qualification, phone, email, experience_years, consultation_fee, available_days) VALUES
('Dr. Sarah', 'Williams', 'Cardiologist', 'MD, DM Cardiology', '9876543216', 'sarah.williams@hospital.com', 12, 1500.00, 'Mon, Wed, Fri'),
('Dr. Michael', 'Brown', 'Neurologist', 'MD, DM Neurology', '9876543217', 'michael.brown@hospital.com', 8, 1200.00, 'Tue, Thu, Sat'),
('Dr. Emily', 'Davis', 'Pediatrician', 'MD Pediatrics', '9876543218', 'emily.davis@hospital.com', 6, 800.00, 'Mon, Tue, Thu, Fri');

-- Insert Sample Appointments
INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time, status, symptoms) VALUES
(1, 1, '2024-01-20', '10:00:00', 'scheduled', 'Chest pain and shortness of breath'),
(2, 2, '2024-01-20', '11:30:00', 'scheduled', 'Severe headache and dizziness'),
(3, 3, '2024-01-21', '09:00:00', 'completed', 'Fever and cough');

-- Insert Sample Medical Records
INSERT INTO medical_records (patient_id, doctor_id, appointment_id, diagnosis, prescription, notes) VALUES
(3, 3, 3, 'Viral Infection', 'Paracetamol 500mg twice daily for 5 days, Rest and hydration', 'Patient showed improvement');
