# Manufacturing ERP - Production & Inventory Management System

> 🚧 **Status:** Work in Progress — Actively under development.

A full-stack Enterprise Resource Planning (ERP) web application designed to streamline manufacturing floor operations, track raw materials, monitor machine status, and manage production orders in real time. Built by applying real-world production line optimization experience to modern full-stack software engineering.

---

## 🛠 Tech Stack

* **Backend:** Java, Spring Boot, Spring Data JPA (Hibernate), Spring Security (JWT)
* **Frontend:** Angular, HTML5, CSS3, JavaScript
* **Database:** MySQL
* **Tools:** Maven, Git, GitHub, Postman

---

## ✨ Key Features

* **Inventory & Raw Material Tracking:** Monitor stock levels, reorder thresholds, and material consumption.
* **Production Order Management:** Create, schedule, and track production batches across the shop floor.
* **Machine & Line Monitoring:** Log machine availability, downtime, and production output metrics.
* **Role-Based Access Control:** Secure endpoints using Spring Security and JWT authentication for operators, supervisors, and admins.

---

## 📈 Development Progress (Daily Tracker)

- [x] Repository & Spring Boot project initialization
- [ ] MySQL database schema & profile-based configuration (`dev` / `prod`)
- [ ] Core Entity models & JPA Repositories (Products, Raw Materials, Machines, Orders)
- [ ] Service layer business logic & RESTful API controllers
- [ ] Spring Security & JWT Authentication setup
- [ ] Angular frontend integration
- [ ] API documentation & final testing

---

## ⚙️ Local Setup & Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   ```
2. **Configure MySQL Database:**
   * Create a database named `manufacturing_erp` in MySQL.
   * Update your database credentials in `src/main/resources/application.properties`.
3. **Run the Application:**
   ```bash
   mvn spring-boot:run
   ```

---

## 👨‍💻 Author

**Sambasivam Yuvaraj**  
Java Full-Stack Developer | [GitHub Profile](https://github.com)
