# JWT Authentication with Spring Boot ![Java](https://img.shields.io/badge/Java-17+-blue) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2-green) ![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue)

A lightweight **Spring Boot** application demonstrating **JWT-based authentication** for REST APIs.

---

## **Features**

- User registration & login
- JWT token generation & validation
- Secured REST endpoints
- PostgreSQL integration
- Role-based access control (optional)

---

## **Setup**

### **1. Clone the repo**

```bash
git clone https://github.com/your-username/your-repo-name.git
cd your-repo-name
```

### **2. Configure database**

- Run PostgreSQL locally or via Docker:

```bash
docker run --name local-postgres \
  -e POSTGRES_USER=myuser \
  -e POSTGRES_PASSWORD=mypassword \
  -e POSTGRES_DB=jwt-security \
  -p 5432:5432 \
  -d postgres:16
```

- Add credentials to **environment variables** instead of committing `application.yml`:

```bash
export DB_USER=myuser
export DB_PASS=mypassword
export DB_NAME=jwt-security
export DB_HOST=localhost
```

---

### **3. Build & Run**

**Maven**

```bash
mvn clean install
mvn spring-boot:run
```

**Gradle**

```bash
./gradlew build
./gradlew bootRun
```

- The app runs on **[http://localhost:8080](http://localhost:8080)** by default.

---

## **API Examples**

**Register a new user**

```http
POST /auth/register
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123"
}
```

**Login to get JWT**

```http
POST /auth/login
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123"
}
```

**Access secured endpoint**

```http
GET /api/secure
Authorization: Bearer <your-jwt-token>
```

---

## **Security Notes**

- Do not commit `application.yml` with credentials — add it to `.gitignore`.
- Use environment variables or external config for secrets.
- Consider a secrets manager (e.g., Vault) in production.

---

## **License**

MIT License — see [LICENSE](LICENSE) for details.
