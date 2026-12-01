# UPS Training – Day 31

## 1. Spring Security and JWT Dependencies

Integrated Spring Security and JWT authentication into the existing Spring Boot application.

**Dependencies Added:**

- `spring-boot-starter-security`
- `spring-boot-starter-validation`
- `jjwt-api`
- `jjwt-impl`
- `jjwt-jackson`

Used JJWT version `0.12.6`.

Updated Maven dependencies and refreshed the project to download the required libraries.

**Concepts Covered:**
- Spring Security
- Authentication and Authorization
- Stateless Authentication
- JWT (JSON Web Token)
- Bean Validation
- Maven dependency management

## 2. JWT Configuration

Configured JWT properties in `application.properties`.

```properties
# JWT Configuration
jwt.secret=ChangeThisSecret_AtLeast32Chars_2026
jwt.expiration-ms=86400000
```

**Key Concepts:**

- `jwt.secret` – Secret key used to sign and verify tokens.
- `jwt.expiration-ms` – Defines the token expiration time in milliseconds.
- Configured a 24-hour token validity period.
- Used a secret key of at least 32 characters for HS256 signing.

## 3. User Entity Implementation

Created `User.java` inside the `model` package to store registered user information in MySQL.

**Fields Implemented:**
- `id`
- `fullName`
- `email`
- `password`

**Annotations Used:**

| Annotation | Purpose |
|---|---|
| `@Entity` | Maps the class to a database entity. |
| `@Table` | Specifies the table name as `users`. |
| `@Id` | Defines the primary key. |
| `@GeneratedValue` | Generates the ID automatically. |
| `@Column` | Configures column constraints. |
| `@JsonIgnore` | Prevents the password hash from appearing in JSON responses. |

Used a unique constraint on the email field to prevent duplicate email registrations.

## 4. DTO Implementation and Validation

Created a separate `dto` package to manage request and response data.

**DTOs Implemented:**

- `RegisterRequest`
- `LoginRequest`
- `LoginResponse`
- `UserResponse`

**Validation Annotations:**

| Annotation | Purpose |
|---|---|
| `@NotBlank` | Ensures the field is not null or empty. |
| `@Email` | Validates the email format. |
| `@Size` | Restricts the minimum or maximum field length. |
| `@Valid` | Triggers validation before processing the request. |

**RegisterRequest:**
- Validates the full name.
- Checks the email format.
- Requires a password of at least 6 characters.

**LoginRequest:**
- Ensures email and password are provided.

**LoginResponse:**
- Returns the JWT token and user details after successful login.

**UserResponse:**
- Returns user ID, full name and email without exposing the password.

Used Java records to create immutable DTOs with automatically generated constructors and accessor methods.

## 5. User Repository

Created `UserRepository.java` inside the `repository` package.

Extended `JpaRepository` to perform database operations on the User entity.

**Custom Methods Implemented:**

```java
Optional<User> findByEmail(String email);

boolean existsByEmail(String email);
```

- `findByEmail()` retrieves a user using their email address.
- `existsByEmail()` checks whether an email is already registered.
- Used `Optional` to handle cases where a user record may not exist.

## 6. JWT Utility Implementation

Created `JwtUtil.java` inside the `security` package to handle JWT generation and validation.

**Methods Implemented:**

- `generateToken()` – Generates a signed JWT containing the user's email and expiration details.
- `extractEmail()` – Extracts the email from the token subject.
- `isTokenValid()` – Checks whether the token is valid.
- `parseClaims()` – Verifies the token signature and extracts its claims.

**JWT Structure:**

A JSON Web Token consists of three parts:

```text
Header.Payload.Signature
```

| Component | Description |
|---|---|
| Header | Contains token metadata and signing algorithm. |
| Payload | Contains claims such as subject and expiration. |
| Signature | Verifies the authenticity and integrity of the token. |

**Important JJWT Methods:**

- `Keys.hmacShaKeyFor()` – Creates a cryptographic signing key.
- `Jwts.builder()` – Creates a JWT.
- `subject()` – Sets the token subject.
- `issuedAt()` – Sets the issue time.
- `expiration()` – Sets the expiration time.
- `signWith()` – Signs the token.
- `parseSignedClaims()` – Parses and verifies a signed token.

JWT payloads are Base64 encoded, not encrypted. Therefore, sensitive information such as passwords must never be stored inside the token.

## 7. Custom UserDetailsService

Created `CustomUserDetailsService.java` inside the `security` package.

Implemented Spring Security's `UserDetailsService` interface to retrieve registered users from MySQL.

**Implementation:**
- Used `UserRepository` to retrieve users by email.
- Implemented `loadUserByUsername()`.
- Returned Spring Security `UserDetails`.
- Assigned the default `USER` role.
- Handled missing users using `UsernameNotFoundException`.

This service connects the application's user database with Spring Security's authentication mechanism.

## 8. JWT Authentication Filter

Created `JwtAuthFilter.java` by extending `OncePerRequestFilter`.

The filter checks incoming requests for JWT tokens before they reach the controller.

**Implementation:**

1. Reads the `Authorization` header.
2. Checks whether the header starts with `Bearer `.
3. Extracts the token from the header.
4. Validates the token using `JwtUtil`.
5. Extracts the user's email.
6. Loads the user using `CustomUserDetailsService`.
7. Creates an authenticated object using `UsernamePasswordAuthenticationToken`.
8. Stores the authentication details in `SecurityContextHolder`.
9. Continues the request using `filterChain.doFilter()`.

**Authorization Header Format:**

```http
Authorization: Bearer <your_token>
```

**Important Concepts:**

- `OncePerRequestFilter`
- `SecurityContextHolder`
- `UsernamePasswordAuthenticationToken`
- `UserDetails`
- `FilterChain`

## 9. Spring Security Configuration

Created `SecurityConfig.java` inside the `config` package.

Configured application security using `SecurityFilterChain`.

**Major Configurations:**

| Configuration | Purpose |
|---|---|
| `@EnableWebSecurity` | Enables Spring Security web protection. |
| `BCryptPasswordEncoder` | Hashes and verifies passwords. |
| `AuthenticationManager` | Manages authentication requests. |
| `csrf.disable()` | Disables CSRF protection for the header-based token setup. |
| `cors(withDefaults())` | Reuses the existing CORS configuration. |
| `STATELESS` | Prevents server-side session creation. |
| `permitAll()` | Allows access to specified public endpoints. |
| `authenticated()` | Requires authentication for protected endpoints. |
| `addFilterBefore()` | Adds the JWT filter before the username-password authentication filter. |

**Public Endpoints:**

- `/api/hello`
- `/api/users/register`
- `/api/users/login`
- `GET /api/products/**`
- `GET /api/categories/**`

All other endpoints require authentication.

Also allowed OPTIONS preflight requests and the `/error` endpoint.

## 10. User Service Implementation

Created `UserService.java` inside the `service` package.

Implemented the business logic for user registration and retrieval.

**Methods Implemented:**

**register():**
- Checks whether the email is already registered.
- Creates a new User object.
- Sets full name and email.
- Hashes the password using `PasswordEncoder`.
- Saves the user in MySQL.

**getByEmail():**
- Retrieves a user using their email.
- Throws `ResourceNotFoundException` if the user does not exist.

**Password Security: BCrypt**

Used `BCryptPasswordEncoder` for password hashing.

- Applies one-way password hashing.
- Uses a random salt for each password.
- Prevents storing plain-text passwords in the database.
- Verifies login credentials by comparing the entered password with the stored hash.

## 11. User Controller Implementation

Created `UserController.java` to expose user registration and login APIs.

Implemented two endpoints.

**User Registration:**

```http
POST /api/users/register
```

Accepts full name, email and password.

- Validates incoming data using `@Valid`.
- Calls `UserService.register()`.
- Returns user ID, full name and email.
- Responds with `201 Created`.

**User Login:**

```http
POST /api/users/login
```

Accepts email and password.

- Validates the login request.
- Uses `AuthenticationManager` to authenticate credentials.
- Retrieves the authenticated user's details.
- Generates a JWT using `JwtUtil`.
- Returns the token along with user information.
- Responds with `200 OK`.

## 12. Global Exception Handling

Extended `GlobalExceptionHandler.java` to handle authentication and validation errors.

**Exceptions Handled:**

| Exception | HTTP Status | Description |
|---|---|---|
| `ResourceNotFoundException` | 404 | Requested resource not found. |
| `IllegalArgumentException` | 400 | Invalid request or duplicate email. |
| `BadCredentialsException` | 401 | Incorrect email or password. |
| `MethodArgumentNotValidException` | 400 | Request validation failed. |

Used `@RestControllerAdvice` and `@ExceptionHandler` to return structured JSON error responses.

## 13. JWT Authentication Flow

**Registration Flow:**

```text
Client Registration Request
          |
          v
     UserController
          |
          v
      UserService
          |
          v
   Check Existing Email
          |
          v
   BCrypt Password Hashing
          |
          v
    UserRepository
          |
          v
       MySQL
          |
          v
    Registration Response
```

**Login Flow:**

```text
Login Request
      |
      v
 UserController
      |
      v
AuthenticationManager
      |
      v
CustomUserDetailsService
      |
      v
  UserRepository
      |
      v
 BCrypt Password Comparison
      |
      v
  Generate JWT Token
      |
      v
  Login Response
```

**Protected Request Flow:**

```text
Client Request
      |
      v
Authorization: Bearer Token
      |
      v
  JwtAuthFilter
      |
      v
   JwtUtil
      |
      v
Validate Signature and Expiry
      |
      v
Load User Details
      |
      v
SecurityContextHolder
      |
      v
Access Protected Endpoint
```

Invalid or missing tokens do not establish an authenticated security context. Protected endpoints reject those requests with `401 Unauthorized`.

## 14. Postman Testing and Verification

Tested the registration, login and JWT authentication functionality using Postman.

| Test Case | Method and Endpoint | Expected Result |
|---|---|---|
| Public Products | `GET /api/products` | 200 OK |
| Register User | `POST /api/users/register` | 201 Created |
| Duplicate Registration | `POST /api/users/register` | 400 Bad Request |
| Invalid Password Length | `POST /api/users/register` | 400 Bad Request |
| Successful Login | `POST /api/users/login` | 200 OK with JWT |
| Incorrect Password | `POST /api/users/login` | 401 Unauthorized |
| Protected API Without Token | `POST /api/products` | 401 Unauthorized |
| Protected API With Token | `POST /api/products` | 201 Created |

**Registration Request:**

```json
{
  "fullName": "Jane Doe",
  "email": "jane@example.com",
  "password": "secret123"
}
```

**Login Request:**

```json
{
  "email": "jane@example.com",
  "password": "secret123"
}
```

**Protected API Testing:**

- Open the Postman Authorization tab.
- Select Bearer Token.
- Paste the generated JWT.
- Send the protected API request again.
- Verify that the request succeeds with a valid token.

Also verified the stored password in MySQL using:

```sql
SELECT email, password FROM users;
```

Confirmed that the database stores the BCrypt hash instead of the original password.

## 15. Key Takeaways

- Integrated Spring Security into the Spring Boot application.
- Implemented user registration and login.
- Used Java records for request and response DTOs.
- Applied Jakarta Bean Validation.
- Secured passwords using BCrypt hashing.
- Generated and validated JWT tokens using JJWT.
- Implemented a custom authentication filter.
- Configured stateless authentication.
- Understood the role of `SecurityContextHolder`.
- Configured public and protected API endpoints.
- Implemented centralized authentication and validation exception handling.
- Tested authentication and protected endpoints using Postman.

## Technologies Used

- Java 17
- Spring Boot 3.5.x
- Spring Security 6
- Spring Data JPA
- Hibernate
- MySQL
- JJWT 0.12.6
- BCrypt
- Jakarta Bean Validation
- Maven
- Spring Tool Suite (STS)
- Postman