-- ============================================
-- CompanyWebsite – MySQL Schema & Seed Data
-- ============================================
-- Run this ONCE to create the database.
-- Spring Boot (ddl-auto=update) will create
-- tables automatically; this file is for
-- manual setup or reference.
-- ============================================

-- 1. Create & select database
CREATE DATABASE IF NOT EXISTS company_website
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE company_website;

-- ============================================
-- TABLES
-- ============================================

-- Categories
CREATE TABLE IF NOT EXISTS categories (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255)
);

-- Products
CREATE TABLE IF NOT EXISTS products (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(150) NOT NULL,
    price       DECIMAL(10,2) NOT NULL,
    description TEXT,
    image_path  VARCHAR(500),
    is_featured TINYINT(1) DEFAULT 0,
    is_active   TINYINT(1) DEFAULT 1,
    category_id BIGINT,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE SET NULL
);

-- Offers
CREATE TABLE IF NOT EXISTS offers (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    discount_percentage INT NOT NULL,
    valid_from          DATE NOT NULL,
    valid_until         DATE NOT NULL,
    is_active           TINYINT(1) DEFAULT 1,
    description         VARCHAR(255),
    product_id          BIGINT UNIQUE,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
);

-- Orders
CREATE TABLE IF NOT EXISTS orders (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_name   VARCHAR(100) NOT NULL,
    phone_number    VARCHAR(15) NOT NULL,
    address         TEXT NOT NULL,
    item_name       VARCHAR(200) NOT NULL,
    item_image_path VARCHAR(500),
    status          ENUM('PENDING','PROCESSING','COMPLETED','CANCELLED') DEFAULT 'PENDING',
    order_date      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    completed_date  DATETIME,
    notes           VARCHAR(500)
);

-- Gallery
CREATE TABLE IF NOT EXISTS gallery (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    image_path  VARCHAR(500) NOT NULL,
    title       VARCHAR(200),
    description VARCHAR(500),
    uploaded_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_active   TINYINT(1) DEFAULT 1
);

-- Admin Users
CREATE TABLE IF NOT EXISTS admin_users (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    username  VARCHAR(50) NOT NULL UNIQUE,
    password  VARCHAR(255) NOT NULL,
    full_name VARCHAR(100),
    role      VARCHAR(20) DEFAULT 'ROLE_ADMIN',
    is_active TINYINT(1) DEFAULT 1
);

-- ============================================
-- SEED DATA
-- ============================================

-- Default categories
INSERT IGNORE INTO categories (name, description) VALUES
('Electronics',       'Browse our Electronics collection'),
('Clothing',          'Browse our Clothing collection'),
('Food & Beverages',  'Browse our Food & Beverages collection'),
('Home & Kitchen',    'Browse our Home & Kitchen collection'),
('Books',             'Browse our Books collection');

-- Default admin user
-- Password: admin123 (BCrypt encoded)
INSERT IGNORE INTO admin_users (username, password, full_name, role, is_active)
VALUES (
    'admin',
    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
    'Administrator',
    'ROLE_ADMIN',
    1
);

-- Sample products
INSERT IGNORE INTO products (name, price, description, is_featured, is_active, category_id) VALUES
('Premium Wireless Headphones', 2999.00, 'High-quality wireless headphones with noise cancellation and 30-hour battery life.', 1, 1, 1),
('Cotton Casual T-Shirt',        499.00, 'Comfortable 100% cotton casual t-shirt available in multiple colors.', 0, 1, 2),
('Organic Green Tea (100g)',      299.00, 'Premium organic green tea sourced from the finest gardens.', 1, 1, 3),
('Stainless Steel Water Bottle', 599.00, 'Insulated 1L stainless steel bottle – keeps drinks cold 24hrs.', 0, 1, 4),
('Spring Boot in Action',        799.00, 'Comprehensive guide to building production-ready Spring Boot applications.', 1, 1, 5);

-- Sample offer (20% off headphones, valid for 30 days)
INSERT IGNORE INTO offers (discount_percentage, valid_from, valid_until, is_active, description, product_id)
SELECT 20, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 30 DAY), 1, 'Launch discount!', id
FROM products WHERE name = 'Premium Wireless Headphones' LIMIT 1;

-- ============================================
-- USEFUL QUERIES FOR REFERENCE
-- ============================================

-- View all active products with category
-- SELECT p.*, c.name as category_name FROM products p LEFT JOIN categories c ON p.category_id = c.id WHERE p.is_active = 1;

-- View all active offers with product info
-- SELECT o.*, p.name as product_name, p.price FROM offers o JOIN products p ON o.product_id = p.id WHERE o.is_active = 1 AND CURDATE() BETWEEN o.valid_from AND o.valid_until;

-- View pending orders
-- SELECT * FROM orders WHERE status = 'PENDING' ORDER BY order_date DESC;
