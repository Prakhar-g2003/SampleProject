# Java SOLID Principles & Security Demo

A comprehensive Java project demonstrating SOLID principles, security best practices, and proper naming conventions.

## 🎯 Project Overview

This project showcases enterprise-level Java development practices including:
- **SOLID Principles** implementation
- **Security best practices** (authentication, authorization, data protection)
- **Proper Java naming conventions**
- **Clean architecture** patterns
- **Maven** project structure

## 📋 SOLID Principles Demonstrated

### 1. Single Responsibility Principle (SRP)
- `OrderValidator`: Only validates order data
- `AuthenticationService`: Only handles authentication
- `AuthorizationService`: Only handles authorization
- `EmailNotificationService`: Only handles email notifications

### 2. Open/Closed Principle (OCP)
- `PaymentProcessor` abstract class allows extension without modification
- New payment methods can be added by extending the base class
- `CreditCardPaymentProcessor` and `PayPalPaymentProcessor` implementations

### 3. Liskov Substitution Principle (LSP)
- All `PaymentProcessor` implementations are interchangeable
- `NotificationService` implementations can be substituted seamlessly

### 4. Interface Segregation Principle (ISP)
- `NotificationService` interface is focused and minimal
- No fat interfaces with multiple responsibilities

### 5. Dependency Inversion Principle (DIP)
- `OrderService` depends on abstractions, not concrete implementations
- Dependencies are injected via constructor

## 🔒 Security Features

### Authentication Service
- **Secure password hashing** with salt and multiple iterations
- **Session management** with timeout
- **Password complexity validation**
- **Protection against common attacks**

### Authorization Service
- **Role-based access control (RBAC)**
- **Permission-based authorization**
- **User data access control**
- **Hierarchical role system**

### Data Protection
- **Input validation** and sanitization
- **SQL injection prevention**
- **Sensitive data masking** in logs
- **Immutable objects** for thread safety

## 📁 Project Structure

```
src/main/java/org/example/
├── Main.java                           # Application entry point
├── solid/
│   ├── principles/
│   │   ├── interfaces/                # ISP demonstration
│   │   │   ├── NotificationService.java
│   │   │   ├── EmailNotificationService.java
│   │   │   └── SmsNotificationService.java
│   │   ├── abstractions/              # DIP demonstration
│   │   │   └── PaymentProcessor.java
│   │   ├── implementations/           # OCP & LSP demonstration
│   │   │   ├── CreditCardPaymentProcessor.java
│   │   │   └── PayPalPaymentProcessor.java
│   │   ├── services/                   # SRP demonstration
│   │   │   ├── OrderService.java
│   │   │   └── OrderValidator.java
│   │   └── models/
│   │       ├── Order.java
│   │       └── OrderStatus.java
└── security/
    ├── AuthenticationService.java
    └── AuthorizationService.java
```

## 🚀 Getting Started

### Prerequisites
- Java 21 or higher
- Maven 3.6 or higher

### Running the Application

1. Clone the repository:
```bash
git clone <repository-url>
cd SampleProject
```

2. Compile and run:
```bash
mvn compile exec:java -Dexec.mainClass="org.example.Main"
```

3. Or run directly from your IDE using the `Main.java` file.

## 📋 Code Examples

### SOLID Principles in Action

```java
// Dependency Inversion - depends on abstractions
OrderService orderService = new OrderService(
    creditCardProcessor,  // Abstract PaymentProcessor
    emailService,         // Interface NotificationService
    orderValidator        // Single responsibility validator
);

// Open/Closed - extensible without modification
PaymentProcessor payPalProcessor = new PayPalPaymentProcessor(merchantId, apiKey);
```

### Security Implementation

```java
// Secure authentication
AuthenticationService authService = new AuthenticationService();
authService.registerUser("admin", "Admin@123!");
String sessionToken = authService.authenticateUser("admin", "Admin@123!");

// Role-based authorization
AuthorizationService authzService = new AuthorizationService(authService);
boolean canManageUsers = authzService.hasPermission(sessionToken, Permission.MANAGE_USERS);
```

## 🎨 Naming Conventions

This project follows Java naming conventions:

- **Classes**: `PascalCase` (e.g., `OrderService`, `PaymentProcessor`)
- **Methods**: `camelCase` (e.g., `processOrder`, `validatePayment`)
- **Variables**: `camelCase` (e.g., `orderAmount`, `sessionToken`)
- **Constants**: `UPPER_SNAKE_CASE` (e.g., `MAX_TRANSACTION_AMOUNT`)
- **Packages**: `lowercase.dot.separated` (e.g., `org.example.solid.principles`)
- **Enums**: `PascalCase` (e.g., `OrderStatus`, `UserRole`)

## 🔧 Technical Specifications

- **Java Version**: 21
- **Build Tool**: Maven
- **Architecture**: Layered architecture with dependency injection
- **Design Patterns**: Strategy, Factory, Template Method
- **Security**: SHA-256 hashing, salted passwords, role-based access

## 🧪 Testing

The project includes comprehensive demonstrations in the `Main.java` file that showcase:
- Authentication and authorization flows
- Order processing with different payment methods
- SOLID principles in action
- Error handling and validation

## 📚 Learning Objectives

After studying this project, you will understand:

1. **How to implement SOLID principles** in real-world applications
2. **Security best practices** for Java applications
3. **Proper naming conventions** and code organization
4. **Clean architecture** patterns
5. **Dependency injection** and inversion of control
6. **Immutable design** for thread safety

## 🤝 Contributing

This is a demonstration project. Feel free to:
- Study the code structure
- Extend with additional payment processors
- Add more security features
- Implement additional SOLID principle examples

## 📄 License

This project is for educational purposes. Feel free to use and modify for learning.

---

**Built with ❤️ demonstrating clean, secure, and maintainable Java code**
