# URL Shortener with Expiry - Spring Boot Project

## Overview

This project is a simple URL Shortener built using Spring Boot, Java 17, Spring Data JPA, and H2
Database.
It supports:

- Short URL generation using UUID
- Expiry time for URLs
- Lookup by short code
- Expired URL detection
- REST API endpoints for creation & retrieval

---

## Features

1. Generate short URLs from long URLs
2. Set expiry time (in minutes)
3. Validate if a short URL is expired
4. Store URLs in an H2 in-memory database
5. Fetch original URL through short code

---

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- UUID short code generation

---

## API Endpoints

### **1. Create Short URL**

**POST** `/api/url/shorten`
Parameters:

- `url`: Original URL
- `expiryMinutes`: Optional (default = 60)
  Example:

```
http://localhost:8080/api/url/shorten?url=https://google.com&expiryMinutes;=5
```

Response:

```
Short URL: http://localhost:8080/api/url/abcd1234
```

---

### **2. Retrieve / Resolve URL**

**GET** `/api/url/{shortCode}`
Response when valid:

```
https://google.com
```

Response when expired:

```
URL Expired!
```

Response when invalid:

```
Invalid short code!
```

---

## How Expiry Works

- Each URL stores:
- createdAt
- expireAt
- During retrieval:
- If `expireAt < current time` ® return "URL Expired!"

---

## Project Structure

```
src/main/java/com/example/urlshortner
n
nnn Entity
n nnn UrlData.java
nnn Service
n nnn UrlService.java
nnn Controller
n nnn UrlController.java
nnn repository
nnn UrlRepository.java
```

---

## H2 Console

Access DB at:

```
http://localhost:8080/h2-console
```

Use:

```
JDBC URL: jdbc:h2:mem:testdb
User: sa
Password: (empty)
```

---

## How to Run

1. Import project in any IDE
2. Run the Spring Boot application
3. Use Postman to test APIs
4. Use H2 console to view stored data

---

## Author

Abraruddin – Java Developer (Spring Boot)
