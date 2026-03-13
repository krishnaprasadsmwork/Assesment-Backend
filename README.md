# User Management Backend

## Overview

This project is a **Spring Boot REST API** for managing users.
It provides endpoints to **create, fetch, filter, and delete users**.

The backend is designed to work with a frontend application (for example an Angular UI) and exposes REST endpoints for user operations.

---

# Tech Stack

* Java 8+
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL / H2 Database
* Maven
* REST API

---

# Project Structure

```
src/main/java/com/example/usermanagement

controller
    UserController.java

service
    UserService.java

repository
    UserRepository.java

entity
    User.java
```

---

# User Entity

The system manages the following user attributes:

| Field  | Type   | Description       |
| ------ | ------ | ----------------- |
| id     | Long   | Unique identifier |
| name   | String | User name         |
| email  | String | User email        |
| status | Enum   | ACTIVE / INACTIVE |

---

# API Endpoints

### 1. Get All Users

```
GET /api/getUser
```

Returns all users.

---

### 2. Get Active Users

```
GET /api/activeOnly
```

Returns users with **ACTIVE status**.

---

### 3. Create User

```
POST /api/newUser
```

Request Body

```json
{
  "name": "John",
  "email": "john@example.com",
  "status": "ACTIVE"
}
```

---

### 4. Delete User

```
DELETE /api/{id}
```

Deletes the user with the given ID.

---

# Running the Application

### Clone the repository

```
git clone https://github.com/Assesment-Backend.git
```

### Navigate to the project

```
cd user-management-backend
```

### Run the application

```
mvn spring-boot:run
```

The server will start at

```
http://localhost:8080
```

---

# Example API URL

```
http://localhost:8080/api/getUser
```


# Author

Developed as part of a **Spring Boot + Angular CRUD project**.
