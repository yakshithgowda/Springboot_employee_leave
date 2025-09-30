# Spring Boot Employee Leave Management API

This project is a **Spring Boot REST API** for managing employees and their leave requests.  
It uses an **H2 in-memory database** and can be tested using **Postman**.

---

## **Tech Stack**
- **Java 8+**
- **Spring Boot**
- **Maven**
- **H2 Database**
- **Postman** for API testing

---

## **Setup & Run**

### 1. Prerequisites
Make sure the following are installed:
- [Java JDK 8+](https://adoptium.net/)
- [Maven](https://maven.apache.org/download.cgi)
- [Git](https://git-scm.com/downloads)
- [VS Code](https://code.visualstudio.com/)
- [Postman](https://www.postman.com/downloads/)

Verify installation:
```bash
java -version
mvn -version
git --version
```

---

### 2. Clone Repository
```bash
git clone https://github.com/YOUR_USERNAME/springboot_employee_project.git
cd springboot_employee_project
```

---

### 3. Run the Project
```bash
mvn spring-boot:run
```
- Server runs at `http://localhost:8080`.

---

### 4. Access H2 Database Console
- Open: `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:testdb`  
- **Username:** `sa`  
- **Password:** *(leave empty)*

---

## **API Endpoints**

### **Employee APIs**

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST   | `/api/employees` | Add new employee |
| GET    | `/api/employees` | Get all employees |
| GET    | `/api/employees/{id}` | Get employee by ID |
| DELETE | `/api/employees/{id}` | Delete employee by ID |

**POST Example Body:**
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "department": "HR"
}
```

---

### **Leave Request APIs**

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST   | `/api/leaves?employeeId={id}` | Create leave request |
| GET    | `/api/leaves` | Get all leave requests |
| GET    | `/api/employees/{id}/leaves` | Get leaves for an employee |
| PUT    | `/api/leave/{id}/status?status=APPROVED` | Approve leave |
| PUT    | `/api/leave/{id}/status?status=REJECTED` | Reject leave |

**POST Example Body:**
```json
{
  "startDate": "2025-10-01",
  "endDate": "2025-10-05",
  "reason": "Vacation"
}
```

---

## **Testing in Postman**

1. Open **Postman**.  
2. Create a **Collection** (e.g., `Employee Leave API`).  
3. Add requests according to the endpoints above.  
4. Set `Content-Type: application/json` in Headers for POST/PUT.  
5. Click **Send** to test APIs.

**Example Response (GET Employee by ID):**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "department": "HR"
}
```

---

## **Notes**

- Default leave request status = `PENDING`.  
- All requests/responses use **JSON**.  
- H2 is in-memory; data is lost when the server stops.  

---

## **Next Steps**

- Switch to MySQL/PostgreSQL for persistence.  
- Add validation and proper error handling.  
- Implement authentication with Spring Security and JWT.
