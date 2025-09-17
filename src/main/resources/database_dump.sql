CREATE DATABASE IF NOT EXISTS test_db;

USE test_db;

CREATE TABLE doctor (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        first_name VARCHAR(255),
                        last_name VARCHAR(255),
                        timezone VARCHAR(255)
);

CREATE TABLE patient (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         first_name VARCHAR(255),
                         last_name VARCHAR(255)
);

CREATE TABLE visit (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       start_date_time DATETIME,
                       end_date_time DATETIME,
                       patient_id INT,
                       doctor_id INT,
                       FOREIGN KEY (patient_id) REFERENCES patient(id),
                       FOREIGN KEY (doctor_id) REFERENCES doctor(id)
);

INSERT INTO doctor (first_name, last_name, timezone) VALUES ('John', 'Doe', 'Europe/Kiev');
INSERT INTO doctor (first_name, last_name, timezone) VALUES ('Jane', 'Smith', 'Europe/Kiev');

INSERT INTO patient (first_name, last_name) VALUES ('Alice', 'Johnson');
INSERT INTO patient (first_name, last_name) VALUES ('Bob', 'Williams');

INSERT INTO visit (start_date_time, end_date_time, patient_id, doctor_id)
VALUES ('2025-09-17 15:00:00', '2025-09-17 16:00:00', 1, 1);
INSERT INTO visit (start_date_time, end_date_time, patient_id, doctor_id)
VALUES ('2025-09-18 15:00:00', '2025-09-18 16:00:00', 1, 2);
INSERT INTO visit (start_date_time, end_date_time, patient_id, doctor_id)
VALUES ('2025-09-19 15:00:00', '2025-09-19 16:00:00', 2, 1);
INSERT INTO visit (start_date_time, end_date_time, patient_id, doctor_id)
VALUES ('2025-09-20 15:00:00', '2025-09-20 16:00:00', 2, 2);
