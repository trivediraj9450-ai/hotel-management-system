CREATE DATABASE IF NOT EXISTS hotel_db;
USE hotel_db;

CREATE TABLE IF NOT EXISTS rooms (
    room_no INT PRIMARY KEY,
    room_type VARCHAR(20) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    status VARCHAR(15) NOT NULL DEFAULT 'AVAILABLE'
);

CREATE TABLE IF NOT EXISTS guests (
    guest_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(60) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    id_proof VARCHAR(40)
);

CREATE TABLE IF NOT EXISTS bookings (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    room_no INT NOT NULL,
    guest_id INT NOT NULL,
    check_in DATE NOT NULL,
    check_out DATE NOT NULL,
    total_amount DECIMAL(10,2) DEFAULT 0,
    status VARCHAR(15) NOT NULL DEFAULT 'BOOKED',
    FOREIGN KEY (room_no) REFERENCES rooms(room_no),
    FOREIGN KEY (guest_id) REFERENCES guests(guest_id)
);

CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(30) PRIMARY KEY,
    password VARCHAR(30) NOT NULL
);

INSERT IGNORE INTO users VALUES ('admin', 'admin123');

INSERT IGNORE INTO rooms VALUES
(101, 'Single', 1500, 'AVAILABLE'),
(102, 'Single', 1500, 'AVAILABLE'),
(201, 'Double', 2500, 'AVAILABLE'),
(202, 'Double', 2500, 'AVAILABLE'),
(301, 'Deluxe', 4000, 'AVAILABLE'),
(401, 'Suite', 6500, 'AVAILABLE');