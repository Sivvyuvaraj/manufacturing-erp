# Manufacturing ERP - Production & Inventory Management System

🚧 **Status: Work in Progress.** Actively under development.

A backend ERP application for tyre retreading shop-floor operations: master data, bill of materials, production orders and stage-wise production tracking with machine-level traceability. Built by applying ~5 years of real production-line experience to Java full-stack development.

## 🛠 Tech Stack

**Currently used**
- Java 25, Spring Boot 4, Spring Data JPA (Hibernate)
- MySQL
- Lombok, Bean Validation
- Maven, Git, GitHub, Postman

**Planned**
- Spring Security (JWT)
- Spring AI (shift report summary, scrap analysis)
- Angular

## ✨ Features

**Done**
- Product, Machine and Raw Material master data (CRUD)
- Machines have a fixed type (`MachineType` enum) matching the production stage they run, and a status: `ACTIVE` / `IDLE` / `MAINTENANCE` / `BREAKDOWN`
- Low-stock alert (stock below reorder level)
- Bill of Materials per product, with material requirement and stock sufficiency check
- Production orders with auto-calculated target completion date (2 days before delivery) and delivery date bucket
- **Automatic order status:** `CREATED` → `IN_PRODUCTION` (first stage log) → `COMPLETED` (packed good quantity reaches order quantity)
- Stage-wise tracking: Mixing → Extrusion → Curing Press → Inspection → Sanding → Packing
  - Quantity rule: good + repair + scrap = input
  - A stage cannot process more than what is available to it (good output of the previous stage)
  - Scrap can be replaced: scrapped pieces become available again at Mixing
  - Repair result tracking: pieces sent for repair are later recorded as repaired good or repaired scrap
  - Every stage log must name the machine used, for traceability. The machine type must match the stage, and machines under `MAINTENANCE` or `BREAKDOWN` are rejected
- **Order summary** endpoint: stage-wise input / good / scrap / in-repair, packed good quantity and pending quantity
- Input validation and global exception handling (400 / 404 / 409)

**Planned**
- Defect tracking with reasons (blow, porosity, under-cure, etc.) for scrap and repair pieces
- Shift and operator on stage logs, daily shift report
- Inventory management: stock in / stock out transactions, material consumption against production orders, finished goods stock
- Press tray loading rules by tyre size
- Order filters, delay alerts and dashboard
- Role-based access control with JWT
- Spring AI: shift report summary and scrap analysis
- Multi-tenant (SaaS) support
- Angular frontend

## 🏭 Production Flow

Every stage log is recorded against a machine of the matching type.

| Stage | Machine type |
|---|---|
| Mixing | `MIXING` |
| Extrusion | `EXTRUSION` |
| Curing Press | `CURING_PRESS` |
| Inspection | `INSPECTION` |
| Sanding | `SANDING` |
| Packing | `PACKING` |

Rules enforced by the API:
- `good + repair + scrap = input` for every log
- Input of a stage cannot exceed the good output of the previous stage (Mixing can take the order quantity plus scrapped pieces for replacement)
- Repair result can be added only once per log, and `repairedGood + repairedScrap` must equal the repair quantity
- Order becomes `COMPLETED` automatically when packed good quantity reaches the order quantity

## 🔌 API Endpoints

**Master data**

| Resource | Endpoint |
|---|---|
| Products | `/api/products` |
| Machines | `/api/machines`, `/api/machines?status=ACTIVE` |
| Raw Materials | `/api/raw-materials` |
| Low stock | `GET /api/raw-materials/low-stock` |

Products, Machines and Raw Materials support `POST`, `GET`, `GET /{id}`, `PUT /{id}` and `DELETE /{id}`.

Example machine request:
```json
{
  "machineCode": "M002",
  "name": "Mixer 2",
  "type": "MIXING",
  "location": "Shop floor 1",
  "capacityPerHour": 100,
  "status": "ACTIVE"
}
```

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
| GET | `/api/production-orders/{id}/summary` |
| DELETE | `/api/production-orders/{id}` |

**Stage Logs**

| Method | Endpoint |
|---|---|
| POST | `/api/stage-logs` |
| GET | `/api/stage-logs/order/{orderId}` |
| PUT | `/api/stage-logs/{id}/repair-result` |

Example stage log request:
```json
{
  "orderId": 1,
  "machineId": 2,
  "stage": "MIXING",
  "inputQuantity": 50,
  "goodQuantity": 48,
  "repairQuantity": 0,
  "scrapQuantity": 2
}
```

Example repair result request:
```json
{
  "repairedGood": 1,
  "repairedScrap": 0
}
```

## 📈 Development Progress

- [x] Project setup with MySQL and profile-based configuration (local)
- [x] Products, Machines, Raw Materials
- [x] Validation and global exception handling
- [x] Bill of Materials
- [x] Production orders
- [x] Stage-wise production tracking
- [x] Machine traceability and automatic order status
- [x] Order summary
- [ ] Defect tracking
- [ ] Shift report
- [ ] Inventory management
- [ ] Spring Security and JWT
- [ ] Spring AI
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
