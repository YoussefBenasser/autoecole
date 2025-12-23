# Auto-École Management Platform

A comprehensive full-stack web application for managing driving schools, built as a Final Year Project (PFE). This platform digitalizes and centralizes driving school operations with a SaaS-ready architecture.

## 🎯 Project Overview

This system provides complete management capabilities for driving schools including:
- Student enrollment and progress tracking
- Instructor management and scheduling
- Vehicle fleet management
- Lesson booking system with conflict detection
- Role-based access control (Admin, Instructor, Student)
- Real-time notifications and alerts

## 🏗️ Architecture

### Backend (Spring Boot)
- **Framework**: Spring Boot 3.2.1 with Java 17
- **Database**: PostgreSQL
- **Security**: JWT-based authentication with Spring Security
- **API**: RESTful API with role-based authorization
- **Documentation**: OpenAPI/Swagger UI

### Frontend (Angular)
- **Framework**: Angular 17 (standalone components)
- **Styling**: SCSS with modern design system
- **State Management**: RxJS with services
- **Routing**: Lazy loading with route guards

### Database
- **Type**: PostgreSQL (relational)
- **ORM**: Hibernate/JPA
- **Schema**: Fully normalized with proper relationships

## 📁 Project Structure

```
auto-ecole-platform/
├── backend/                 # Spring Boot application
│   ├── src/main/java/com/autoecole/
│   │   ├── entity/         # JPA entities
│   │   ├── repository/     # Data access layer
│   │   ├── service/        # Business logic
│   │   ├── controller/     # REST controllers
│   │   ├── dto/            # Data transfer objects
│   │   ├── security/       # JWT & authentication
│   │   ├── config/         # Configuration classes
│   │   └── exception/      # Exception handling
│   └── src/main/resources/
│       └── application.yml # Configuration
├── frontend/               # Angular application
│   └── src/app/
│       ├── core/          # Core services & guards
│       ├── features/      # Feature modules
│       └── shared/        # Shared components
├── database/              # SQL scripts
└── docker/                # Docker configuration
```

## 🚀 Getting Started

### Prerequisites

- **Java**: JDK 17 or higher
- **Node.js**: v18 or higher
- **PostgreSQL**: v14 or higher
- **Maven**: 3.8 or higher
- **npm**: 9 or higher

### Database Setup

1. Install PostgreSQL and create a database:
```sql
CREATE DATABASE autoecole_db;
```

2. Run the schema script:
```bash
cd database
psql -U postgres -d autoecole_db -f schema.sql
```

3. Update database credentials in `backend/src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/autoecole_db
    username: your_username
    password: your_password
```

### Backend Setup

1. Navigate to the backend directory:
```bash
cd backend
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

**API Documentation**: http://localhost:8080/swagger-ui.html

### Frontend Setup

1. Navigate to the frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm start
```

The frontend will start on `http://localhost:4200`

## 🔐 Default Credentials

After running the database schema, you need to create an admin user. You can do this by:

1. Start the backend application
2. Use the registration endpoint:

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "email": "admin@autoecole.com",
    "password": "admin123",
    "firstName": "Admin",
    "lastName": "User",
    "role": "ADMIN"
  }'
```

3. Login with:
   - **Username**: admin
   - **Password**: admin123

## 📊 Features

### Admin Features
- ✅ User management (create, update, delete)
- ✅ Student enrollment and management
- ✅ Instructor management
- ✅ Vehicle fleet management
- ✅ View all bookings and statistics
- ✅ Dashboard with analytics

### Instructor Features
- ✅ View assigned students
- ✅ Manage personal schedule
- ✅ Update student progress
- ✅ View upcoming sessions

### Student Features
- ✅ View personal progress
- ✅ Book driving/theory lessons
- ✅ View upcoming sessions
- ✅ Cancel bookings

## 🔧 API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration

### Students
- `GET /api/students` - Get all students (Admin/Instructor)
- `GET /api/students/{id}` - Get student by ID
- `POST /api/students` - Create student (Admin)
- `PUT /api/students/{id}` - Update student (Admin)
- `DELETE /api/students/{id}` - Delete student (Admin)

### Vehicles
- `GET /api/vehicles` - Get all vehicles
- `GET /api/vehicles/{id}` - Get vehicle by ID
- `POST /api/vehicles` - Create vehicle (Admin)
- `PUT /api/vehicles/{id}` - Update vehicle (Admin)
- `DELETE /api/vehicles/{id}` - Delete vehicle (Admin)

### Bookings
- `GET /api/bookings` - Get all bookings
- `GET /api/bookings/student/{id}` - Get bookings by student
- `GET /api/bookings/instructor/{id}` - Get bookings by instructor
- `POST /api/bookings` - Create booking
- `PUT /api/bookings/{id}/cancel` - Cancel booking
- `DELETE /api/bookings/{id}` - Delete booking (Admin)

## 🐳 Docker Deployment

### Using Docker Compose

1. Navigate to the docker directory:
```bash
cd docker
```

2. Start all services:
```bash
docker-compose up --build
```

This will start:
- PostgreSQL database on port 5432
- Spring Boot backend on port 8080
- Angular frontend on port 80

Access the application at `http://localhost`

## 🧪 Testing

### Backend Tests
```bash
cd backend
mvn test
```

### Frontend Tests
```bash
cd frontend
npm test
```

## 📝 Development Guidelines

### Code Style
- **Backend**: Follow Java naming conventions and Spring Boot best practices
- **Frontend**: Follow Angular style guide and TypeScript conventions
- **Comments**: Document complex business logic and public APIs

### Git Workflow
1. Create feature branches from `main`
2. Use descriptive commit messages
3. Create pull requests for code review
4. Merge after approval

## 🔮 Future Enhancements

- [ ] Multi-tenant SaaS architecture
- [ ] Payment integration
- [ ] SMS/Email notifications
- [ ] Mobile application (React Native)
- [ ] Advanced reporting and analytics
- [ ] Calendar integration
- [ ] Document management (licenses, certificates)
- [ ] Online theory tests

## 📄 License

This project is developed as a Final Year Project (PFE) for academic purposes.

## 👥 Authors

- **Your Name** - Initial work - Auto-École Management Platform

## 🙏 Acknowledgments

- Spring Boot Documentation
- Angular Documentation
- PostgreSQL Documentation
- Stack Overflow Community

## 📞 Support

For questions or issues, please contact:
- Email: support@autoecole.com
- GitHub Issues: [Project Issues](https://github.com/yourusername/auto-ecole-platform/issues)

---

**Note**: This is a comprehensive driving school management system suitable for Final Year Project (PFE) defense. The architecture is scalable and ready for future SaaS multi-tenant evolution.
