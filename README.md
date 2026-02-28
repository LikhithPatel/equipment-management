# Equipment Management System

A full-stack Equipment Management application built using:

- Backend: Spring Boot (Java)
- Frontend: React (Vite)
- Database: MySQL

---

## 📁 Project Structure

```
/backend   → Spring Boot REST API
/frontend  → React + Tailwind UI
/db        → Database schema and sample data
```

---

# 🚀 Setup Instructions

---

## 🔧 Backend Setup

### 1. Navigate to backend folder

```
cd backend
```

### 2. Configure Database

Update `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/equipment_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### 3. Run Backend

Using Maven:

```
mvn spring-boot:run
```

Backend runs at:

```
http://localhost:8080
```

API Base URL:

```
http://localhost:8080/api/equipment
```

---

## 💻 Frontend Setup

### 1. Navigate to frontend folder

```
cd frontend
```

### 2. Install Dependencies

```
npm install
```

### 3. Run Frontend

```
npm run dev
```

Frontend runs at:

```
http://localhost:5173
```

---

# 🗄 Database Setup

1. Create database:

```
CREATE DATABASE equipment_db;
```

2. Run schema file:

```
source db/schema.sql;
```

3. Run sample data:

```
source db/sample-data.sql;
```

---

# 📦 Additional Libraries Used

### Backend
- Spring Boot
- Spring Data JPA
- Lombok
- MySQL Connector

### Frontend
- React
- Vite
- Tailwind CSS
- shadcn/ui

Install frontend dependencies using:

```
npm install
```

---

# 📝 Assumptions Made

- Equipment types are dynamically stored in database.
- Business rules are enforced in backend.
- No inline styles were used.
- Add and Edit reuse same form component.
- RESTful API design followed.

---

# 🌍 API Endpoints

| Method | Endpoint |
|--------|----------|
| GET | /api/equipment |
| POST | /api/equipment |
| PUT | /api/equipment/{id} |
| DELETE | /api/equipment/{id} |

---

# 👨‍💻 Author

Likhith Patel
