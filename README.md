 E-Commerce Microservices (Spring Boot)

This project is a Microservices-based E-Commerce Backend built using Spring Boot.

Services
Auth Service
Handles user authentication & authorization using JWT.

Product Service
Manages product catalog and stock.

 Order Service
Handles order placement and communicates with Product Service.

 Architecture

- Microservices Architecture
- REST APIs
- JWT Authentication
- Feign Client (Service-to-Service communication)

 Tech Stack

- Java 17
- Spring Boot
- Spring Security
- JWT
- Spring Cloud OpenFeign
- Maven

1. User registers/logs in via Auth Service
2. JWT token is generated
3. User places order via Order Service
4. Order Service calls Product Service
5. Stock is validated & reduced
6. Order is stored

- JWT-based authentication
- Stateless session
- Protected APIs

 API Testing

Use Postman:
- Add `Authorization: Bearer <token>`

 Future Improvements

- Kafka integration (event-driven)
- API Gateway
- Service Discovery (Eureka)
- Dockerization



## 👩‍💻 Author

Prakriti Roy
