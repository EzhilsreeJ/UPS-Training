# UPS Training – Day 30

## 1. Spring Boot Project Setup

- Created a Spring Boot application using Spring Tool Suite (STS).
- Configured Maven with Java 17.
- Added Spring Web dependency for REST API development.
- Explored the project structure and `pom.xml`.
- Understood the purpose of `@SpringBootApplication`.
- Learned about Spring Boot auto-configuration and dependency management.

## 2. REST API Development

Introduced RESTful web services and implemented the first API using Spring Boot.

**Concepts Covered:**
- REST (Representational State Transfer).
- API (Application Programming Interface).
- JSON (JavaScript Object Notation).
- HTTP request and response methods.
- Controller-based request handling.

**Annotations Used:**

| Annotation | Purpose |
|---|---|
| `@RestController` | Handles HTTP requests and returns JSON responses. |
| `@RequestMapping` | Defines the common URL mapping. |
| `@GetMapping` | Handles HTTP GET requests. |

Created `HelloController` to expose the following endpoint:

```http
GET /api/hello
```

## 3. MySQL Database Integration

Integrated the Spring Boot application with MySQL.

- Created the `ecommerce_db` database.
- Added Spring Data JPA dependency.
- Added MySQL Connector dependency.
- Configured database connection details in `application.properties`.
- Connected the application to MySQL.
- Used Hibernate for automatic database table creation.

## 4. ORM, JPA and Hibernate

Studied how Java objects are mapped to relational database tables.

**Concepts Covered:**
- ORM (Object Relational Mapping).
- JPA (Jakarta Persistence API).
- Hibernate as a JPA implementation.
- Entity classes and database tables.
- Primary keys and foreign keys.
- Entity relationships.

**JPA Annotations:**

| Annotation | Purpose |
|---|---|
| `@Entity` | Marks a Java class as an entity. |
| `@Table` | Specifies the database table name. |
| `@Id` | Defines the primary key. |
| `@GeneratedValue` | Generates primary key values automatically. |
| `@Column` | Defines column properties. |
| `@ManyToOne` | Establishes a many-to-one relationship. |
| `@JoinColumn` | Specifies the foreign key column. |

## 5. Entity Relationship Mapping

Created two entity classes:

- `Category.java`
- `Product.java`

Implemented a many-to-one relationship between Product and Category.

**Relationship:**

```text
Category
   |
   | One
   |
   | Many
   |
Product
```

One category can contain multiple products, while each product belongs to one category.

Used `@ManyToOne` and `@JoinColumn` to establish the relationship.

Also explored the use of `BigDecimal` for accurate monetary values.

## 6. Repository Layer

Created repository interfaces to interact with the database.

**Repositories Implemented:**
- `CategoryRepository`
- `ProductRepository`

Extended `JpaRepository` to access built-in database operations.

**Methods Covered:**

| Method | Description |
|---|---|
| `findAll()` | Retrieves all records. |
| `findById()` | Retrieves a record using its ID. |
| `save()` | Inserts or updates a record. |
| `delete()` | Deletes a record. |
| `count()` | Returns the total number of records. |

Implemented a derived query method:

```java
List<Product> findByCategoryId(Long categoryId);
```

This retrieves products belonging to a particular category without manually writing SQL.

## 7. Service Layer and Dependency Injection

Created service classes to separate business logic from controller and database operations.

**Services Implemented:**
- `CategoryService`
- `ProductService`

**Concepts Covered:**
- Layered architecture.
- Dependency Injection (DI).
- Constructor-based dependency injection.
- Spring-managed beans.
- Separation of business logic.
- Repository interaction through service classes.

Implemented product and category operations, including retrieval, creation, updating and deletion.

## 8. Exception Handling

Implemented centralized exception handling for application errors.

**Components Implemented:**
- `ResourceNotFoundException.java`
- `GlobalExceptionHandler.java`

**Annotations Used:**

| Annotation | Purpose |
|---|---|
| `@RestControllerAdvice` | Handles exceptions across controllers. |
| `@ExceptionHandler` | Handles specific exception types. |

Handled missing product and category records and returned appropriate JSON error responses.

Also studied common HTTP status codes:

- 200 – OK
- 201 – Created
- 204 – No Content
- 400 – Bad Request
- 401 – Unauthorized
- 403 – Forbidden
- 404 – Not Found
- 500 – Internal Server Error

## 9. CORS Configuration

Studied Cross-Origin Resource Sharing (CORS) and its importance in frontend-backend communication.

Created `WebConfig.java` by implementing `WebMvcConfigurer`.

**Implementation:**
- Configured allowed frontend origins.
- Allowed GET, POST, PUT, DELETE and OPTIONS methods.
- Configured allowed request headers.
- Enabled communication between the React frontend and Spring Boot backend.

## 10. Automatic Data Initialization

Implemented sample data insertion using `CommandLineRunner`.

Created `DataSeeder.java` to insert initial categories and products automatically when the application starts.

**Concepts Covered:**
- `CommandLineRunner` interface.
- Automatic execution after application startup.
- Saving records using repository methods.
- Checking existing records using `count()`.
- Preventing duplicate sample data insertion.

## 11. Common Authentication Methods

Discussed commonly used authentication methods in application development.

| Authentication Method | Description |
|---|---|
| Username and Password | Users authenticate using their registered credentials. |
| Session-based Authentication | The server maintains user session information after successful login. |
| Token-based Authentication (JWT) | A signed token is issued after authentication and sent with subsequent requests. |
| OAuth 2.0 | Supports authorization through external providers such as Google and GitHub. |

Also discussed:
- Differences between session-based and token-based authentication.
- How authentication verifies a user's identity.
- Different authentication approaches supported by Spring Security.

**Session Screenshot:**

![Common Authentication Methods](screenshots/common-authentication-methods.png)

## Key Takeaways

- Developed a basic Spring Boot REST API.
- Integrated Spring Boot with MySQL.
- Understood ORM, JPA and Hibernate.
- Implemented entity relationships using JPA annotations.
- Worked with Spring Data JPA repositories.
- Understood Controller, Service and Repository layers.
- Practised constructor-based dependency injection.
- Implemented centralized exception handling.
- Configured CORS for frontend-backend communication.
- Learned automatic data initialization using `CommandLineRunner`.
- Explored commonly used authentication methods.

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Spring Tool Suite (STS)
- Postman