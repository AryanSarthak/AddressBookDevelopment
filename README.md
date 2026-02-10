# 📘 Address Book Management System

A **Spring Boot REST API** project for managing address book records.
This project supports creating, updating, retrieving, and deleting address entries with proper **exception handling**, **DTO usage**, and **layered architecture**.

---

## 🚀 Features

* ✅ Create Address Book Entry
* ✅ Update Address Book Entry
* ✅ Get All Address Book Entries
* ✅ Get Address Entry By ID
* ✅ Delete Address Entry
* ✅ Global Exception Handling
* ✅ Validation using Jakarta Validation
* ✅ Clean Layered Architecture (Controller → Service → Repository)
* ✅ DTO-based Request & Response Handling

---

## 🛠️ Tech Stack

* **Java 17+**
* **Spring Boot**
* **Spring Data JPA**
* **Hibernate**
* **MySQL** (or any relational DB)
* **Lombok**
* **Maven**
* **REST APIs**

---

## ⚙️ Setup & Installation

### 1️⃣ Clone Repository

```bash
git clone https://github.com/your-username/your-repo-name.git
cd your-repo-name
```

---

### 2️⃣ Configure Database

Update `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/addressbook_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 3️⃣ Build Project

```bash
mvn clean install
```

---

### 4️⃣ Run Project

```bash
mvn spring-boot:run
```

---

## 📡 API Endpoints

| Method | Endpoint              | Description      |
| ------ | --------------------- | ---------------- |
| POST   | /api/addressbook      | Create new entry |
| GET    | /api/addressbook      | Get all entries  |
| GET    | /api/addressbook/{id} | Get entry by ID  |
| PUT    | /api/addressbook/{id} | Update entry     |
| DELETE | /api/addressbook/{id} | Delete entry     |

---

## ❗ Exception Handling

Handled using:

* `AddressBookNotFoundException`
* `GlobalExceptionHandler`
* `ErrorResponse DTO`

Provides structured error responses:

```json
{
  "message": "Address not found",
  "status": 404,
  "timestamp": "2026-02-10T10:30:00"
}
```

---

## 🧪 Validation

Uses **Jakarta Validation**

Example:

```java
@NotBlank
private String name;
```

---

## 📌 Future Improvements

* 🔐 Spring Security / JWT Authentication
* 📄 Pagination & Sorting
* 📊 Swagger API Documentation
* 🧪 Unit Testing (JUnit + Mockito)
* ☁️ Docker Deployment

---

## 👨‍💻 Author

**Aryan Sarthak**

---

## ⭐ Contributing

Pull requests are welcome. For major changes, please open an issue first to discuss.

---

## 📜 License

This project is licensed under the MIT License.
