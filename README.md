# Spring Framework Core Principles - Deep Dive & Practice

This repository serves as a comprehensive study and implementation journal based on the **"Spring Core Principles"** curriculum. 

Rather than just learning how to use the framework at a surface level, I focused heavily on understanding the underlying architectural mechanics of Spring Boot—specifically IoC, Dependency Injection, and the Singleton Container—and how they enforce solid Object-Oriented Programming (OOP) principles.

---

## 🛠️ Key Learning & Tech Stack
* **Language:** Java 17
* **Framework:** Spring Boot 3.x / Spring Core
* **Build Tool:** Gradle
* **Core Concepts:** Inversion of Control (IoC), Dependency Injection (DI), SOLID Design Principles, Singleton Container

---

## 💡 Key Takeaways & Architectural Insights

### 1. OOP Design Principles (SOLID) & Polymorphism
* Decoupled interfaces (roles) from their concrete implementations (actors) by building manual configuration structures (`AppConfig`), experiencing firsthand the value of **Polymorphism**.
* Observed how easily a system can break without strict adherence to **OCP (Open-Closed Principle)** and **DIP (Dependency Inversion Principle)** when switching business rules (e.g., changing from a Fixed Discount Policy to a Rate Discount Policy), and learned how Spring solves this.

### 2. Inversion of Control (IoC) & Dependency Injection (DI)
* Mastered the concept of **IoC**, where the control of object creation and lifecycle management is shifted from the developer to the Spring Container.
* Standardized the use of **Constructor Injection** to ensure object immutability and to catch missing dependencies at compile-time rather than runtime, adopting industry-best practices for safe DI.

### 3. Automated Configuration with `@ComponentScan`
* Transitioned from verbose manual bean registration (`@Bean`) to modern Spring Boot automation using **`@ComponentScan`** and stereotypes (`@Component`, `@Service`, `@Repository`).
* Learned how to handle bean collision and ambiguity when multiple concrete implementations exist for a single interface using **`@Primary`** and **`@Qualifier`** mechanisms.

### 4. Singleton Container & Concurrency Awareness
* Studied how Spring’s `ApplicationContext` manages objects as **Singletons** to optimize memory efficiency by sharing a single instance across thousands of incoming concurrent web requests.
* Deepened my understanding of **Stateless Design**, learning how to write thread-safe business logic to prevent race conditions and critical data bugs in a shared-state environment.

---

## 📂 Implementation Architecture
The codebase demonstrates a decoupled layered architecture implementing a core mock business domain (Member Management, Order Processing, and Dynamic Discount Policies):

* `member`: Handles business logic for user registration and lookups (`MemberService`, `MemberRepository`).
* `order`: Manages order creation and dynamic price calculations (`OrderService`).
* `discount`: Encapsulates modular business strategies for fixed and percentage-based discounts (`DiscountPolicy`).

---

## 🚀 Next Milestone: Bringing Theory to Practice
With a rock-solid understanding of Spring Core, my next step is to combine these inversion-of-control patterns with relational database design (ERD & 3NF Normalization) using **JPA/Hibernate** to architect a production-ready **Mock Banking API** from scratch.

## This doc was generated with AI
