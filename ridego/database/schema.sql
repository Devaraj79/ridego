CREATE DATABASE IF NOT EXISTS ridego_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ridego_db;
-- Hibernate creates/updates tables on first backend startup.
-- After registering your account, promote it to admin:
-- UPDATE users SET role='ADMIN' WHERE email='your-email@example.com';
