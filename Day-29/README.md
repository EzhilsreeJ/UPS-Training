# Day 29 – Spring Boot Validation, Exception Handling & JPA Queries

## 1. Project Overview

Created a Spring Boot application to understand Jakarta Bean Validation annotations and global exception handling.

The project demonstrates:
- Validation annotations
- Request validation using `@Valid`
- REST API development
- Global exception handling
- Custom error response
- Postman API testing

## 2. Project Structure

```text
Day-29/
│
├── image.png
├── image-1.png
├── README.md
│
└── validation/
    ├── pom.xml
    ├── mvnw
    ├── mvnw.cmd
    │
    └── src/
        ├── main/
        │   ├── java/
        │   │   └── com/example/validation/
        │   │       ├── ValidationApplication.java
        │   │       │
        │   │       ├── controller/
        │   │       │   └── StudentController.java
        │   │       │
        │   │       ├── entity/
        │   │       │   └── Student.java
        │   │       │
        │   │       ├── exception/
        │   │       │   ├── ErrorResponse.java
        │   │       │   └── GlobalExceptionHandler.java
        │   │       │
        │   │       └── service/
        │   │           └── StudentService.java
        │   │
        │   └── resources/
        │       ├── application.properties
        │       ├── static/
        │       └── templates/
        │
        └── test/
            └── java/
                └── com/example/validation/
                    └── ValidationApplicationTests.java
```

## 3. Maven Dependencies

Configured the project using Spring Boot 4.2.0 and Java 21.

Dependencies included in `pom.xml`:

- `spring-boot-starter-validation`
- `spring-boot-starter-webmvc`
- `spring-boot-starter-validation-test`
- `spring-boot-starter-webmvc-test`

## 4. Validation Annotations

Learned Jakarta Bean Validation annotations and their purposes.

| Annotation | Purpose |
|---|---|
| `@NotNull` | Value must not be null |
| `@NotBlank` | Prevents null, empty and whitespace-only strings |
| `@Size` | Controls length |
| `@Email` | Validates email format |
| `@Min` | Defines minimum numeric value |
| `@Max` | Defines maximum numeric value |
| `@Pattern` | Validates using regular expressions |

### Student.java

Created a Student class with four fields: name, age, mark and email.

```java
@NotBlank(message = "Name is required")
private String name;

@Min(value = 16, message = "Age must be at least 16")
private int age;

@Max(value = 100, message = "Mark must be at most 100")
private int mark;

@Email
private String email;
```

## 5. StudentController.java

Created a REST controller using `@RestController` and `@RequestMapping`.

Used `@PostMapping` to accept student details and `@Valid` to trigger validation.

```java
@PostMapping
public ResponseEntity<Student> addStudent(
        @Valid @RequestBody Student student) {

    return ResponseEntity.status(201).body(student);
}
```

**API Endpoint:**

`POST http://localhost:8080/students`

## 6. GlobalExceptionHandler.java

Implemented global exception handling using `@RestControllerAdvice`.

Handled the following exceptions:

- `MethodArgumentNotValidException` – Handles validation errors.
- `ResponseStatusException` – Handles HTTP status-based exceptions.
- `Exception` – Handles unexpected errors.

Used `@ExceptionHandler` to define individual exception-handling methods.

## 7. ErrorResponse.java

Created a custom error response class to return structured error information.

**Fields:**
- `timestamp`
- `status`
- `error`
- `messages`

Used `LocalDateTime` and `Map<String, String>` to store error details.

## 8. Postman Testing

Tested the Student POST API using Postman with invalid input data.

**Request Body:**

```json
{
    "name": "",
    "age": 12,
    "mark": 150,
    "email": "invalid"
}
```

Received `400 Bad Request` because the submitted data violated multiple validation rules.

### Postman Validation Error

![Postman Validation Error](image.png)

### Structured Validation Error Response

![Structured Error Response](image-1.png)

## 9. Application Configuration

Configured the application in `application.properties`.

```properties
spring.application.name=validation

server.port=8080

server.error.include-stacktrace=always
server.error.include-message=always
server.error.include-binding-errors=always
```

## 10. Spring Data JPA – Queries

Covered Spring Data JPA query concepts during the session.

### JpaRepository

```java
public interface StudentRepository
        extends JpaRepository<Student, Integer> {
}
```

### Built-in Methods

| Method | Purpose |
|---|---|
| `save()` | Insert or update records |
| `findAll()` | Retrieve all records |
| `findById()` | Retrieve a record by ID |
| `deleteById()` | Delete a record |
| `count()` | Count records |

### Derived Query Methods

```java
List<Student> findByName(String name);

List<Student> findByAge(int age);

List<Student> findByMarkGreaterThan(int mark);

List<Student> findByAgeBetween(int min, int max);

List<Student> findByNameContaining(String name);

Student findByEmail(String email);
```

### Custom JPQL Query

```java
@Query("SELECT s FROM Student s WHERE s.age > :age")
List<Student> findStudentsAboveAge(@Param("age") int age);
```

### Native SQL Query

```java
@Query(value = "SELECT * FROM student WHERE age > :age",
       nativeQuery = true)
List<Student> findStudentsByAge(@Param("age") int age);
```

### Update Query

```java
@Modifying
@Transactional
@Query("UPDATE Student s SET s.mark = :mark WHERE s.id = :id")
int updateMark(@Param("id") int id, @Param("mark") int mark);
```

### Delete Query

```java
@Modifying
@Transactional
@Query("DELETE FROM Student s WHERE s.age < :age")
int deleteStudentsByAge(@Param("age") int age);
```

## 11. Pagination Using Spring Data JPA

Learned pagination using `Pageable`, `PageRequest` and `Page`.

```java
@GetMapping("/teacher/page")
public Page<Teacher> getTeachers() {
    Pageable pageable = PageRequest.of(1, 1);
    return repo.findAll(pageable);
}
```

- `PageRequest.of(pageNumber, pageSize)` creates pagination details.
- Page numbering starts from `0`.
- `PageRequest.of(1, 1)` retrieves the second page with one record.
- `Page<Teacher>` contains records and pagination information.

## 12. Key Takeaways

- Learned Jakarta Bean Validation annotations.
- Implemented request validation using `@Valid`.
- Created REST APIs using Spring Boot.
- Implemented global exception handling.
- Created custom structured error responses.
- Tested validation using Postman.
- Learned Spring Data JPA repository methods.
- Practiced derived queries and custom JPQL queries.
- Understood native SQL, update and delete queries.
- Learned pagination using Spring Data JPA.

## Technologies Used

- Java 21
- Spring Boot 4.2.0
- Spring Web MVC
- Jakarta Bean Validation
- Maven
- Postman
- Spring Data JPA concepts
- JPQL
- SQL