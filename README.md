# Student Management REST API

My first REST API project, built using Java and Spring Boot. This project allows users to manage student records through RESTful API endpoints with MySQL database integration.

## 🚀 Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman

## ✨ Features

- Create a new student
- Retrieve all students
- Retrieve a student by ID
- Update student details
- Delete a student
- Store student records permanently in MySQL
- Basic business validation (students must be at least 18 years old)

## 🏗️ Project Structure

```text
student_management
│
├── controller
│   └── StudentController.java
│
├── service
│   └── StudentService.java
│
├── repository
│   └── StudentRepository.java
│
├── entity
│   └── Student.java
│
└── StudentManagementApplication.java
```

## 🗄️ Database Configuration

This project uses MySQL with Spring Data JPA and Hibernate.

Create a database in MySQL:

```sql
CREATE DATABASE student_management;
```

Configure your `src/main/resources/application.properties` file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_management
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.

Hibernate automatically creates and updates the database table based on the entity mapping.

## 🔗 API Endpoints

Base URL: `http://localhost:9090`

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get a student by ID |
| POST | `/students` | Add a new student |
| PUT | `/students/{id}` | Update student details |
| DELETE | `/students/{id}` | Delete a student |

### Example: Add a Student

**POST** `/students`

Request Body:

```json
{
  "name": "Jithu",
  "email": "jithu@example.com",
  "course": "BCA",
  "age": 19
}
```

## ▶️ How to Run

1. Clone this repository:

   ```bash
   git clone https://github.com/jithu15151-ship-it/student-management.git
   ```

2. Open the project in IntelliJ IDEA or another Java IDE.

3. Create the MySQL database named `student_management`.

4. Configure your MySQL username and password in `application.properties`.

5. Run `StudentManagementApplication.java`.

6. Test the API endpoints using Postman.

The application runs at:

```text
http://localhost:9090
```

## 📚 What I Learned

- Building REST APIs using Spring Boot.
- Understanding Controller, Service, and Repository layers.
- Implementing CRUD operations.
- Connecting a Spring Boot application to MySQL.
- Understanding ORM, JPA, and Hibernate.
- Using Spring Data JPA and JpaRepository.
- Mapping Java entities to database tables.
- Testing REST API endpoints using Postman.

## 🔮 Future Improvements

- Implement request validation.
- Add global exception handling.
- Implement DTOs.
- Add Spring Security and JWT authentication.
- Write unit and integration tests.

## 👨‍💻 Author

**Jithendra B.L.**

BCA Student | Aspiring Java Backend Developer

---

⭐ This is one of my learning projects as I continue my journey towards becoming a Java Backend Developer.
