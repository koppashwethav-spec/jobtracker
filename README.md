# Job Application Tracker 🚀

A simple full-stack application to track your job applications.

## 📸 Screenshot

![Job Tracker](screenshots/job-tracker.png)

*Dashboard showing job applications with company, role, status, and application date.*

## Description

Full stack Job Application Tracker built using Java Spring Boot and MySQL. Keep track of all your job applications in one place.

## Tech Stack

**Backend:**
- Java
- Spring Boot
- Spring Data JPA
- MySQL

**Frontend:**
- HTML
- CSS
- JavaScript

## Features

- ✅ Add job applications
- ✅ View all jobs
- ✅ Update application status
- ✅ Delete applications
- ✅ Store data in MySQL database

## API Endpoints

| Method | Endpoint | Purpose |
|--------|----------|---------|
| GET | `/jobs` | Get all applications |
| POST | `/jobs` | Add new application |
| PUT | `/jobs/{id}` | Update application |
| DELETE | `/jobs/{id}` | Delete application |

## Setup & Run

### Prerequisites
- Java 8+
- MySQL 5.7+
- Maven 3.6+

### Backend Setup

1. Clone the repository:
```bash
git clone https://github.com/koppashwethav-spec/jobtracker.git
cd jobtracker
```

2. Create MySQL database:
```bash
CREATE DATABASE jobtracker;
```

3. Run the application:
```bash
mvn spring-boot:run
```

Backend runs on `http://localhost:8080`

### Frontend

Open `frontend/index.html` in your browser.

## Project Structure

```
jobtracker/
├── backend/
│   ├── src/main/java/com/jobtracker/
│   │   ├── controller/
│   │   ├── entity/
│   │   ├── repository/
│   │   └── service/
│   └── pom.xml
├── frontend/
│   ├── index.html
│   ├── style.css
│   └── script.js
├── screenshots/
│   └── job-tracker.png
└── README.md
```

## Usage

1. **Add Job** - Enter company name, role, and status, then click "Add Job"
2. **View Jobs** - See all applications in the table
3. **Update** - Modify job status as you progress
4. **Delete** - Remove jobs you no longer need to track

---

**Track your job search journey with ease! 🎯**
