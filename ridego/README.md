# RideGo — Full-stack ride booking MVP

RideGo is a Git-ready Uber/Ola-style **web application MVP** built with React, Spring Boot, Spring Security/JWT, and MySQL.

## Features
- Passenger, driver, and admin roles
- Registration and login with JWT authentication
- Driver profile/vehicle registration and admin approval
- Driver online/offline availability
- Passenger ride booking with estimated fare
- Driver ride request acceptance/rejection
- Ride lifecycle: REQUESTED → ACCEPTED → ARRIVED → IN_PROGRESS → COMPLETED
- Cash and Razorpay-ready online payment workflow (online mode is a clearly marked demo stub until credentials are configured)
- Ride history, driver earnings summary, admin dashboard
- Responsive React UI

## Prerequisites
- Java 17+
- Maven 3.9+
- Node.js 20+
- MySQL 8+

## 1. Database
Create a MySQL database:
```sql
CREATE DATABASE ridego_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## 2. Backend
```bash
cd backend
```
Set environment variables (or edit `src/main/resources/application.yml`):
```bash
export DB_URL='jdbc:mysql://localhost:3306/ridego_db'
export DB_USERNAME='root'
export DB_PASSWORD='your_mysql_password'
export JWT_SECRET='replace-this-with-a-long-random-secret-at-least-32-characters'
```
Run:
```bash
mvn spring-boot:run
```
Backend: http://localhost:8080

### Demo admin account
A demo admin is **not** created automatically. Register a user normally, then promote the account using SQL:
```sql
UPDATE users SET role = 'ADMIN' WHERE email = 'your-email@example.com';
```
Log out and log in again to receive the ADMIN role in the JWT.

## 3. Frontend
In another terminal:
```bash
cd frontend
cp .env.example .env
npm install
npm run dev
```
Open http://localhost:5173

## 4. Main API endpoints
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/auth/me`
- `GET /api/rides/estimate?pickup=...&destination=...`
- `POST /api/rides`
- `GET /api/rides/my`
- `GET /api/rides/available` (driver)
- `POST /api/rides/{id}/accept` (driver)
- `POST /api/rides/{id}/reject` (driver)
- `POST /api/rides/{id}/status` (driver)
- `POST /api/rides/{id}/payment` (passenger)
- `POST /api/drivers/profile` (driver)
- `GET /api/drivers/pending` (admin)
- `POST /api/drivers/{id}/approve` (admin)
- `GET /api/admin/summary` (admin)

## Notes and production checklist
This repository is a functional learning/demo MVP, not a production ride-hailing platform. It does not yet include live GPS tracking, WebSocket push updates, real map routing, or live payment capture. Before public launch:
- Integrate and verify a real maps/geocoding/distance provider; current fare estimation uses a deterministic approximate distance for demonstration.
- Configure Razorpay server-side order creation, signature verification, webhook handling, and refunds. The current online-payment flow is a demo placeholder and does not charge money; it remains pending until a real payment gateway integration verifies the transaction.
- Add OTP/phone verification, document upload storage, stronger fraud/risk controls, rate limiting, audit logs, privacy policy, terms, emergency/SOS, support workflows, and monitoring.
- Use HTTPS, a strong secret manager, database migrations (Flyway), backups, and production CORS settings.
- Validate local transport regulations, driver licensing, insurance, taxes, and payment compliance before operating.

## Git
```bash
git init
git add .
git commit -m "Initial RideGo full-stack application"
```
