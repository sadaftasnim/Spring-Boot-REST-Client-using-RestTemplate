# 🛒 Microservices Communication using RestTemplate

This project demonstrates how microservices communicate with each other in a **Spring Boot** application using **RestTemplate**.  
It consists of the following services:

- **Service Registry (Eureka Server)** → For service registration & discovery.  
- **Inventory Service** → Provides stock availability information.  
- **Order Service** → Calls Inventory Service (via RestTemplate) before placing an order.  

---

## ⚙️ Tech Stack
- **Java 17**  
- **Spring Boot 3**  
- **Spring Cloud Netflix Eureka**  
- **RestTemplate** (for inter-service communication)  
- **Maven**  

---

## 🚀 Features
- **Service Registry:** Uses Eureka Server for service discovery.  
- **Order Service → Inventory Service Communication:** Uses `RestTemplate`.  
- **Loose Coupling:** Services communicate via service discovery instead of hardcoded URLs.  

---

## ▶️ Order of Execution

1. **Start Eureka Server**  
   - Run `EurekaServerApplication`.  
   - Visit dashboard: [http://localhost:8761](http://localhost:8761)  

2. **Start Inventory Service**  
   - Run `InventoryServiceApplication`.  
   - It will register with Eureka.  
   - Test directly: [http://localhost:8082/api/inventory](http://localhost:8082/api/inventory)  

3. **Start Order Service**  
   - Run `OrderServiceApplication`.  
   - It will register with Eureka.  
   - Order Service will internally call **Inventory Service** using **RestTemplate**.  

---

## 📬 Testing with Postman

---

### Place an Order

**GET** `http://localhost:8081/api/order`

✅ **Sample Response:**

```text
📦 Order placed successfully -> ✅ Product is in stock
```

👉 Here, `order-service` internally calls `inventory-service` using **RestTemplate** and combines the response.

---
