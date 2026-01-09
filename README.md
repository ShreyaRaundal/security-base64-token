# 🔐 Custom Token-Based Security Using Base64 and Annotations

## Overview

This project demonstrates a **custom token-based security mechanism** implemented using Spring Boot.
Instead of using ready-made JWT or OAuth, the goal of this project is to understand **how security works internally** by building a **simple and controlled security flow** from scratch.

The implementation focuses on **Base64-encoded tokens**, **custom annotations**, and **selective API protection**, along with proper **logging and exception handling**.

---

## 🎯 Problem Statement

In real-world applications, not all APIs require the same level of security.

* Some APIs must be protected (e.g., purchasing a product)
* Some APIs can remain public (e.g., searching a product)

The challenge was to:

* Generate a token after login
* Validate the token **only for selected APIs**
* Avoid writing security logic repeatedly for every endpoint

---

## 🛠️ Solution Approach

### 1️⃣ Token Generation (Base64)

A login API generates a token using the **userId**, which is encoded using **Base64**.
This token represents the user’s identity and is returned to the client.

The client sends this token in the **Authorization header** for subsequent requests.

---

### 2️⃣ Custom Annotation-Based Security

Instead of hard-coding security rules inside controllers, a **custom annotation** is used as a security marker.

* APIs that require security are annotated
* APIs without the annotation remain public

This makes the code **clean, flexible, and easy to maintain**.

---

### 3️⃣ Centralized Token Validation

A custom security layer (implemented using **Spring AOP**) intercepts requests before they reach the controller.

* If the API has the custom annotation, the token is validated
* If the token is missing or invalid, access is denied
* If the API does not have the annotation, the request proceeds normally

This ensures **selective security enforcement**.

---

## 🔄 API Flow

### 🔹 Login / Token API

* Generates a Base64-encoded token
* Returns the token to the client

### 🔹 Secured API (`/product/buy`)

* Requires token in the Authorization header
* Token is validated before processing the request

### 🔹 Open API (`/product/search`)

* Does not require token validation
* Works normally even if a token is present

---

## 🧱 Project Structure

```
com.example.security
│
├── controller
│   ├── AuthController.java        # Token generation
│   └── ProductController.java     # Secured & open APIs
│
├── annotation
│   └── ValidateToken.java         # Custom security annotation
│
├── aspect
│   └── TokenValidationAspect.java # Token validation logic
│
├── service
│   └── TokenService.java          # Token creation logic
│
├── exception
│   ├── InvalidTokenException.java # Custom exception
│   └── GlobalExceptionHandler.java# Centralized error handling
```

---

## 📋 Logging & Monitoring

Detailed logs are added at each step to track the request lifecycle:

* Token generation
* Token validation start and success/failure
* Access to secured APIs
* Access to open APIs
* Unauthorized access attempts

This makes debugging easier and improves observability.

---

## ⚠️ Error Handling

A **global exception handler** ensures that:

* Invalid token errors are handled consistently
* Proper HTTP status codes are returned
* Error responses remain clean and meaningful

---

## ✅ Key Benefits of This Approach

* Clear separation of concerns
* No repeated security logic in controllers
* Easy to extend for new secured endpoints
* Better understanding of custom security design
* Suitable for learning and internal tools

---

## 🔮 Future Enhancements

* Replace Base64 token with JWT
* Store tokens in database or cache
* Add role-based access control
* Convert AOP logic into a security filter
* Integrate with Spring Security authentication

---

