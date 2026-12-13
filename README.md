# Manufacturing ERP - Production & Inventory Management System

🚧 **Status: Work in Progress.** Actively under development.

A backend ERP application for tyre retreading shop-floor operations: master data, bill of materials, production orders and stage-wise production tracking. Built by applying ~5 years of real production-line experience to Java full-stack development.

## 🛠 Tech Stack

**Currently used**
- Java, Spring Boot 4, Spring Data JPA (Hibernate)
- MySQL
- Lombok, Bean Validation
- Maven, Git, GitHub, Postman

**Planned**
- Spring Security (JWT)
- Angular

## ✨ Features

**Done**
- Product, Machine and Raw Material master data (CRUD)
- Machine filter by status: `ACTIVE` / `IDLE` / `MAINTENANCE` / `BREAKDOWN`
- Low-stock alert (stock below reorder level)
- Bill of Materials per product, with material requirement and stock sufficiency check
- Production orders with auto-calculated target completion date (2 days before delivery) and delivery date bucket
- Input validation and global exception handling (400 / 404 / 409)
- Stage-wise tracking: Mixing → Extrusion → Curing Press → Inspection → Sanding → Packing
  - Quantity rule: good + repair + scrap = input
  - A stage cannot process more than what is available to it

**Planned**
- Inventory management: stock in / stock out transactions, material consumption against production orders, finished goods stock
- Press tray loading rules by tyre size
- Role-based access control with JWT
- Multi-tenant (SaaS) support
- Angular frontend

## 🔌 API Endpoints

**Master data**

| Resource | Endpoint |
|---|---|
| Products | `/api/products` |
| Machines | `/api/machines`, `/api/machines?status=ACTIVE` |
| Raw Materials | `/api/raw-materials` |
| Low stock | `GET /api/raw-materials/low-stock` |

Products, Machines and Raw Materials support `POST`, `GET`, `GET /{id}`, `PUT /{id}` and `DELETE /{id}`.

**Bill of Materials**

| Method | Endpoint |
|---|---|
| POST | `/api/bom` |
| GET | `/api/bom/product/{productId}` |
| GET | `/api/bom/product/{productId}/requirement?quantity=50` |
| PUT | `/api/bom/{id}?quantityPerTyre=15` |
| DELETE | `/api/bom/{id}` |

**Production Orders**

| Method | Endpoint |
|---|---|
| POST | `/api/production-orders` |
| GET | `/api/production-orders`, `/api/production-orders/{id}` |
| DELETE | `/api/production-orders/{id}` |

**Stage Logs**

| Method | Endpoint |
|---|---|
| POST | `/api/stage-logs` |
| GET | `/api/stage-logs/order/{orderId}` |

## 📈 Development Progress

- [x] Project setup with MySQL and profile-based configuration (local)
- [x] Products, Machines, Raw Materials
- [x] Validation and global exception handling
- [x] Bill of Materials
- [x] Production orders
- [x] Stage-wise production tracking
- [ ] Inventory management
- [ ] Spring Security and JWT
- [ ] Angular frontend
- [ ] API documentation and tests

## ⚙️ Local Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/Sivvyuvaraj/manufacturing-erp.git
   ```
2. Create the database in MySQL:
   ```sql
   CREATE DATABASE manufacturing_erp;
   ```
3. Add your DB password: create `src/main/resources/application-local.properties` (this file is git-ignored):
   ```properties
   spring.datasource.password=your_password
   ```
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

Tables are created automatically on first run. The API runs on `http://localhost:8080`.

## 👨‍💻 Author

**Sambasivam Yuvaraj**
Aspiring Java Full-Stack Developer, Coimbatore
[GitHub](https://github.com/Sivvyuvaraj) | [LinkedIn](https://www.linkedin.com/in/sambasivam-springboot)
