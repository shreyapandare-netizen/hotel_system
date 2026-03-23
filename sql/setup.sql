CREATE DATABASE IF NOT EXISTS hoteldb;
USE hoteldb;

CREATE TABLE IF NOT EXISTS rooms (
    room_id INT AUTO_INCREMENT PRIMARY KEY,
    room_number VARCHAR(10) NOT NULL UNIQUE,
    room_type ENUM('SINGLE','DOUBLE','SUITE') NOT NULL,
    price_per_night DECIMAL(10,2) NOT NULL,
    is_available BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS guests (
    guest_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(20),
    id_proof VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS reservations (
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,
    guest_id INT NOT NULL,
    room_id INT NOT NULL,
    check_in_date DATE NOT NULL,
    check_out_date DATE,
    total_amount DECIMAL(10,2),
    status ENUM('ACTIVE','CHECKED_OUT') NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (guest_id) REFERENCES guests(guest_id),
    FOREIGN KEY (room_id) REFERENCES rooms(room_id)
);

INSERT INTO rooms (room_number, room_type, price_per_night) VALUES
('101','SINGLE',1500.00),('102','SINGLE',1500.00),
('103','DOUBLE',2500.00),('104','DOUBLE',2500.00),
('201','SUITE',5000.00),('202','SUITE',5000.00),
('301','SINGLE',1800.00),('302','DOUBLE',3000.00);
