# 📚 Library Management System

A full-stack Spring Boot application for running a library. Admins manage categories, books and records; users browse the catalog, issue and return books, and track fines. It includes a Thymeleaf UI and a documented REST API.

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-6DB33F?logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)
![License](https://img.shields.io/badge/License-Use%20Only%2C%20No%20Modifications-red)

---

## 📑 Table of Contents

- [Tech Stack](#-tech-stack)
- [Features](#-features)
- [ER Diagram](#-er-diagram)
- [Project Structure](#-project-structure)
- [How to Run Locally](#-how-to-run-locally)
- [Default Admin Setup](#-default-admin-setup)
- [API Endpoints](#-api-endpoints)
- [Screenshots](#-screenshots)
- [Author](#-author)

## 🛠 Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 4.2.1 |
| Security | Spring Security (form login, BCrypt, roles) |
| Persistence | Spring Data JPA (Hibernate), MySQL 8 |
| Frontend | Thymeleaf, Bootstrap 5 |
| External API | Google Books API via Spring `RestClient` |
| API docs | Swagger UI / OpenAPI 3 (springdoc) |
| Monitoring and AOP | Spring Boot Actuator, Spring AOP |
| Utilities | ModelMapper, Lombok |
| Build | Maven |

## ✨ Features

### 🔐 Authentication and Security
- Custom login and registration pages
- BCrypt password encoding
- Role-based access for `ADMIN` and `USER`
- Profile editing (name, email, optional password change)

### 🧑‍💼 Admin
- Dashboard
- Category CRUD with duplicate name validation
- Book CRUD with ISBN validation and total/available copy tracking
- Cover image upload (`MultipartFile`), stored in `/uploads/covers/`
- Search by title or author
- Google Books lookup by ISBN (title, author, cover), with free-text search fallback and API key support
- View all users and issue records

### 👤 User
- Dashboard and searchable book catalog
- **Issue a book:** available copies decrease, due date is 14 days ahead, duplicate active issues are blocked
- **Return a book:** available copies increase, late fine is ₹5 per day
- "My Issues" page with status and fine

### ⚙️ Backend
- Layered architecture: Controller → Service → Repository → Entity
- Separate request/response DTOs mapped with ModelMapper
- Bean Validation (`@NotBlank`, `@Email`, `@Min`, `@Pattern`)
- Custom exceptions, global handling and error pages (400, 404, 409, 500)
- `@Transactional` issue and return operations
- JPA Auditing (`@CreatedDate`, `@LastModifiedDate`) through `BaseEntity`
- `OneToMany` / `ManyToOne` mappings with cascade, orphan removal and lazy fetch

### 🎯 AOP (Aspect-Oriented Programming)
- `LoggingAspect` logs entry/exit of all service methods automatically
- Separates cross-cutting logging concern from business logic

### 🔌 API
- REST controllers for categories, books, users and issues
- JSON error responses from a dedicated `RestExceptionHandler`
- Interactive documentation with Swagger UI

### 📈 Monitoring
- Actuator `health`, `info` and `metrics` endpoints

## 🗂 ER Diagram

```mermaid
erDiagram
    USER ||--o{ ISSUE_RECORD : has
    BOOK ||--o{ ISSUE_RECORD : "appears in"
    CATEGORY ||--o{ BOOK : contains

    USER {
        Long id PK
        String name
        String email UK
        String password
        String role
    }
    CATEGORY {
        Long id PK
        String name UK
        String description
    }
    BOOK {
        Long id PK
        String title
        String author
        String isbn UK
        int totalCopies
        int availableCopies
        String coverImage
        Long category_id FK
    }
    ISSUE_RECORD {
        Long id PK
        Long user_id FK
        Long book_id FK
        LocalDate issueDate
        LocalDate dueDate
        LocalDate returnDate
        String status
        BigDecimal fine
    }
```

> Audit fields inherited from `BaseEntity` are omitted for readability.

## 📁 Project Structure

```text
library-management-system/
├── docs/screenshots/
├── Library_managment/               # Spring Boot project
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/<base/package>/
│   │   │   │   ├── aspect/          # LoggingAspect
│   │   │   │   ├── config/          # Security, auditing, beans
│   │   │   │   ├── controller/      # MVC and REST controllers
│   │   │   │   ├── dto/             # Request and response DTOs
│   │   │   │   ├── entity/          # BaseEntity and JPA entities
│   │   │   │   ├── exception/       # Custom exceptions and handlers
│   │   │   │   ├── repository/      # Spring Data repositories
│   │   │   │   └── service/         # Business logic
│   │   │   └── resources/
│   │   │       ├── templates/       # Thymeleaf views and fragments
│   │   │       └── application.yml
│   │   └── test/
│   └── pom.xml
└── README.md
```

## 🚀 How to Run Locally

### Prerequisites
JDK 17 or later, Maven 3.9+, MySQL 8 and Git.

### 1. Clone the repository

```bash
git clone https://github.com/pushpaksinghh/library-management-system.git
cd library-management-system/Library_managment
```

### 2. Create the database

```sql
CREATE DATABASE library_db;
```

### 3. Configure `src/main/resources/application.yml`

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/library_db
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
  jpa:
    hibernate:
      ddl-auto: update
  servlet:
    multipart:
      max-file-size: 5MB
      max-request-size: 5MB

google:
  books:
    api-key: ${GOOGLE_BOOKS_API_KEY:}

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
```

### 4. Set environment variables

```bash
# macOS / Linux
export DB_USERNAME=<db-user>
export DB_PASSWORD=<db-password>
export GOOGLE_BOOKS_API_KEY=<api-key>   # optional
```

```powershell
# Windows PowerShell
$env:DB_USERNAME="<db-user>"
$env:DB_PASSWORD="<db-password>"
$env:GOOGLE_BOOKS_API_KEY="<api-key>"   # optional
```

### 5. Run

```bash
mvn spring-boot:run
```

### 🌐 Application URLs

| Page | Access | URL |
|---|---|---|
| Login | Public | http://localhost:8080/login |
| Register | Public | http://localhost:8080/register |
| Admin Dashboard | Admin | http://localhost:8080/admin/dashboard |
| Books | Admin | http://localhost:8080/admin/books |
| Add Book (Google Books fetch) | Admin | http://localhost:8080/admin/books/new |
| Categories | Admin | http://localhost:8080/admin/categories |
| Users | Admin | http://localhost:8080/admin/users |
| Issues | Admin | http://localhost:8080/admin/issues |
| User Dashboard | User | http://localhost:8080/user/dashboard |
| Book Catalog | User | http://localhost:8080/user/books |
| My Issues | User | http://localhost:8080/user/issues |
| Profile | User | http://localhost:8080/user/profile |

### 🧪 Developer Tools

| Tool | URL |
|---|---|
| Swagger UI | http://localhost:8080/swagger-ui/index.html (or `/swagger-ui.html`) |
| Actuator Health | http://localhost:8080/actuator/health |

## 🔑 Default Admin Setup

No admin credentials ship with the project.

1. Register at http://localhost:8080/register
2. Promote the account in MySQL:

```sql
USE library_db;
UPDATE users SET role = 'ADMIN' WHERE email = 'you@example.com';
```

3. Log out and log in again.

## 📡 API Endpoints

| Method | URL | Description |
|---|---|---|
| `GET` | `/api/categories` | List categories |
| `GET` | `/api/categories/{id}` | Get a category |
| `POST` | `/api/categories` | Create a category |
| `PUT` | `/api/categories/{id}` | Update a category |
| `DELETE` | `/api/categories/{id}` | Delete a category |
| `GET` | `/api/books` | List or search books |
| `GET` | `/api/books/{id}` | Get a book |
| `POST` | `/api/books` | Add a book |
| `PUT` | `/api/books/{id}` | Update a book |
| `DELETE` | `/api/books/{id}` | Delete a book |
| `GET` | `/api/users` | List users |
| `GET` | `/api/users/{id}` | Get a user |
| `PUT` | `/api/users/{id}` | Update a user |
| `DELETE` | `/api/users/{id}` | Delete a user |
| `GET` | `/api/issues` | List issue records |
| `POST` | `/api/issues` | Issue a book |
| `PUT` | `/api/issues/{id}/return` | Return a book |

## 📸 Screenshots

| Login | Admin Dashboard |
|---|---|
| ![Login](docs/screenshots/login.png) | ![Admin dashboard](docs/screenshots/admin-dashboard.png) |

| Books | Google Books Fetch |
|---|---|
| ![Books](docs/screenshots/admin-books.png) | ![Google Books fetch](docs/screenshots/admin-add-book.png) |

| User Catalog |
|---|
| ![User catalog](docs/screenshots/user-catalog.png) |

| Categories | Users |
|---|---|
| ![Categories](docs/screenshots/admin-categories.png) | ![Users](docs/screenshots/admin-users.png) |

| User Dashboard | My Issues |
|---|---|
| ![User Dashboard](docs/screenshots/user-dashboard.png) | ![My Issues](docs/screenshots/user-issues.png) |

| Edit Profile |
|---|
| ![Edit Profile](docs/screenshots/user-profile.png) |

## 👨‍💻 Author

**Pushpak Singh**
B.Tech CSE student

- GitHub: [@pushpaksinghh](https://github.com/pushpaksinghh)
- LinkedIn: [your-profile](https://linkedin.com/in/your-profile)

## 📄 License

You may run this project unmodified for personal and educational use. Modification and redistribution need written permission. See [LICENSE](LICENSE).

---

⭐ If you found this project useful, consider giving it a star.
