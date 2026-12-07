# Manufacturing ERP - Production & Inventory Management System

> 🚧 **Status:** Work in Progress. Actively under development.

A backend ERP application for manufacturing floor operations: managing products, raw material stock, and machines. Built by applying ~5 years of real production-line experience to Java full-stack development.

---

## 🛠 Tech Stack

**Currently used**
* Java, Spring Boot 4, Spring Data JPA (Hibernate)
* MySQL
* Lombok, Bean Validation
* Maven, Git, GitHub, Postman

**Planned**
* Spring Security (JWT)
* Angular

---

## ✨ Features

**Done**
* Product master data (CRUD)
* Machine master data (CRUD, filter by status: ACTIVE / IDLE / MAINTENANCE / BREAKDOWN)
* Raw material master data (CRUD)
* Low-stock alert endpoint (stock below reorder level)
* Input validation and global exception handling (400 / 404 / 409)

**Planned**
* Production order management
* Role-based access control with JWT
* Angular frontend

---

## 🔌 API Endpoints

| Resource | Endpoint |
|---|---|
| Products | `/api/products` |
| Machines | `/api/machines`, `/api/machines?status=ACTIVE` |
| Raw Materials | `/api/raw-materials` |
| Low stock | `/api/raw-materials/low-stock` |

Each resource supports `POST`, `GET`, `GET /{id}`, `PUT /{id}` and `DELETE /{id}`.

---

## 📈 Development Progress

- [x] Project setup with MySQL and profile-based configuration (`local`)
- [x] Entities, repositories, services and controllers: Products, Machines, Raw Materials
- [x] Validation and global exception handling
- [ ] Production orders
- [ ] Spring Security and JWT
- [ ] Angular frontend
- [ ] API documentation and tests

---

## ⚙️ Local Setup

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Sivvyuvaraj/manufacturing-erp.git
   ```
2. **Create the database** in MySQL:
   ```sql
   CREATE DATABASE manufacturing_erp;
   ```
3. **Add your DB password:** create `src/main/resources/application-local.properties` (this file is git-ignored):
   ```properties
   spring.datasource.password=your_password
   ```
4. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```
   Tables are created automatically on first run. The API runs on `http://localhost:8080`.

---

## 👨‍💻 Author

**Sambasivam Yuvaraj**
Aspiring Java Full-Stack Developer, Coimbatore
[GitHub](https://github.com/Sivvyuvaraj) | [LinkedIn](https://www.linkedin.com/in/sambasivam-springboot)