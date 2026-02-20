
# HealthCareHub 🏥

A Spring Boot-based healthcare management system that demonstrates entity relationships, REST APIs, and database integration.

---

## 🚀 Features
- Patient management
- Prescription management
- Entity mapping (One-to-Many)
- REST APIs using Spring Boot
- MySQL database integration

---

## 🛠 Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- IntelliJ IDEA

---

## 📂 Project Structure
```
src/main/java/
 └── com.healthcarehub
     ├── controller
     ├── service
     ├── repository
     ├── entity
     └── HealthCareHubApplication.java
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone Repository
```bash
git clone https://github.com/your-username/HealthCareHub.git
```

### 2️⃣ Open in IntelliJ
- File → Open → Select project folder

### 3️⃣ Configure Database
Update `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/healthcare
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
```

### 4️⃣ Run Application
Run:
```
HealthCareHubApplication.java
```

---

## 📡 Sample API

### Get Prescriptions by Patient
```
GET /prescriptions/patient/{patientId}
```

---

## 🧪 Sample SQL
```sql
INSERT INTO patient (id, name) VALUES (1, 'Smitha');

INSERT INTO prescription (id, medicine_name, dosage, patient_id)
VALUES (1, 'Paracetamol', '500mg', 1);
```

---

## 📌 Future Improvements
- Authentication & Authorization
- Swagger API docs
- UI integration
- Docker support

---

## 👩‍💻 Author
**Smitha HH**

---

## ⭐ Support
If you like this project, give it a ⭐ on GitHub!
