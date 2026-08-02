<h1 align="center">🏨 RajStay Hotel Management System</h1>

<p align="center">
  <img src="assets/banner.png" alt="RajStay Banner" width="100%">
</p>

<p align="center">
  <strong>A Modern Full-Stack Hotel Booking & Management Platform</strong>
</p>

<p align="center">
Built with React, Spring Boot, PostgreSQL, JWT Authentication, Docker, and REST APIs.
</p>

<p align="center">
  <a href="https://your-vercel-url.vercel.app">
    <img src="https://img.shields.io/badge/🚀_Live_Demo-Visit-success?style=for-the-badge">
  </a>

  <a href="https://your-render-url.onrender.com/swagger-ui.html">
    <img src="https://img.shields.io/badge/API-Swagger-success?style=for-the-badge">
  </a>

  <img src="https://img.shields.io/github/stars/yourusername/RajStay-Hotel-Management?style=for-the-badge">

  <img src="https://img.shields.io/github/license/yourusername/RajStay-Hotel-Management?style=for-the-badge">
</p>

<p align="center">

![React](https://img.shields.io/badge/React-18-61DAFB?style=flat-square&logo=react)
![Vite](https://img.shields.io/badge/Vite-5-646CFF?style=flat-square&logo=vite)
![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3-brightgreen?style=flat-square&logo=springboot)
![JWT](https://img.shields.io/badge/JWT-Security-black?style=flat-square&logo=jsonwebtokens)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-336791?style=flat-square&logo=postgresql)
![Docker](https://img.shields.io/badge/Docker-Ready-blue?style=flat-square&logo=docker)

</p>

---

# 📖 Overview

RajStay Hotel Management System is a modern **full-stack hotel booking and management platform** that streamlines hotel operations for both customers and administrators.

The platform enables customers to browse rooms, make secure reservations, complete online payments, and manage bookings. Administrators can efficiently manage rooms, reservations, customers, and hotel operations through a centralized dashboard.

---

# ✨ Features

## 👤 Customer Features

- 🔐 Secure User Authentication
- 🏨 Browse Available Rooms
- 🔍 Smart Search & Filters
- 📅 Online Room Booking
- 💳 Secure Payment System
- 📖 Booking History
- ❌ Booking Cancellation
- 👤 User Profile Management

## 👨‍💼 Admin Features

- 📊 Dashboard Analytics
- 🏨 Room Management
- 📅 Booking Management
- 👥 Customer Management
- 💳 Payment Monitoring
- 📈 Hotel Analytics
- 🔒 User Management

## 🔐 Security

- JWT Authentication
- Spring Security
- BCrypt Password Encryption
- Role-Based Authorization

---

# 🏗️ Architecture

```text
                 React + Vite
                      │
                REST API Calls
                      │
                      ▼
          Spring Boot REST API
                      │
      ┌───────────────┴───────────────┐
      │                               │
 Spring Security              JWT Authentication
      │                               │
      └───────────────┬───────────────┘
                      │
              Spring Data JPA
                      │
                 PostgreSQL
```

---

# 🛠️ Tech Stack

| Category | Technologies |
|-----------|--------------|
| Frontend | React, Vite, Tailwind CSS |
| Backend | Spring Boot, Java 17 |
| Database | PostgreSQL |
| Security | Spring Security, JWT |
| ORM | Spring Data JPA |
| Build Tool | Maven |
| Containerization | Docker |
| Deployment | Vercel, Render |

---

# 📂 Folder Structure

```text
RajStay/
│
├── frontend/
│   ├── src/
│   ├── public/
│   ├── package.json
│   └── vite.config.js
│
├── backend/
│   ├── src/
│   ├── pom.xml
│   ├── Dockerfile
│   └── application.properties
│
├── assets/
│   └── banner.png
│
└── README.md
```

---

# 🚀 Installation

## Clone Repository

```bash
git clone https://github.com/yourusername/RajStay-Hotel-Management.git

cd RajStay-Hotel-Management
```

## Backend

```bash
cd backend

mvn clean install

mvn spring-boot:run
```

Backend runs on:

```
http://localhost:8080
```

Swagger UI:

```
http://localhost:8080/swagger-ui.html
```

---

## Frontend

```bash
cd frontend

npm install

npm run dev
```

Frontend runs on:

```
http://localhost:5173
```

---

# ⚙️ Environment Variables

### Frontend

```env
VITE_API_URL=http://localhost:8080/api/v1
```

### Backend

```properties
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/hoteldb
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=password
JWT_SECRET=your-secret-key
```

---

# 📚 API Documentation

After running the backend, open:

```
http://localhost:8080/swagger-ui.html
```

---

# ☁️ Deployment

| Service | Platform |
|----------|----------|
| Frontend | Vercel |
| Backend | Render |
| Database | PostgreSQL |

---

# 🚀 Future Enhancements

- 🤖 AI Hotel Assistant
- 📱 Mobile Application
- ⭐ Customer Reviews
- 🌍 Multi-language Support
- 💬 Live Chat
- 📧 Email Notifications
- 📊 Advanced Analytics
- 🧾 Invoice Generation

---

# 👨‍💻 Author

## Rishiraj Prasad Yadav

**Java Full Stack Developer**

- ☕ Java
- 🍃 Spring Boot
- ⚛️ React
- 🐘 PostgreSQL

**GitHub**

https://github.com/Rishiraj2024



<div align="center">

### ⭐ If you found this project useful, please consider giving it a Star!

Made with ❤️ by **Rishiraj Prasad Yadav**

</div>
