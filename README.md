# 🏭 Manufacturing ERP

**Production & Inventory Management System for tyre retreading shop-floor operations**

**Tech:** Java 25 · Spring Boot 4 · MySQL · Maven  |  **Status:** Work in Progress

---

## 📖 About

A backend ERP application for tyre retreading shop-floor operations. It covers master data, bills of materials, production orders, and machine-tracked, stage-wise production.

This project applies over four years of production-line experience to Java development.

> 🚧 **Status: Work in Progress.** Actively under development.

## 📑 Table of Contents

- [Tech Stack](#-tech-stack)
- [Features](#-features)
- [Production Flow](#-production-flow)
- [API Endpoints](#-api-endpoints)
- [Development Progress](#-development-progress)
- [Local Setup](#️-local-setup)
- [Author](#-author)

## 🛠 Tech Stack

| Currently used | Planned |
| --- | --- |
| Java 25 | Spring Security with JWT |
| Spring Boot 4 | Spring AI (shift-report summaries, scrap analysis) |
| Spring Data JPA and Hibernate | Angular |
| MySQL | |
| Lombok | |
| Bean Validation | |
| Maven | |
| Git and GitHub | |
| Postman | |
| JUnit and Mockito | |

## ✨ Features

### ✅ Done

**Master data**
- Product, Machine, and Raw Material master data with CRUD operations
- Machine types represented by a `MachineType` enum, matched to production stages
- Machine status tracking: `ACTIVE`, `IDLE`, `MAINTENANCE`, and `BREAKDOWN`
- Low-stock alert when material stock falls below its reorder level
- Bill of Materials (BOM) per product, including material requirements and stock-sufficiency checks

**Production orders**
- Production orders with an automatically calculated target completion date (two days before the delivery date) and a delivery-date bucket
- Automatic order status updates:
  - `CREATED` → `IN_PRODUCTION` when the first stage log is recorded
  - `IN_PRODUCTION` → `COMPLETED` when packed good quantity reaches the order quantity
- Order summary endpoint with stage-wise input, good, scrap, in-repair, packed-good, and pending quantities

**Stage-wise production tracking**
- Stages: Mixing → Extrusion → Curing Press → Inspection → Sanding → Packing
- Quantity validation: good + repair + scrap must equal input
- Stage input is limited to the available good output from the previous stage
- Scrapped pieces can be returned to Mixing for replacement
- Repair results can be recorded as repaired good or repaired scrap
- Each stage log records the machine used, and its type must match the stage
- Machines in `MAINTENANCE` or `BREAKDOWN` status cannot be used for stage logs

**Quality of the API**
- Request validation and global exception handling with consistent `400`, `404`, and `409` responses

**Shift and defect tracking**
- Shift (`A`, `B`, `C`) and operator name on every stage log
- Defect records for scrap and repair pieces, validated against the stage
- Recorded defect quantity cannot exceed the scrap or repair quantity of the stage log
- Shift report with stage, machine, and operator totals, scrap percentage, and top 5 defects

**Inventory and order control**
- Raw material stock-in with a transaction history, returned as compact response DTOs
- Automatic BOM-based material consumption when a Mixing log is recorded
- Insufficient stock rolls back the whole stage log
- Production orders can be cancelled (completed orders cannot)

**Testing**
- Unit tests for material consumption: insufficient stock is blocked, sufficient stock is deducted
- Unit tests confirming stock is consumed only at the Mixing stage

### 🗓 Planned

- Finished-goods stock tracking
- Press tray loading rules by tyre size
- Order filters, delay alerts, and dashboard
- Role-based access control with JWT
- Spring AI support for shift-report summaries and scrap analysis
- Multi-tenant SaaS support
- Angular frontend

## 🏭 Production Flow

**Mixing → Extrusion → Curing Press → Inspection → Sanding → Packing**

Every stage log is recorded against a machine of the matching type.

| Stage | Machine type |
| --- | --- |
| Mixing | `MIXING` |
| Extrusion | `EXTRUSION` |
| Curing Press | `CURING_PRESS` |
| Inspection | `INSPECTION` |
| Sanding | `SANDING` |
| Packing | `PACKING` |

**Rules enforced by the API**

- `good + repair + scrap = input` for every stage log
- A stage's input cannot exceed the previous stage's good output
- Mixing can process the order quantity plus scrapped pieces returned for replacement
- A repair result can be added only once per stage log
- `repairedGood + repairedScrap` must equal the repair quantity
- An order becomes `COMPLETED` automatically when packed good quantity reaches the order quantity

## 🔌 API Endpoints

### Master data

| Resource | Endpoint |
| --- | --- |
| Products | `/api/products` |
| Machines | `/api/machines`, `/api/machines?status=ACTIVE` |
| Raw Materials | `/api/raw-materials` |
| Low stock | `GET /api/raw-materials/low-stock` |

Products, Machines, and Raw Materials support `POST`, `GET`, `GET /{id}`, `PUT /{id}`, and `DELETE /{id}`.

**Example machine request**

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


### Bill of Materials

| Method | Endpoint |
| --- | --- |
| `POST` | `/api/bom` |
| `GET` | `/api/bom/product/{productId}` |
| `GET` | `/api/bom/product/{productId}/requirement?quantity=50` |
| `PUT` | `/api/bom/{id}?quantityPerTyre=15` |
| `DELETE` | `/api/bom/{id}` |

### Production Orders

| Method | Endpoint |
| --- | --- |
| `POST` | `/api/production-orders` |
| `GET` | `/api/production-orders` |
| `GET` | `/api/production-orders/{id}` |
| `GET` | `/api/production-orders/{id}/summary` |
| `PUT` | `/api/production-orders/{id}/cancel` |
| `DELETE` | `/api/production-orders/{id}` |

### Stage Logs

| Method | Endpoint |
| --- | --- |
| `POST` | `/api/stage-logs` |
| `GET` | `/api/stage-logs/order/{orderId}` |
| `PUT` | `/api/stage-logs/{id}/repair-result` |

**Example stage-log request**

```json
{
  "orderId": 1,
  "machineId": 2,
  "stage": "MIXING",
  "shift": "A",
  "operatorName": "Siva",
  "inputQuantity": 50,
  "goodQuantity": 48,
  "repairQuantity": 0,
  "scrapQuantity": 2
}
```


**Example repair-result request**

```json
{
  "repairedGood": 1,
  "repairedScrap": 0
}
```


### Quality, Inventory, and Reports

| Method | Endpoint |
| --- | --- |
| `POST` | `/api/defects` |
| `GET` | `/api/stage-logs/{stageLogId}/defects` |
| `POST` | `/api/inventory/stock-in` |
| `GET` | `/api/inventory/transactions?materialId={id}` (optional filter) |
| `GET` | `/api/reports/shift?date=2026-12-23&shift=A` |
| `GET` | `/api/health` |

**Example stock-in request**

```json
{
  "rawMaterialId": 6,
  "quantity": 500,
  "remarks": "Opening stock"
}
```

## 📈 Development Progress

- [x] Project setup with MySQL and profile-based local configuration
- [x] Products, Machines, and Raw Materials
- [x] Validation and global exception handling
- [x] Bill of Materials
- [x] Production orders
- [x] Stage-wise production tracking
- [x] Machine traceability and automatic order status
- [x] Order summary
- [x] Defect tracking
- [x] Shift reports
- [x] Raw material inventory and consumption
- [ ] Finished-goods inventory
- [ ] Spring Security and JWT
- [ ] Spring AI
- [ ] Angular frontend
- [x] Unit tests for inventory consumption
- [ ] Wider test coverage and integration tests
- [ ] API documentation

## ⚙️ Local Setup

### Prerequisites

- Java 25
- MySQL
- Maven

### Steps

1. **Clone the repository**

   ```bash
   git clone https://github.com/Sivvyuvaraj/manufacturing-erp.git
   cd manufacturing-erp
   ```

2. **Create the database in MySQL**

   ```sql
   CREATE DATABASE manufacturing_erp;
   ```

3. **Add your local configuration**

   Create `src/main/resources/application-local.properties`. This file is Git-ignored, so database credentials stay out of the repository.

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/manufacturing_erp
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

4. **Run the application**

   ```bash
   mvn spring-boot:run
   ```

Tables are created automatically on first run. The API runs at `http://localhost:8080`.

## 👨‍💻 Author

**Sambasivam Yuvaraj**
Aspiring Java Developer · Coimbatore

[GitHub](https://github.com/Sivvyuvaraj) · [LinkedIn](https://linkedin.com/in/sambasivam-springboot)
