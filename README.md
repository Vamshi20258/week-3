
# Week 3 – User Management with PostgreSQL (Spring Boot + JDK 21)

This project is a simple **User Management REST API** using:

- Java **JDK 21**
- **Spring Boot 3.2.1**
- **PostgreSQL**
- **Spring Data JPA**

## ✅ Prerequisites

1. Install **PostgreSQL** and **pgAdmin4**
2. Create a database named: **`week3_db`**
3.
   - **username:** `postgres`
   - **password:** `postgres`

 
1. Extract the ZIP
2. Open IntelliJ IDEA
3. Click **File → Open** and select the extracted project folder
4. Wait for Maven to download dependencies
5. Run the main class:
   - `Week3UserApplication`
6. Confirm app started on:
   - `http://localhost:8080`

---

## 🧪 Test with Postman – All Commands

### 1️⃣ Create User

**Method:** `POST`  
**URL:** `http://localhost:8080/users`  
**Body (JSON):**

```json
{
  "name": "Vamshi",
  "email": "vamshi@example.com",
  "age": 24
}
```

**Expected Response:** `201 Created` with created user JSON.

---

### 2️⃣ Get All Users

**Method:** `GET`  
**URL:** `http://localhost:8080/users`

**Expected Response:**

```json
[
  {
    "id": 1,
    "name": "Vamshi",
    "email": "vamshi@example.com",
    "age": 24
  }
]
```

---

### 3️⃣ Get User by ID

**Method:** `GET`  
**URL:** `http://localhost:8080/users/1`

If exists → returns JSON of that user.  
If not → `404 Not Found`.

---

### 4️⃣ Update User

**Method:** `PUT`  
**URL:** `http://localhost:8080/users/1`  
**Body:**

```json
{
  "name": "Vamshi Updated",
  "email": "vamshi.updated@example.com",
  "age": 25
}
```

**Expected Response:** Updated user JSON.

---
### 5️⃣ Delete User

**Method:** `DELETE`  
**URL:** `http://localhost:8080/users/1`

**Expected Response:** `204 No Content`

> After delete, calling `GET /users/1` will give `404 Not Found`.




