# 🚗 Smart Parking Management System (SPMS)

A **cloud-native, microservice-based Smart Parking Management System** designed to improve urban parking space utilization and reduce traffic congestion through real-time parking management, monitoring, reservation, and payment processing.

---

## 📌 Project Overview

The **Smart Parking Management System (SPMS)** is a distributed application built using a **microservices architecture**. The system separates business functionality into independent services that can be developed, deployed, scaled, and maintained independently.

The platform provides functionality for:

- 👤 User and owner management
- 🅿️ Parking space management
- 📍 Parking availability monitoring
- 🚘 Vehicle registration and management
- 📅 Parking reservations
- 💳 Payment processing
- 🧾 Digital receipt generation
- 📡 Simulated IoT parking sensor events
- 🔍 Service discovery
- ⚙️ Centralized configuration
- 🌐 API Gateway-based communication

---

## 🏗️ System Architecture

The system follows a **distributed microservices architecture** built primarily with **Java and Spring Boot**.

```text
                         ┌─────────────────────┐
                         │       Client        │
                         │                     │
                         │      Postman        │
                         └──────────┬──────────┘
                                    │
                                    ▼
                         ┌─────────────────────┐
                         │     API Gateway     │
                         │  Spring Cloud       │
                         │      Gateway        │
                         │       :8080         │
                         └──────────┬──────────┘
                                    │
             ┌──────────────────────┼──────────────────────┐
             │                      │                      │
             ▼                      ▼                      ▼
     ┌───────────────┐      ┌───────────────┐      ┌───────────────┐
     │ User Service  │      │ Parking Space │      │Vehicle Service│
     │    :8081      │      │    Service    │      │               │
     └───────────────┘      │    :8083      │      └───────────────┘
                            └───────────────┘
                                    │
                                    ▼
                         ┌─────────────────────┐
                         │   Payment Service   │
                         │       :8085         │
                         └─────────────────────┘


          ┌──────────────────────┐
          │    Eureka Server     │
          │   Service Registry   │
          │        :8761         │
          └──────────────────────┘

          ┌──────────────────────┐
          │    Config Server     │
          │ Centralized Config   │
          │        :8888         │
          └──────────────────────┘
```

## 🧩 Microservices & Components

| Component | Technology | Port | Responsibilities |
|---|---|---:|---|
| **API Gateway** | Spring Cloud Gateway | `8080` | Single entry point, routing and load balancing |
| **Eureka Server** | Spring Cloud Eureka | `8761` | Service registration and discovery |
| **Config Server** | Spring Cloud Config | `8888` | Centralized configuration management |
| **User Service** | Spring Boot | `8081` | User profiles, authentication and user history |
| **Parking Space Service** | Spring Boot | `8083` | Parking spaces, availability and reservations |
| **Vehicle Service** | Spring Boot | — | Vehicle registration and entry/exit events |
| **Payment Service** | Spring Boot | `8085` | Payment validation, transactions and receipts |

---

## 🔧 Core Components

### 🌐 API Gateway

The **API Gateway** serves as the single entry point for client requests.

#### Responsibilities

- Request routing
- Service communication
- Load balancing
- Centralized request handling
- Hiding internal service endpoints

---

### 🔎 Eureka Service Registry

**Spring Cloud Eureka** provides service discovery for the microservices.

Instead of using hardcoded service addresses, services register themselves with Eureka and discover other services dynamically.

**Port:** `8761`

---

### ⚙️ Config Server

The **Spring Cloud Config Server** provides centralized configuration management for all microservices.

**Port:** `8888`

---

### 👤 User Service

The **User Service** manages application users and owners.

#### Responsibilities

- User registration
- User authentication
- User profile management
- Owner information
- User history
- User-related operations

**Port:** `8081`

---

### 🅿️ Parking Space Service

The **Parking Space Service** manages parking facilities and parking spaces.

#### Responsibilities

- Parking space registration
- Parking availability
- Reservation management
- Parking status updates
- Simulated IoT sensor events
- Parking space monitoring

**Port:** `8083`

---

### 🚘 Vehicle Service

The **Vehicle Service** manages vehicles associated with users.

#### Responsibilities

- Vehicle registration
- Vehicle information management
- Linking vehicles with users
- Vehicle entry events
- Vehicle exit events

---

### 💳 Payment Service

The **Payment Service** handles parking payment-related operations.

#### Responsibilities

- Payment validation
- Transaction processing
- Mock payment gateway
- Payment status management
- Digital receipt generation

**Port:** `8085`

---

## 🛠️ Technology Stack

### 💻 Backend

- Java
- Spring Boot
- Spring Cloud
- Spring Cloud Gateway
- Spring Cloud Eureka
- Spring Cloud Config
- Spring Data JPA
- Hibernate
- Maven

### 🗄️ Database

- H2 Database
- MySQL

### 🐳 DevOps & Tools
- Docker
- Docker Compose
- Git
- GitHub
- IntelliJ IDEA
- Postman


## 📄 API Response

[View JSON Response](./docs/AD2.postman_collection.json)
