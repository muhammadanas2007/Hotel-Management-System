CREATE DATABASE IF NOT EXISTS hotelMS1;
USE hotelMS1;

CREATE TABLE IF NOT EXISTS login (
    username VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL,
    PRIMARY KEY (username)
);

CREATE TABLE IF NOT EXISTS login2 (
    user_name VARCHAR(50) NOT NULL,
    password  VARCHAR(50) NOT NULL,
    PRIMARY KEY (user_name)
);

CREATE TABLE IF NOT EXISTS room (
    roomnumber      VARCHAR(20) NOT NULL,
    availability    VARCHAR(20),
    cleaning_status VARCHAR(20),
    price           VARCHAR(20),
    bed_type        VARCHAR(30),
    PRIMARY KEY (roomnumber)
);

CREATE TABLE IF NOT EXISTS customer (
    id          VARCHAR(30),
    number      VARCHAR(50) NOT NULL,
    name        VARCHAR(100),
    gender      VARCHAR(10),
    country     VARCHAR(50),
    room        VARCHAR(20),
    checkintime VARCHAR(100),
    deposit     VARCHAR(30),
    PRIMARY KEY (number)
);

CREATE TABLE IF NOT EXISTS employee (
    name   VARCHAR(100),
    age    VARCHAR(10),
    gender VARCHAR(10),
    job    VARCHAR(50),
    salary VARCHAR(30),
    phone  VARCHAR(20),
    email  VARCHAR(100),
    aadhar VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS driver (
    name      VARCHAR(100),
    age       VARCHAR(10),
    gender    VARCHAR(10),
    company   VARCHAR(50),
    carname   VARCHAR(50),
    available VARCHAR(10),
    location  VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS department (
    department_name VARCHAR(50),
    work            VARCHAR(100),
    budget          VARCHAR(30),
    location        VARCHAR(50)
);

INSERT IGNORE INTO login (username, password) VALUES ('admin', 'admin123');
INSERT IGNORE INTO login2 (user_name, password) VALUES ('admin', 'admin123');
INSERT IGNORE INTO room VALUES ('101', 'Available', 'Cleaned', '2000', 'Single Bed');
INSERT IGNORE INTO room VALUES ('102', 'Available', 'Cleaned', '3500', 'Double Bed');
INSERT IGNORE INTO department VALUES ('Reception', 'Front Desk Handling', '50000', 'Ground Floor');
INSERT IGNORE INTO driver VALUES ('John Doe', '35', 'Male', 'Toyota', 'Innova', 'YES', 'City Center');
