# Spring Boot Security Example (Basic API Security)
## Project Description
This project is a simple API example built with Spring Boot focusing on implementing core Security mechanisms. The application uses Spring Security to manage user authentication and role-based authorization. Users (Members) can register with an Email and Password, and they are assigned Roles (ROLE\_USER, ROLE\_ADMIN) which determine their access rights to various API endpoints.

## Key Features
* Spring Security Integration: Central configuration is managed in SecurityConfig, defining BCrypt password encoding, AuthenticationManager, and comprehensive authorization rules.
* User and Role Management:
    * The Member entity implements the UserDetails interface, making it compatible with Spring Security's core user model.
    * The Role entity implements GrantedAuthority, defining the permissions/authorities within the system.
* Role-Based Access Control (RBAC):
    * Authorization rules are set up using requestMatchers() to secure endpoints based on user roles (e.g., /members/** requires the ADMIN role).
    * Access control is granular, differentiating between GET, POST, PUT, and DELETE methods on the /account endpoint.
* Basic Authentication: The application is secured using both formLogin (for browser interaction) and httpBasic (for API clients) mechanisms.
* Secure Registration: The AuthenticationService handles new user registration, ensuring that passwords are securely hashed using BCryptPasswordEncoder.

## Project Structure
* com.example.security.config,              Contains the core Spring Security configuration (SecurityConfig), defining password encoding and access rules.
* com.example.security.entity,              Holds database models for Member (User), Role, and a simple data entity (Account).
* com.example.security.repository,          Contains JpaRepository interfaces for data access, including a custom query to find a member by email.
* com.example.security.service,             Implements the business logic, including UserDetailsService (UserService) for authentication and user registration (AuthenticationService).
* com.example.security.controller,          Defines the REST API endpoints for Authentication, Account management, and Member retrieval.
* com.example.security.dto,                 Data Transfer Objects (RegistrationMember, RegisterResponse) for API request/response structures.

## API Endpoints and Authorization
* /auth/register,POST,                      permitAll,Registers a new member (user).
* /welcome,GET,permitAll,                   A simple, unsecured public endpoint.
* /account,GET,ADMIN or USER,               Retrieves all accounts.
* /account,POST/PUT/DELETE,ADMIN,           CRUD operations for creating, updating, or deleting accounts.
* /member,GET,ADMIN,                        Retrieves all members (users) or a single member by ID.

## How to Run
1. Java Development Kit (JDK 17+)
2. Maven or Gradle
3. A PostgreSQL database instance.
4. Configure Database:
```
spring.application.name=actorApi
server.port=8080 # Choose a port number

spring.datasource.url=jdbc:postgresql://localhost:5432/postgres # Your database URL
spring.datasource.username=postgres # Your DB username
spring.datasource.password=your_password # Your DB password

# Optional: Enable DDL for development to auto-create tables
# spring.jpa.hibernate.ddl-auto=update
```
5. Start the Application:
```
./mvnw spring-boot:run
```
6. Testing the Security:
* Registration: Send a POST request to /auth/register to create a new user. The first user will typically create the ADMIN role in the database.
* Protected Access: Use a tool like Postman or your browser's httpBasic prompt with the registered user's credentials to access protected endpoints like /account or /member.

## Learning Outcomes
By examining or working on this project, you will gain experience in the following areas:
* Spring Security Core Flow: Understanding the roles of UserDetailsService, PasswordEncoder, and AuthenticationManager in the security architecture.
* Role-Based Access Control (RBAC): Implementing fine-grained authorization rules using hasAnyAuthority() and requestMatchers() at the SecurityConfig level.
* Custom User Model: Creating a custom user entity (Member) by implementing UserDetails and using GrantedAuthority for role definition.
* Secure Credential Storage: Learning the best practice of hashing passwords using BCrypt during the user registration process.
* Layered Service: Structuring an application with separate Service classes for business logic (AuthenticationService) and data fetching (UserService).