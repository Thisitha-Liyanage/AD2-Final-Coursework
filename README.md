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


###Postman Json File 

[AD2.postman_collection.json](https://github.com/user-attachments/files/31099348/AD2.postman_collection.json)
{
  "info": {
    "_postman_id": "2900d138-37b8-4bb0-bac6-19702721800a",
    "name": "AD2",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json",
    "_exporter_id": "49877213",
    "_collection_link": "https://go.postman.co/collection/49877213-2900d138-37b8-4bb0-bac6-19702721800a?source=collection_link"
  },
  "item": [
    {
      "name": "User",
      "item": [
        {
          "name": "Check Service",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8081/api/v1/user/",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8081",
              "path": [
                "api",
                "v1",
                "user",
                ""
              ]
            }
          },
          "response": [
            {
              "name": "Check Service output",
              "originalRequest": {
                "method": "GET",
                "header": [],
                "url": {
                  "raw": "http://localhost:8081/api/v1/user/",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8081",
                  "path": [
                    "api",
                    "v1",
                    "user",
                    ""
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Wed, 05 Aug 2026 07:39:00 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"success\": true,\n    \"message\": \"User Service is running successfully!\"\n}"
            }
          ]
        },
        {
          "name": "Create User",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "POST",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"fullName\": \"Thisitha Dinujaya\",\r\n  \"email\": \"thisitha@example.com\",\r\n  \"password\": \"Thisitha@123\",\r\n  \"phoneNumber\": \"0771234567\",\r\n  \"role\": \"USER\"\r\n}",
              "options": {
                "raw": {
                  "language": "json"
                }
              }
            },
            "url": {
              "raw": "http://localhost:8081/api/v1/user/register",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8081",
              "path": [
                "api",
                "v1",
                "user",
                "register"
              ]
            }
          },
          "response": [
            {
              "name": "Create User output",
              "originalRequest": {
                "method": "POST",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"fullName\": \"Thisitha Dinujaya\",\r\n  \"email\": \"thisitha@example.com\",\r\n  \"password\": \"Thisitha@123\",\r\n  \"phoneNumber\": \"0771234567\",\r\n  \"role\": \"USER\"\r\n}",
                  "options": {
                    "raw": {
                      "language": "json"
                    }
                  }
                },
                "url": {
                  "raw": "http://localhost:8081/api/v1/user/register",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8081",
                  "path": [
                    "api",
                    "v1",
                    "user",
                    "register"
                  ]
                }
              },
              "status": "Created",
              "code": 201,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Wed, 05 Aug 2026 07:46:48 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"data\": {\n        \"email\": \"thisitha@example.com\",\n        \"fullName\": \"Thisitha Dinujaya\",\n        \"id\": 1,\n        \"password\": null,\n        \"phoneNumber\": \"0771234567\",\n        \"role\": \"USER\"\n    },\n    \"message\": \"User registered successfully\",\n    \"success\": true\n}"
            }
          ]
        },
        {
          "name": "Login User",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "POST",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n    \"email\":\"thisitha@example.com\",\r\n    \"password\":\"Thisitha@123\"\r\n}",
              "options": {
                "raw": {
                  "language": "json"
                }
              }
            },
            "url": {
              "raw": "http://localhost:8081/api/v1/user/login",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8081",
              "path": [
                "api",
                "v1",
                "user",
                "login"
              ]
            }
          },
          "response": [
            {
              "name": "Login User output",
              "originalRequest": {
                "method": "POST",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n    \"email\":\"thisitha@example.com\",\r\n    \"password\":\"Thisitha@123\"\r\n}",
                  "options": {
                    "raw": {
                      "language": "json"
                    }
                  }
                },
                "url": {
                  "raw": "http://localhost:8081/api/v1/user/login",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8081",
                  "path": [
                    "api",
                    "v1",
                    "user",
                    "login"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Wed, 05 Aug 2026 07:41:35 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"success\": true,\n    \"message\": \"Authentication successful for user: thisitha@example.com\"\n}"
            }
          ]
        },
        {
          "name": "get profile",
          "protocolProfileBehavior": {
            "disableBodyPruning": true
          },
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "GET",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"fullName\": \"Thisitha Dinujaya\",\r\n  \"email\": \"thisitha@example.com\",\r\n  \"password\": \"Thisitha@123\",\r\n  \"phoneNumber\": \"0771234567\",\r\n  \"role\": \"USER\"\r\n}"
            },
            "url": {
              "raw": "http://localhost:8081/api/v1/user/getProfile/1",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8081",
              "path": [
                "api",
                "v1",
                "user",
                "getProfile",
                "1"
              ]
            }
          },
          "response": [
            {
              "name": "get profile output",
              "originalRequest": {
                "method": "GET",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"fullName\": \"Thisitha Dinujaya\",\r\n  \"email\": \"thisitha@example.com\",\r\n  \"password\": \"Thisitha@123\",\r\n  \"phoneNumber\": \"0771234567\",\r\n  \"role\": \"USER\"\r\n}"
                },
                "url": {
                  "raw": "http://localhost:8081/api/v1/user/getProfile/1",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8081",
                  "path": [
                    "api",
                    "v1",
                    "user",
                    "getProfile",
                    "1"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Wed, 05 Aug 2026 08:09:34 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"success\": true,\n    \"data\": {\n        \"id\": null,\n        \"fullName\": \"Thisitha Dinujaya\",\n        \"email\": \"thisitha@example.com\",\n        \"password\": null,\n        \"phoneNumber\": \"0771234567\",\n        \"role\": \"DRIVER\"\n    }\n}"
            }
          ]
        },
        {
          "name": "update profile",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "PUT",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"fullName\": \"Kamal Perera\",\r\n  \"email\": \"kamal.perera@gmail.com\",\r\n  \"password\": \"Password123\",\r\n  \"phoneNumber\": \"0771234567\",\r\n  \"role\": \"DRIVER\"\r\n}",
              "options": {
                "raw": {
                  "language": "json"
                }
              }
            },
            "url": {
              "raw": "http://localhost:8081/api/v1/user/updateProfile/1",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8081",
              "path": [
                "api",
                "v1",
                "user",
                "updateProfile",
                "1"
              ]
            }
          },
          "response": [
            {
              "name": "update profile",
              "originalRequest": {
                "method": "PUT",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"fullName\": \"Kamal Perera\",\r\n  \"email\": \"kamal.perera@gmail.com\",\r\n  \"password\": \"Password123\",\r\n  \"phoneNumber\": \"0771234567\",\r\n  \"role\": \"DRIVER\"\r\n}",
                  "options": {
                    "raw": {
                      "language": "json"
                    }
                  }
                },
                "url": {
                  "raw": "http://localhost:8081/api/v1/user/updateProfile/1",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8081",
                  "path": [
                    "api",
                    "v1",
                    "user",
                    "updateProfile",
                    "1"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Wed, 05 Aug 2026 08:14:18 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"data\": {\n        \"id\": null,\n        \"fullName\": \"Kamal Perera\",\n        \"email\": \"thisitha@example.com\",\n        \"password\": null,\n        \"phoneNumber\": \"0771234567\",\n        \"role\": \"DRIVER\"\n    },\n    \"message\": \"User profile updated successfully\",\n    \"success\": true\n}"
            }
          ]
        }
      ]
    },
    {
      "name": "Vehicle",
      "item": [
        {
          "name": "Save Vehicle",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "POST",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"licensePlate\": \"CAS-8821\",\r\n  \"vehicleType\": \"CAR\",\r\n  \"model\": \"Toyota Prius\",\r\n  \"userId\": 101\r\n}",
              "options": {
                "raw": {
                  "language": "json"
                }
              }
            },
            "url": {
              "raw": "http://localhost:8084/api/v1/vehicles",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8084",
              "path": [
                "api",
                "v1",
                "vehicles"
              ]
            }
          },
          "response": [
            {
              "name": "Save Vehicle output",
              "originalRequest": {
                "method": "POST",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"licensePlate\": \"CAS-8821\",\r\n  \"vehicleType\": \"CAR\",\r\n  \"model\": \"Toyota Prius\",\r\n  \"userId\": 101\r\n}",
                  "options": {
                    "raw": {
                      "language": "json"
                    }
                  }
                },
                "url": {
                  "raw": "http://localhost:8084/api/v1/vehicles",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8084",
                  "path": [
                    "api",
                    "v1",
                    "vehicles"
                  ]
                }
              },
              "status": "Created",
              "code": 201,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Sat, 08 Aug 2026 04:54:07 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"id\": 1,\n    \"insideParking\": false,\n    \"licensePlate\": \"CAS-8821\",\n    \"model\": \"Toyota Prius\",\n    \"userId\": 101,\n    \"vehicleType\": \"CAR\"\n}"
            }
          ]
        },
        {
          "name": "Update Vehicle",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "PUT",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"licensePlate\": \"CAS-8821\",\r\n  \"vehicleType\": \"VAN\",\r\n  \"model\": \"Toyota VAN\",\r\n  \"userId\": 101\r\n}",
              "options": {
                "raw": {
                  "language": "json"
                }
              }
            },
            "url": {
              "raw": "http://localhost:8084/api/v1/vehicles/1",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8084",
              "path": [
                "api",
                "v1",
                "vehicles",
                "1"
              ]
            }
          },
          "response": [
            {
              "name": "Update Vehicle output",
              "originalRequest": {
                "method": "PUT",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"licensePlate\": \"CAS-8821\",\r\n  \"vehicleType\": \"VAN\",\r\n  \"model\": \"Toyota VAN\",\r\n  \"userId\": 101\r\n}",
                  "options": {
                    "raw": {
                      "language": "json"
                    }
                  }
                },
                "url": {
                  "raw": "http://localhost:8084/api/v1/vehicles/1",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8084",
                  "path": [
                    "api",
                    "v1",
                    "vehicles",
                    "1"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Sat, 08 Aug 2026 04:55:53 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"id\": 1,\n    \"insideParking\": false,\n    \"licensePlate\": \"CAS-8821\",\n    \"model\": \"Toyota VAN\",\n    \"userId\": 101,\n    \"vehicleType\": \"VAN\"\n}"
            }
          ]
        },
        {
          "name": "get vehicle details",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8084/api/v1/vehicles/1",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8084",
              "path": [
                "api",
                "v1",
                "vehicles",
                "1"
              ]
            }
          },
          "response": [
            {
              "name": "get vehicle details output",
              "originalRequest": {
                "method": "GET",
                "header": [],
                "url": {
                  "raw": "http://localhost:8084/api/v1/vehicles/1",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8084",
                  "path": [
                    "api",
                    "v1",
                    "vehicles",
                    "1"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Sat, 08 Aug 2026 04:56:38 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"id\": 1,\n    \"insideParking\": false,\n    \"licensePlate\": \"CAS-8821\",\n    \"model\": \"Toyota VAN\",\n    \"userId\": 101,\n    \"vehicleType\": \"VAN\"\n}"
            }
          ]
        },
        {
          "name": "get by userid",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8084/api/v1/vehicles/user/101",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8084",
              "path": [
                "api",
                "v1",
                "vehicles",
                "user",
                "101"
              ]
            }
          },
          "response": [
            {
              "name": "get by userid output",
              "originalRequest": {
                "method": "GET",
                "header": [],
                "url": {
                  "raw": "http://localhost:8084/api/v1/vehicles/user/101",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8084",
                  "path": [
                    "api",
                    "v1",
                    "vehicles",
                    "user",
                    "101"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Sat, 08 Aug 2026 04:57:33 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "[\n    {\n        \"id\": 1,\n        \"insideParking\": false,\n        \"licensePlate\": \"CAS-8821\",\n        \"model\": \"Toyota VAN\",\n        \"userId\": 101,\n        \"vehicleType\": \"VAN\"\n    }\n]"
            }
          ]
        },
        {
          "name": "get all vehicles",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8084/api/v1/vehicles",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8084",
              "path": [
                "api",
                "v1",
                "vehicles"
              ]
            }
          },
          "response": [
            {
              "name": "get all vehicles output",
              "originalRequest": {
                "method": "GET",
                "header": [],
                "url": {
                  "raw": "http://localhost:8084/api/v1/vehicles",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8084",
                  "path": [
                    "api",
                    "v1",
                    "vehicles"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Sat, 08 Aug 2026 04:58:17 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "[\n    {\n        \"id\": 1,\n        \"insideParking\": false,\n        \"licensePlate\": \"CAS-8821\",\n        \"model\": \"Toyota VAN\",\n        \"userId\": 101,\n        \"vehicleType\": \"VAN\"\n    }\n]"
            }
          ]
        },
        {
          "name": "get by number plate",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "PATCH",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "",
              "options": {
                "raw": {
                  "language": "json"
                }
              }
            },
            "url": {
              "raw": "http://localhost:8084/api/v1/vehicles/entry/CAS-8821",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8084",
              "path": [
                "api",
                "v1",
                "vehicles",
                "entry",
                "CAS-8821"
              ]
            }
          },
          "response": [
            {
              "name": "get by number plate output",
              "originalRequest": {
                "method": "PATCH",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "",
                  "options": {
                    "raw": {
                      "language": "json"
                    }
                  }
                },
                "url": {
                  "raw": "http://localhost:8084/api/v1/vehicles/entry/CAS-8821",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8084",
                  "path": [
                    "api",
                    "v1",
                    "vehicles",
                    "entry",
                    "CAS-8821"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Sat, 08 Aug 2026 04:59:16 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"id\": 1,\n    \"insideParking\": true,\n    \"licensePlate\": \"CAS-8821\",\n    \"model\": \"Toyota VAN\",\n    \"userId\": 101,\n    \"vehicleType\": \"VAN\"\n}"
            }
          ]
        },
        {
          "name": "exit by number plate",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "PATCH",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": ""
            },
            "url": {
              "raw": "http://localhost:8084/api/v1/vehicles/exit/CAS-8821",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8084",
              "path": [
                "api",
                "v1",
                "vehicles",
                "exit",
                "CAS-8821"
              ]
            }
          },
          "response": [
            {
              "name": "exit by number plate output",
              "originalRequest": {
                "method": "PATCH",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": ""
                },
                "url": {
                  "raw": "http://localhost:8084/api/v1/vehicles/exit/CAS-8821",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8084",
                  "path": [
                    "api",
                    "v1",
                    "vehicles",
                    "exit",
                    "CAS-8821"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Sat, 08 Aug 2026 05:00:08 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"id\": 1,\n    \"insideParking\": false,\n    \"licensePlate\": \"CAS-8821\",\n    \"model\": \"Toyota VAN\",\n    \"userId\": 101,\n    \"vehicleType\": \"VAN\"\n}"
            }
          ]
        }
      ]
    },
    {
      "name": "Parking Space",
      "item": [
        {
          "name": "create parking space",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "POST",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"spaceCode\": \"A-101\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-1\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 250.00\r\n}",
              "options": {
                "raw": {
                  "language": "json"
                }
              }
            },
            "url": {
              "raw": "http://localhost:8083/api/v1/parkingspaces",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8083",
              "path": [
                "api",
                "v1",
                "parkingspaces"
              ]
            }
          },
          "response": [
            {
              "name": "create parking space output",
              "originalRequest": {
                "method": "POST",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"spaceCode\": \"A-101\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-1\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 250.00\r\n}",
                  "options": {
                    "raw": {
                      "language": "json"
                    }
                  }
                },
                "url": {
                  "raw": "http://localhost:8083/api/v1/parkingspaces",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8083",
                  "path": [
                    "api",
                    "v1",
                    "parkingspaces"
                  ]
                }
              },
              "status": "Created",
              "code": 201,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Tue, 11 Aug 2026 06:05:57 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"id\": 1,\n    \"spaceCode\": \"A-101\",\n    \"city\": \"Colombo\",\n    \"zone\": \"Zone-1\",\n    \"ownerId\": 1,\n    \"isAvailable\": true,\n    \"isReserved\": false,\n    \"hourlyRate\": 250\n}"
            }
          ]
        },
        {
          "name": "get all parking spaces",
          "protocolProfileBehavior": {
            "disableBodyPruning": true
          },
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "GET",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"spaceCode\": \"A-101\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-1\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 250.00\r\n}"
            },
            "url": {
              "raw": "http://localhost:8083/api/v1/parkingspaces",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8083",
              "path": [
                "api",
                "v1",
                "parkingspaces"
              ]
            }
          },
          "response": [
            {
              "name": "get all parking spaces output",
              "originalRequest": {
                "method": "GET",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"spaceCode\": \"A-101\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-1\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 250.00\r\n}"
                },
                "url": {
                  "raw": "http://localhost:8083/api/v1/parkingspaces",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8083",
                  "path": [
                    "api",
                    "v1",
                    "parkingspaces"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Tue, 11 Aug 2026 06:07:04 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "[\n    {\n        \"id\": 1,\n        \"spaceCode\": \"A-101\",\n        \"city\": \"Colombo\",\n        \"zone\": \"Zone-1\",\n        \"ownerId\": 1,\n        \"isAvailable\": true,\n        \"isReserved\": false,\n        \"hourlyRate\": 250\n    }\n]"
            }
          ]
        },
        {
          "name": "get parkign space by city and zone",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8083/api/v1/parkingspaces?city=Colombo&zone=Zone-1",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8083",
              "path": [
                "api",
                "v1",
                "parkingspaces"
              ],
              "query": [
                {
                  "key": "city",
                  "value": "Colombo"
                },
                {
                  "key": "zone",
                  "value": "Zone-1"
                }
              ]
            }
          },
          "response": [
            {
              "name": "get parkign space by city and zone output",
              "originalRequest": {
                "method": "GET",
                "header": [],
                "url": {
                  "raw": "http://localhost:8083/api/v1/parkingspaces?city=Colombo&zone=Zone-1",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8083",
                  "path": [
                    "api",
                    "v1",
                    "parkingspaces"
                  ],
                  "query": [
                    {
                      "key": "city",
                      "value": "Colombo"
                    },
                    {
                      "key": "zone",
                      "value": "Zone-1"
                    }
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Tue, 11 Aug 2026 06:07:57 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "[\n    {\n        \"id\": 1,\n        \"spaceCode\": \"A-101\",\n        \"city\": \"Colombo\",\n        \"zone\": \"Zone-1\",\n        \"ownerId\": 1,\n        \"isAvailable\": true,\n        \"isReserved\": false,\n        \"hourlyRate\": 250\n    }\n]"
            }
          ]
        },
        {
          "name": "get parking space by city and availability",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8083/api/v1/parkingspaces?city=Colombo&available=true",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8083",
              "path": [
                "api",
                "v1",
                "parkingspaces"
              ],
              "query": [
                {
                  "key": "city",
                  "value": "Colombo"
                },
                {
                  "key": "available",
                  "value": "true"
                }
              ]
            }
          },
          "response": [
            {
              "name": "get parking space by city and availability output",
              "originalRequest": {
                "method": "GET",
                "header": [],
                "url": {
                  "raw": "http://localhost:8083/api/v1/parkingspaces?city=Colombo&available=true",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8083",
                  "path": [
                    "api",
                    "v1",
                    "parkingspaces"
                  ],
                  "query": [
                    {
                      "key": "city",
                      "value": "Colombo"
                    },
                    {
                      "key": "available",
                      "value": "true"
                    }
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Tue, 11 Aug 2026 06:08:59 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "[\n    {\n        \"id\": 1,\n        \"spaceCode\": \"A-101\",\n        \"city\": \"Colombo\",\n        \"zone\": \"Zone-1\",\n        \"ownerId\": 1,\n        \"isAvailable\": true,\n        \"isReserved\": false,\n        \"hourlyRate\": 250\n    }\n]"
            }
          ]
        },
        {
          "name": "get by ID",
          "protocolProfileBehavior": {
            "disableBodyPruning": true
          },
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "GET",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"spaceCode\": \"A-101\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-1\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 250.00\r\n}"
            },
            "url": {
              "raw": "http://localhost:8083/api/v1/parkingspaces/1",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8083",
              "path": [
                "api",
                "v1",
                "parkingspaces",
                "1"
              ]
            }
          },
          "response": [
            {
              "name": "get by ID output",
              "originalRequest": {
                "method": "GET",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"spaceCode\": \"A-101\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-1\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 250.00\r\n}"
                },
                "url": {
                  "raw": "http://localhost:8083/api/v1/parkingspaces/1",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8083",
                  "path": [
                    "api",
                    "v1",
                    "parkingspaces",
                    "1"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Tue, 11 Aug 2026 06:09:53 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"id\": 1,\n    \"spaceCode\": \"A-101\",\n    \"city\": \"Colombo\",\n    \"zone\": \"Zone-1\",\n    \"ownerId\": 1,\n    \"isAvailable\": true,\n    \"isReserved\": false,\n    \"hourlyRate\": 250\n}"
            }
          ]
        },
        {
          "name": "get by owner id",
          "protocolProfileBehavior": {
            "disableBodyPruning": true
          },
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "GET",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"spaceCode\": \"A-101\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-1\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 250.00\r\n}"
            },
            "url": {
              "raw": "http://localhost:8083/api/v1/parkingspaces/owner/1",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8083",
              "path": [
                "api",
                "v1",
                "parkingspaces",
                "owner",
                "1"
              ]
            }
          },
          "response": [
            {
              "name": "get by owner id output",
              "originalRequest": {
                "method": "GET",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"spaceCode\": \"A-101\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-1\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 250.00\r\n}"
                },
                "url": {
                  "raw": "http://localhost:8083/api/v1/parkingspaces/owner/1",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8083",
                  "path": [
                    "api",
                    "v1",
                    "parkingspaces",
                    "owner",
                    "1"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Tue, 11 Aug 2026 06:10:30 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "[\n    {\n        \"id\": 1,\n        \"spaceCode\": \"A-101\",\n        \"city\": \"Colombo\",\n        \"zone\": \"Zone-1\",\n        \"ownerId\": 1,\n        \"isAvailable\": true,\n        \"isReserved\": false,\n        \"hourlyRate\": 250\n    }\n]"
            }
          ]
        },
        {
          "name": "make space reserve",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "PUT",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"spaceCode\": \"A-101\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-1\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 250.00\r\n}"
            },
            "url": {
              "raw": "http://localhost:8083/api/v1/parkingspaces/1/reserve",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8083",
              "path": [
                "api",
                "v1",
                "parkingspaces",
                "1",
                "reserve"
              ]
            }
          },
          "response": [
            {
              "name": "make space reserve output",
              "originalRequest": {
                "method": "PUT",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"spaceCode\": \"A-101\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-1\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 250.00\r\n}"
                },
                "url": {
                  "raw": "http://localhost:8083/api/v1/parkingspaces/1/reserve",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8083",
                  "path": [
                    "api",
                    "v1",
                    "parkingspaces",
                    "1",
                    "reserve"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Tue, 11 Aug 2026 06:12:09 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"id\": 1,\n    \"spaceCode\": \"A-101\",\n    \"city\": \"Colombo\",\n    \"zone\": \"Zone-1\",\n    \"ownerId\": 1,\n    \"isAvailable\": false,\n    \"isReserved\": true,\n    \"hourlyRate\": 250\n}"
            }
          ]
        },
        {
          "name": "relese parking space",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "PUT",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"spaceCode\": \"A-101\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-1\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 250.00\r\n}"
            },
            "url": {
              "raw": "http://localhost:8083/api/v1/parkingspaces/1/release",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8083",
              "path": [
                "api",
                "v1",
                "parkingspaces",
                "1",
                "release"
              ]
            }
          },
          "response": [
            {
              "name": "relese parking space output",
              "originalRequest": {
                "method": "PUT",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"spaceCode\": \"A-101\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-1\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 250.00\r\n}"
                },
                "url": {
                  "raw": "http://localhost:8083/api/v1/parkingspaces/1/release",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8083",
                  "path": [
                    "api",
                    "v1",
                    "parkingspaces",
                    "1",
                    "release"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Tue, 11 Aug 2026 06:13:11 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"id\": 1,\n    \"spaceCode\": \"A-101\",\n    \"city\": \"Colombo\",\n    \"zone\": \"Zone-1\",\n    \"ownerId\": 1,\n    \"isAvailable\": true,\n    \"isReserved\": false,\n    \"hourlyRate\": 250\n}"
            }
          ]
        },
        {
          "name": "get available spaces",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "PATCH",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "",
              "options": {
                "raw": {
                  "language": "json"
                }
              }
            },
            "url": {
              "raw": "http://localhost:8083/api/v1/parkingspaces/1/status?isAvailable=false",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8083",
              "path": [
                "api",
                "v1",
                "parkingspaces",
                "1",
                "status"
              ],
              "query": [
                {
                  "key": "isAvailable",
                  "value": "false"
                }
              ]
            }
          },
          "response": [
            {
              "name": "get available spaces output",
              "originalRequest": {
                "method": "PATCH",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "",
                  "options": {
                    "raw": {
                      "language": "json"
                    }
                  }
                },
                "url": {
                  "raw": "http://localhost:8083/api/v1/parkingspaces/1/status?isAvailable=false",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8083",
                  "path": [
                    "api",
                    "v1",
                    "parkingspaces",
                    "1",
                    "status"
                  ],
                  "query": [
                    {
                      "key": "isAvailable",
                      "value": "false"
                    }
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Tue, 11 Aug 2026 06:14:07 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"id\": 1,\n    \"spaceCode\": \"A-101\",\n    \"city\": \"Colombo\",\n    \"zone\": \"Zone-1\",\n    \"ownerId\": 1,\n    \"isAvailable\": false,\n    \"isReserved\": false,\n    \"hourlyRate\": 250\n}"
            }
          ]
        },
        {
          "name": "update parking space",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "PUT",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"spaceCode\": \"A-101-UPDATED\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-2\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 300.00\r\n}\r\n",
              "options": {
                "raw": {
                  "language": "json"
                }
              }
            },
            "url": {
              "raw": "http://localhost:8083/api/v1/parkingspaces/1",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8083",
              "path": [
                "api",
                "v1",
                "parkingspaces",
                "1"
              ]
            }
          },
          "response": [
            {
              "name": "update parking space",
              "originalRequest": {
                "method": "PUT",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"spaceCode\": \"A-101-UPDATED\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-2\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 300.00\r\n}\r\n",
                  "options": {
                    "raw": {
                      "language": "json"
                    }
                  }
                },
                "url": {
                  "raw": "http://localhost:8083/api/v1/parkingspaces/1",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8083",
                  "path": [
                    "api",
                    "v1",
                    "parkingspaces",
                    "1"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Tue, 11 Aug 2026 06:15:14 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"id\": 1,\n    \"spaceCode\": \"A-101-UPDATED\",\n    \"city\": \"Colombo\",\n    \"zone\": \"Zone-2\",\n    \"ownerId\": 1,\n    \"isAvailable\": false,\n    \"isReserved\": false,\n    \"hourlyRate\": 300\n}"
            }
          ]
        },
        {
          "name": "delete parking space",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "DELETE",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"spaceCode\": \"A-101-UPDATED\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-2\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 300.00\r\n}\r\n"
            },
            "url": {
              "raw": "http://localhost:8083/api/v1/parkingspaces/1",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8083",
              "path": [
                "api",
                "v1",
                "parkingspaces",
                "1"
              ]
            }
          },
          "response": [
            {
              "name": "delete parking space output",
              "originalRequest": {
                "method": "DELETE",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"spaceCode\": \"A-101-UPDATED\",\r\n  \"city\": \"Colombo\",\r\n  \"zone\": \"Zone-2\",\r\n  \"ownerId\": 1,\r\n  \"hourlyRate\": 300.00\r\n}\r\n"
                },
                "url": {
                  "raw": "http://localhost:8083/api/v1/parkingspaces/1",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8083",
                  "path": [
                    "api",
                    "v1",
                    "parkingspaces",
                    "1"
                  ]
                }
              },
              "status": "No Content",
              "code": 204,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Date",
                  "value": "Tue, 11 Aug 2026 06:15:57 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": null
            }
          ]
        }
      ]
    },
    {
      "name": "Payment",
      "item": [
        {
          "name": "payment process",
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "POST",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"userId\": 101,\r\n  \"parkingSpaceId\": 505,\r\n  \"amount\": 15.50,\r\n  \"cardNumber\": \"1234567812345678\",\r\n  \"expiryDate\": \"12/28\",\r\n  \"cvv\": \"123\"\r\n}",
              "options": {
                "raw": {
                  "language": "json"
                }
              }
            },
            "url": {
              "raw": "http://localhost:8085/api/v1/payments/process",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8085",
              "path": [
                "api",
                "v1",
                "payments",
                "process"
              ]
            }
          },
          "response": [
            {
              "name": "payment process output",
              "originalRequest": {
                "method": "POST",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"userId\": 101,\r\n  \"parkingSpaceId\": 505,\r\n  \"amount\": 15.50,\r\n  \"cardNumber\": \"1234567812345678\",\r\n  \"expiryDate\": \"12/28\",\r\n  \"cvv\": \"123\"\r\n}",
                  "options": {
                    "raw": {
                      "language": "json"
                    }
                  }
                },
                "url": {
                  "raw": "http://localhost:8085/api/v1/payments/process",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8085",
                  "path": [
                    "api",
                    "v1",
                    "payments",
                    "process"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Fri, 14 Aug 2026 14:18:02 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"transactionId\": \"TXN-D8B60924\",\n    \"userId\": 101,\n    \"parkingSpaceId\": 505,\n    \"amount\": 15.5,\n    \"status\": \"SUCCESS\",\n    \"timestamp\": \"2026-08-14T19:48:01.9159879\"\n}"
            }
          ]
        },
        {
          "name": "get transaction by id",
          "protocolProfileBehavior": {
            "disableBodyPruning": true
          },
          "request": {
            "auth": {
              "type": "noauth"
            },
            "method": "GET",
            "header": [],
            "body": {
              "mode": "raw",
              "raw": "{\r\n  \"userId\": 101,\r\n  \"parkingSpaceId\": 505,\r\n  \"amount\": 15.50,\r\n  \"cardNumber\": \"1234567812345678\",\r\n  \"expiryDate\": \"12/28\",\r\n  \"cvv\": \"123\"\r\n}"
            },
            "url": {
              "raw": "http://localhost:8085/api/v1/payments/receipt/TXN-D8B60924",
              "protocol": "http",
              "host": [
                "localhost"
              ],
              "port": "8085",
              "path": [
                "api",
                "v1",
                "payments",
                "receipt",
                "TXN-D8B60924"
              ]
            }
          },
          "response": [
            {
              "name": "get transaction by id output",
              "originalRequest": {
                "method": "GET",
                "header": [],
                "body": {
                  "mode": "raw",
                  "raw": "{\r\n  \"userId\": 101,\r\n  \"parkingSpaceId\": 505,\r\n  \"amount\": 15.50,\r\n  \"cardNumber\": \"1234567812345678\",\r\n  \"expiryDate\": \"12/28\",\r\n  \"cvv\": \"123\"\r\n}"
                },
                "url": {
                  "raw": "http://localhost:8085/api/v1/payments/receipt/TXN-D8B60924",
                  "protocol": "http",
                  "host": [
                    "localhost"
                  ],
                  "port": "8085",
                  "path": [
                    "api",
                    "v1",
                    "payments",
                    "receipt",
                    "TXN-D8B60924"
                  ]
                }
              },
              "status": "OK",
              "code": 200,
              "_postman_previewlanguage": null,
              "header": [
                {
                  "key": "Content-Type",
                  "value": "application/json"
                },
                {
                  "key": "Transfer-Encoding",
                  "value": "chunked"
                },
                {
                  "key": "Date",
                  "value": "Fri, 14 Aug 2026 14:20:04 GMT"
                },
                {
                  "key": "Keep-Alive",
                  "value": "timeout=60"
                },
                {
                  "key": "Connection",
                  "value": "keep-alive"
                }
              ],
              "cookie": [],
              "body": "{\n    \"transactionId\": \"TXN-D8B60924\",\n    \"userId\": 101,\n    \"parkingSpaceId\": 505,\n    \"amount\": 15.5,\n    \"status\": \"SUCCESS\",\n    \"timestamp\": \"2026-08-14T19:48:01.915988\"\n}"
            }
          ]
        }
      ]
    }
  ]
}
