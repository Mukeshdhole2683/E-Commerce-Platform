# Course E-Commerce Platform - Project Structure

## 📁 Backend Structure (Spring Boot)

```
src/
├── main/
│   ├── java/com/courseplatform/
│   │   ├── CoursePlatformApplication.java          # Main application class
│   │   ├── config/
│   │   │   └── DataInitializer.java                # Sample data initialization
│   │   ├── controller/                             # REST Controllers
│   │   │   ├── AuthController.java                 # Authentication endpoints
│   │   │   ├── CartController.java                 # Shopping cart endpoints
│   │   │   └── CourseController.java               # Course browsing endpoints
│   │   ├── dto/                                    # Data Transfer Objects
│   │   │   ├── CourseDto.java                      # Course data transfer
│   │   │   ├── LoginDto.java                       # Login request
│   │   │   └── UserRegistrationDto.java            # Registration request
│   │   ├── entity/                                 # JPA Entities
│   │   │   ├── CartItem.java                       # Shopping cart items
│   │   │   ├── Course.java                         # Course entity
│   │   │   ├── Enrollment.java                     # Student enrollments
│   │   │   ├── Lesson.java                         # Course lessons
│   │   │   ├── LessonProgress.java                 # Learning progress
│   │   │   ├── Order.java                          # Purchase orders
│   │   │   ├── OrderItem.java                      # Order line items
│   │   │   ├── Payment.java                        # Payment records
│   │   │   ├── Review.java                         # Course reviews
│   │   │   └── User.java                           # User accounts
│   │   ├── repository/                             # Data Access Layer
│   │   │   ├── CartItemRepository.java             # Cart operations
│   │   │   ├── CourseRepository.java               # Course queries
│   │   │   ├── EnrollmentRepository.java           # Enrollment queries
│   │   │   ├── OrderRepository.java                # Order queries
│   │   │   ├── ReviewRepository.java               # Review queries
│   │   │   └── UserRepository.java                 # User queries
│   │   ├── security/                               # Security Configuration
│   │   │   ├── JwtAuthenticationFilter.java        # JWT filter
│   │   │   ├── JwtUtil.java                        # JWT utilities
│   │   │   └── SecurityConfig.java                 # Security settings
│   │   └── service/                                # Business Logic
│   │       ├── CartService.java                    # Cart operations
│   │       ├── CourseService.java                  # Course management
│   │       └── UserService.java                    # User management
│   └── resources/
│       └── application.yml                         # Application configuration
└── test/
    └── java/com/courseplatform/
        ├── CoursePlatformApplicationTests.java     # Basic application test
        └── controller/
            └── AuthControllerTest.java             # Authentication tests
```

## 📁 Frontend Structure (React)

```
frontend/
├── package.json                                    # Dependencies and scripts
├── src/
│   ├── App.js                                      # Main React component
│   ├── context/
│   │   └── AuthContext.js                          # Authentication context
│   └── pages/
│       └── Home.js                                 # Homepage component
```

## 🗄️ Database Schema

### Core Tables
- **users**: User accounts with role-based access (STUDENT, INSTRUCTOR, ADMIN)
- **courses**: Course catalog with pricing, categories, and status
- **enrollments**: Student-course relationships with progress tracking
- **cart_items**: Shopping cart functionality
- **orders & order_items**: Purchase order management
- **payments**: Payment processing records
- **reviews**: Course ratings and feedback
- **lessons & lesson_progress**: Course content and learning progress

### Key Relationships
- User → Courses (Instructor relationship)
- User → Enrollments (Student relationship)
- User → Cart Items (Shopping cart)
- User → Orders (Purchase history)
- Course → Lessons (Course content)
- Enrollment → Lesson Progress (Learning tracking)

## 🔐 Security Features

### Authentication & Authorization
- JWT-based authentication
- Role-based access control (RBAC)
- Password encryption with BCrypt
- Secure API endpoints with proper authorization

### API Security
- CORS configuration for frontend integration
- Request validation with Bean Validation
- Proper HTTP status codes and error handling
- Token-based session management

## 🚀 Key Features Implemented

### ✅ Student Features
- [x] User registration and login
- [x] Browse courses with pagination and filtering
- [x] Search courses by keyword
- [x] Filter by category, price range, rating
- [x] Shopping cart functionality
- [x] Course enrollment tracking

### ✅ Instructor Features
- [x] Course creation and management
- [x] Course status management (Draft/Published)
- [x] Pricing and discount settings
- [x] Enrollment statistics

### ✅ Admin Features
- [x] User management
- [x] Course approval/blocking
- [x] Platform statistics
- [x] Role-based access control

### ✅ Technical Features
- [x] RESTful API design
- [x] JWT authentication
- [x] Database relationships
- [x] Input validation
- [x] Error handling
- [x] Sample data initialization
- [x] Unit tests
- [x] Documentation

## 🎯 Interview-Ready Aspects

### Architecture Patterns
- **MVC Pattern**: Clear separation of concerns
- **Repository Pattern**: Data access abstraction
- **DTO Pattern**: Clean API contracts
- **Service Layer**: Business logic encapsulation

### Spring Boot Features
- **Spring Security**: Authentication and authorization
- **Spring Data JPA**: Database operations
- **Bean Validation**: Input validation
- **Configuration Management**: Externalized configuration

### Database Design
- **Normalized Schema**: Proper relationships and constraints
- **Indexing Strategy**: Performance optimization
- **Data Integrity**: Foreign key constraints and validations

### Security Best Practices
- **Password Hashing**: BCrypt encryption
- **JWT Tokens**: Stateless authentication
- **Role-Based Access**: Granular permissions
- **Input Validation**: XSS and injection prevention

## 🔄 Extensibility

The platform is designed for easy extension:
- **Payment Integration**: Ready for Stripe/PayPal integration
- **File Upload**: Course content upload capability
- **Email Service**: Notification system ready
- **Analytics**: Dashboard and reporting framework
- **Mobile API**: RESTful design supports mobile apps
- **Microservices**: Modular design for service extraction

This structure demonstrates enterprise-level Java development practices and is perfect for technical interviews and portfolio showcases.