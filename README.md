# 🎓 CourseHub - E-Commerce Learning Platform

A modern, full-stack course e-commerce platform built with Spring Boot and React, featuring a Udemy-style interface for online learning.

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-green)
![React](https://img.shields.io/badge/React-18-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)

## 🚀 Features

### 🔐 Authentication & Authorization
- JWT-based secure authentication
- Role-based access control (Student, Instructor, Admin)
- User registration and login

### 📚 Course Management
- Browse courses with modern card-based UI
- Course categories and filtering
- Detailed course information with ratings
- Instructor profiles and course creation

### 🛒 E-Commerce Functionality
- Shopping cart with real-time updates
- Course purchasing simulation
- Order history and management
- Payment processing simulation

### 👤 User Experience
- Responsive Udemy-style design
- User dashboard with purchased courses
- Course progress tracking
- Review and rating system

### 🎨 Modern UI/UX
- Clean, professional interface
- Mobile-responsive design
- Smooth animations and transitions
- Intuitive navigation

## 🛠️ Tech Stack

### Backend
- **Spring Boot 3.2.0** - Main framework
- **Spring Security** - Authentication & authorization
- **Spring Data JPA** - Database operations
- **JWT** - Token-based authentication
- **H2 Database** - In-memory database for development
- **Maven** - Dependency management

### Frontend
- **React 18** - Frontend framework
- **React Router** - Client-side routing
- **Context API** - State management
- **Axios** - HTTP client
- **Modern CSS** - Styling with Flexbox/Grid
- **Font Awesome** - Icons

## 🏃‍♂️ Quick Start

### Option 1: One-Click Start (Recommended)
```bash
# Clone the repository
git clone https://github.com/Mukeshdhole2683/E-Commerce-Platform.git
cd E-Commerce-Platform

# Run the application (Windows)
start-full-application.bat

# Or run without Maven (if Maven not installed)
run-without-maven.bat
```

### Option 2: Manual Setup

#### Prerequisites
- Java 17 or higher
- Maven 3.6+ (optional - included in project)
- Node.js 16+ (for React development)

#### Backend Setup
```bash
# Using included Maven
./mvnw spring-boot:run

# Or with system Maven
mvn spring-boot:run
```

#### Frontend Development (Optional)
```bash
cd frontend
npm install
npm start
```

## 🌐 Access Points

- **Main Application**: http://localhost:8080
- **Frontend Interface**: http://localhost:8080/frontend
- **H2 Database Console**: http://localhost:8080/h2-console
- **API Documentation**: http://localhost:8080/api/status

## 👥 Demo Accounts

| Role | Email | Password |
|------|-------|----------|
| **Student** | alice.johnson@courseplatform.com | student123 |
| **Instructor** | john.doe@courseplatform.com | instructor123 |
| **Admin** | admin@courseplatform.com | admin123 |

## 📡 API Endpoints

### Authentication
```http
POST /api/auth/register    # User registration
POST /api/auth/login       # User login
```

### Courses
```http
GET  /api/courses/public           # Browse all courses
GET  /api/courses/{id}             # Get course details
POST /api/courses                  # Create course (instructor)
PUT  /api/courses/{id}             # Update course (instructor)
```

### Shopping Cart
```http
GET    /api/cart                   # Get user's cart
POST   /api/cart/add/{courseId}    # Add course to cart
DELETE /api/cart/remove/{courseId} # Remove from cart
POST   /api/cart/checkout          # Process purchase
```

### User Management
```http
GET /api/users/profile             # Get user profile
PUT /api/users/profile             # Update profile
GET /api/users/courses             # Get enrolled courses
```

## 🗄️ Database Schema

### Core Entities
- **User** - User accounts with roles
- **Course** - Course information and metadata
- **CartItem** - Shopping cart items
- **Order** - Purchase orders
- **Enrollment** - Course enrollments
- **Review** - Course reviews and ratings

### Database Access
- **URL**: `jdbc:h2:mem:coursedb`
- **Username**: `sa`
- **Password**: `password`

## 🏗️ Project Structure

```
src/
├── main/java/com/courseplatform/
│   ├── controller/          # REST controllers
│   ├── service/            # Business logic
│   ├── repository/         # Data access layer
│   ├── entity/            # JPA entities
│   ├── dto/               # Data transfer objects
│   ├── security/          # Security configuration
│   └── config/            # Application configuration
├── main/resources/
│   └── application.yml    # Application properties
└── test/                  # Unit tests

frontend/
├── src/
│   ├── components/        # React components
│   ├── pages/            # Page components
│   ├── services/         # API services
│   └── context/          # React context
└── public/               # Static assets
```

## 🔧 Configuration

### Application Properties
```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:h2:mem:coursedb
    username: sa
    password: password
  
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: true

jwt:
  secret: mySecretKey123456789012345678901234567890
  expiration: 86400000 # 24 hours
```

## 🚀 Deployment

### Local Development
```bash
# Start backend
mvn spring-boot:run

# Start frontend (optional)
cd frontend && npm start
```

### Production Build
```bash
# Build frontend
cd frontend && npm run build

# Package application
mvn clean package

# Run JAR
java -jar target/course-platform-1.0.0.jar
```

## 🧪 Testing

```bash
# Run backend tests
mvn test

# Test API endpoints
test-api.bat  # Windows
./test-api.ps1  # PowerShell
```

## 📱 Screenshots

### Home Page
Modern landing page with course showcase and user authentication.

### Course Catalog
Browse courses with filtering, search, and detailed information cards.

### Shopping Cart
Add courses to cart and proceed with purchase simulation.

### User Dashboard
Track enrolled courses, progress, and manage account settings.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- React team for the powerful frontend library
- Font Awesome for the beautiful icons
- H2 Database for the lightweight database solution

## 📞 Support

For support, email mukeshdhole2683@gmail.com or create an issue in this repository.

---

**Made with ❤️ by [Mukesh Dhole](https://github.com/Mukeshdhole2683)**