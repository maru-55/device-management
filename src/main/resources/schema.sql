DROP TABLE IF EXISTS reservations;
DROP TABLE IF EXISTS devices;
DROP TABLE IF EXISTS users;

CREATE TABLE users
(
    id BIGINT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    authority enum('ADMIN', 'USER') NOT NULL
);

CREATE TABLE devices
(
    id BIGINT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    model_number VARCHAR(255),
    serial_number VARCHAR(255),
    introduction_date DATE,
    location VARCHAR(255),
    status VARCHAR(255) NOT NULL,
    is_delete BOOLEAN NOT NULL DEFAULT false
);

CREATE TABLE reservations
(
    id BIGINT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    device_id BIGINT NOT NULL ,
    user_id  BIGINT NOT NULL,
    start_date DATE,
    end_date DATE,
    status VARCHAR(255) NOT NULL,
    FOREIGN KEY (device_id) REFERENCES devices(id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);