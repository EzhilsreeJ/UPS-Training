# Day 28 – Spring Boot One-to-Many Relationship & Swagger UI

## Overview

On Day 28, I developed a Spring Boot application demonstrating a **One-to-Many relationship** between Teacher and Student entities using Spring Data JPA and MySQL.

Implemented entity relationships, database connectivity, REST APIs, input validation, JSON recursion handling and Swagger UI integration for API documentation and testing.

## Technologies Used

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- MySQL 8.0
- Maven
- Jakarta Validation
- Postman
- Swagger UI
- Springdoc OpenAPI 3.0.0
- IntelliJ IDEA

## 1. Project Setup

Created a Spring Boot project named `OneToMany` using Spring Initializr.

**Dependencies:**
- Spring Web MVC
- Spring Data JPA
- MySQL Driver
- Validation
- Springdoc OpenAPI
- Spring Boot Test dependencies

## 2. Database Configuration

Created a MySQL database named `teacher_student_db`.

Configured `application.properties`:

```properties
spring.application.name=OneToMany

spring.datasource.url=jdbc:mysql://localhost:3306/teacher_student_db
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

**Configuration details:**

- `spring.application.name` – Defines the application name.
- `spring.datasource.url` – Configures the MySQL database connection.
- `spring.datasource.username` – Database username.
- `spring.datasource.password` – Database password.
- `spring.jpa.hibernate.ddl-auto=update` – Automatically updates database tables based on entity changes.
- `spring.jpa.show-sql=true` – Displays SQL queries in the console.
- `spring.jpa.properties.hibernate.format_sql=true` – Formats SQL queries for readability.

## 3. Entity Creation

Created two entity classes:

- `Teacher.java`
- `Student.java`

### Teacher Entity

**Fields:**
- `id`
- `name`
- `subject`
- `students`

**Annotations used:**

- `@Entity` – Marks the class as a JPA entity.
- `@Table(name = "St_Teacher")` – Specifies the database table name.
- `@Id` – Defines the primary key.
- `@GeneratedValue(strategy = GenerationType.IDENTITY)` – Automatically generates the primary key.
- `@OneToMany(mappedBy = "teacher")` – Establishes a One-to-Many relationship with Student.
- `@JsonIgnore` – Prevents recursive JSON serialization.

### Student Entity

**Fields:**
- `id`
- `email`
- `name`
- `password`
- `teacher`

**Annotations used:**

- `@Entity` – Marks the class as a JPA entity.
- `@Table(name = "St_Student")` – Specifies the database table name.
- `@Id` – Defines the primary key.
- `@GeneratedValue(strategy = GenerationType.IDENTITY)` – Automatically generates the primary key.
- `@ManyToOne` – Establishes a Many-to-One relationship with Teacher.
- `@JoinColumn(name = "teacher_id")` – Defines the foreign key column.

## 4. Understanding One-to-Many Relationship

A single teacher can have multiple students, but each student belongs to one teacher.

**Relationship:**

```text
       Teacher
         (1)
          |
          |
     One-to-Many
          |
          |
       Students
        (Many)
```

**Relationship annotations:**

- `@OneToMany` – One teacher can have multiple students.
- `@ManyToOne` – Multiple students can belong to one teacher.
- `@JoinColumn` – Specifies the foreign key column.
- `mappedBy` – Identifies the owning relationship field in the Student entity.

The `teacher_id` foreign key is stored in the `St_Student` table.

## 5. Input Validation Using Jakarta Validation

Implemented validation in the Student entity to ensure that the incoming data satisfies the specified constraints.

**Validation annotations:**

| Annotation | Purpose |
|---|---|
| `@NotBlank` | Prevents empty or whitespace-only values |
| `@Email` | Validates email address format |
| `@Size(min = 3, max = 50)` | Restricts student name length |
| `@Size(min = 8, max = 20)` | Restricts password length |
| `@Column(unique = true)` | Ensures email values are unique in the database |

**Custom validation messages:**

- Email is required.
- Enter a valid email address.
- Name is required.
- Name must contain 3 to 50 characters.
- Password is required.
- Password must contain 8 to 20 characters.

## 6. Repository Creation

Created two repository interfaces extending `JpaRepository`:

- `TeacherRepository`
- `StudentRepository`

`JpaRepository` provides built-in database operations such as:

- `save()` – Insert or update records.
- `findById()` – Retrieve a record using its ID.
- `findAll()` – Retrieve all records.
- `deleteById()` – Delete a record using its ID.

## 7. REST API Development

Created two REST controllers:

- `TeacherController.java`
- `StudentController.java`

### TeacherController

Base URL: `/teachers`

| HTTP Method | Endpoint | Function |
|---|---|---|
| POST | `/teachers` | Create a teacher |
| GET | `/teachers` | Retrieve all teachers |

### StudentController

Base URL: `/students`

| HTTP Method | Endpoint | Function |
|---|---|---|
| POST | `/students/{teacherId}` | Create a student under a teacher |
| GET | `/students` | Retrieve all students |

**Student creation workflow:**

1. Receive the `teacherId` through `@PathVariable`.
2. Retrieve the teacher using `teacherRepository.findById()`.
3. If the teacher does not exist, throw a `RuntimeException` with the message `Teacher not found`.
4. Assign the retrieved teacher to the student using `student.setTeacher(teacher)`.
5. Save the student using `studentRepository.save(student)`.

## 8. Testing REST APIs Using Postman

Tested the REST API endpoints using Postman.

### Create Teacher

**Method:** POST

**Endpoint:**

```text
http://localhost:8080/teachers
```

**Request Body:**

```json
{
  "name": "Ramesh",
  "subject": "Java"
}
```

### Create Student

**Method:** POST

**Endpoint:**

```text
http://localhost:8080/students/1
```

**Request Body:**

```json
{
  "name": "Ezhil",
  "email": "ezhil@example.com",
  "password": "ezhil123"
}
```

Created multiple students under the same teacher to verify the One-to-Many relationship.

### Retrieve All Students

**Method:** GET

**Endpoint:**

```text
http://localhost:8080/students
```

Verified that student records were successfully stored and associated with their respective teacher.

## 9. Handling JSON Recursion Using @JsonIgnore

Initially, the API response contained repeated nested Teacher and Student objects because both entities referenced each other.

To prevent recursive JSON serialization, imported:

```java
import com.fasterxml.jackson.annotation.JsonIgnore;
```

Applied `@JsonIgnore` to the students collection in `Teacher.java`.

```java
@OneToMany(mappedBy = "teacher")
@JsonIgnore
private List<Student> students = new ArrayList<>();
```

This prevents the students collection from appearing when a Teacher object is serialized into JSON, while maintaining the database relationship.

## 10. Swagger UI Integration

Integrated Swagger UI using the Springdoc OpenAPI dependency.

Added the following dependency to `pom.xml`:

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>3.0.0</version>
</dependency>
```

Swagger UI provides an interactive interface to:

- View available REST API endpoints.
- Understand HTTP methods such as GET and POST.
- View request body schemas.
- Execute API requests directly from the browser.
- View API responses.
- Explore Teacher and Student schemas.

**Swagger UI URL:**

```text
http://localhost:8080/swagger-ui/index.html
```

**OpenAPI Documentation URL:**

```text
http://localhost:8080/v3/api-docs
```

## 11. Swagger UI Output

Successfully launched Swagger UI and verified that the Teacher and Student controllers and their API endpoints were displayed.

The interface displays:

- Teacher Controller
  - GET `/teachers`
  - POST `/teachers`
- Student Controller
  - POST `/students/{teacherId}`
  - GET `/students`
- Teacher schema
- Student schema

### Swagger UI Screenshot

![Swagger UI – Teacher and Student API documentation](image.png)

## 12. Project Structure

```text
Day-28
│
├── image.png
├── README.md
│
└── OneToMany
    │
    ├── .gitattributes
    ├── .gitignore
    ├── HELP.md
    ├── mvnw
    ├── mvnw.cmd
    ├── pom.xml
    │
    ├── .mvn
    │   └── wrapper
    │       └── maven-wrapper.properties
    │
    └── src
        │
        ├── main
        │   │
        │   ├── java
        │   │   └── com/example/OneToMany
        │   │       │
        │   │       ├── OneToManyApplication.java
        │   │       │
        │   │       ├── controller
        │   │       │   ├── StudentController.java
        │   │       │   └── TeacherController.java
        │   │       │
        │   │       ├── entity
        │   │       │   ├── Student.java
        │   │       │   └── Teacher.java
        │   │       │
        │   │       └── repository
        │   │           ├── StudentRepository.java
        │   │           └── TeacherRepository.java
        │   │
        │   └── resources
        │       ├── application.properties
        │       ├── static
        │       └── templates
        │
        └── test
            └── java
                └── com/example/OneToMany
                    └── OneToManyApplicationTests.java
```

## 13. Key Learnings

- Understanding One-to-Many and Many-to-One relationships in Spring Boot.
- Creating entity classes using JPA annotations.
- Mapping primary keys and foreign keys.
- Understanding `mappedBy` and `@JoinColumn`.
- Implementing repositories using `JpaRepository`.
- Developing REST APIs using Spring MVC.
- Connecting Spring Boot applications with MySQL.
- Applying input validation using Jakarta Validation.
- Using custom validation messages.
- Understanding unique database constraints.
- Testing REST APIs using Postman.
- Preventing recursive JSON serialization using `@JsonIgnore`.
- Integrating Swagger UI using Springdoc OpenAPI.
- Exploring interactive API documentation and testing.

## Conclusion

Successfully developed a Spring Boot application demonstrating a One-to-Many relationship between Teachers and Students. Implemented entity mapping, MySQL database connectivity, repository operations, REST APIs, input validation, JSON recursion handling and Swagger UI integration for interactive API documentation and testing.