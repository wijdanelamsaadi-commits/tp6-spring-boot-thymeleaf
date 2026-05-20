CREATE DATABASE IF NOT EXISTS tp6_spring_boot_thymeleaf;

USE tp6_spring_boot_thymeleaf;

CREATE TABLE IF NOT EXISTS students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    age INT NOT NULL
);
