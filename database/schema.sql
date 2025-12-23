# Database Schema for Auto-École Management Platform

This SQL script creates the complete database schema for the driving school management system.

## PostgreSQL Schema

```sql
-- Create database
CREATE DATABASE autoecole_db;

-- Connect to the database
\c autoecole_db;

-- Users table
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    phone VARCHAR(20),
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Roles table
CREATE TABLE roles (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(20) NOT NULL UNIQUE,
    description VARCHAR(200)
);

-- User-Roles junction table
CREATE TABLE user_roles (
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    role_id BIGINT NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
    PRIMARY KEY (user_id, role_id)
);

-- Students table
CREATE TABLE students (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE REFERENCES users(id) ON DELETE CASCADE,
    license_type VARCHAR(10),
    registration_date DATE,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    date_of_birth DATE,
    address VARCHAR(500),
    emergency_contact VARCHAR(100),
    emergency_phone VARCHAR(20),
    theory_hours_completed INTEGER DEFAULT 0,
    driving_hours_completed INTEGER DEFAULT 0,
    theory_exam_passed BOOLEAN DEFAULT FALSE,
    driving_exam_passed BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Instructors table
CREATE TABLE instructors (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE REFERENCES users(id) ON DELETE CASCADE,
    specialization VARCHAR(100),
    hire_date DATE,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    license_number VARCHAR(50),
    years_of_experience INTEGER,
    qualifications VARCHAR(500),
    hourly_rate DECIMAL(10, 2),
    max_students_per_day INTEGER DEFAULT 8,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Vehicles table
CREATE TABLE vehicles (
    id BIGSERIAL PRIMARY KEY,
    registration_number VARCHAR(20) NOT NULL UNIQUE,
    brand VARCHAR(50) NOT NULL,
    model VARCHAR(50) NOT NULL,
    year_of_manufacture INTEGER,
    type VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE',
    color VARCHAR(20),
    transmission_type VARCHAR(20),
    fuel_type VARCHAR(20),
    current_mileage INTEGER,
    last_maintenance_date DATE,
    next_maintenance_date DATE,
    insurance_expiry DATE,
    notes VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Lessons table
CREATE TABLE lessons (
    id BIGSERIAL PRIMARY KEY,
    lesson_type VARCHAR(20) NOT NULL,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    duration INTEGER NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    requires_vehicle BOOLEAN DEFAULT FALSE
);

-- Bookings table
CREATE TABLE bookings (
    id BIGSERIAL PRIMARY KEY,
    student_id BIGINT NOT NULL REFERENCES students(id) ON DELETE CASCADE,
    instructor_id BIGINT NOT NULL REFERENCES instructors(id) ON DELETE CASCADE,
    vehicle_id BIGINT REFERENCES vehicles(id) ON DELETE SET NULL,
    lesson_id BIGINT NOT NULL REFERENCES lessons(id) ON DELETE CASCADE,
    scheduled_start_time TIMESTAMP NOT NULL,
    scheduled_end_time TIMESTAMP NOT NULL,
    actual_start_time TIMESTAMP,
    actual_end_time TIMESTAMP,
    status VARCHAR(20) NOT NULL DEFAULT 'SCHEDULED',
    notes VARCHAR(500),
    cancellation_reason VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Progress table
CREATE TABLE progress (
    id BIGSERIAL PRIMARY KEY,
    student_id BIGINT NOT NULL REFERENCES students(id) ON DELETE CASCADE,
    instructor_id BIGINT NOT NULL REFERENCES instructors(id) ON DELETE CASCADE,
    lesson_id BIGINT NOT NULL REFERENCES lessons(id) ON DELETE CASCADE,
    completion_date DATE NOT NULL,
    score INTEGER NOT NULL,
    performance_level VARCHAR(20) NOT NULL,
    instructor_notes VARCHAR(1000),
    areas_of_improvement VARCHAR(500),
    strengths VARCHAR(500),
    hours_logged DECIMAL(5, 2),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Notifications table
CREATE TABLE notifications (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    message VARCHAR(500) NOT NULL,
    type VARCHAR(20) NOT NULL,
    is_read BOOLEAN NOT NULL DEFAULT FALSE,
    read_at TIMESTAMP,
    related_entity_type VARCHAR(50),
    related_entity_id BIGINT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Create indexes for better query performance
CREATE INDEX idx_users_username ON users(username);
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_students_user_id ON students(user_id);
CREATE INDEX idx_students_status ON students(status);
CREATE INDEX idx_instructors_user_id ON instructors(user_id);
CREATE INDEX idx_instructors_status ON instructors(status);
CREATE INDEX idx_vehicles_status ON vehicles(status);
CREATE INDEX idx_bookings_student_id ON bookings(student_id);
CREATE INDEX idx_bookings_instructor_id ON bookings(instructor_id);
CREATE INDEX idx_bookings_scheduled_start ON bookings(scheduled_start_time);
CREATE INDEX idx_bookings_status ON bookings(status);
CREATE INDEX idx_progress_student_id ON progress(student_id);
CREATE INDEX idx_notifications_user_id ON notifications(user_id);
CREATE INDEX idx_notifications_is_read ON notifications(is_read);

-- Insert default roles
INSERT INTO roles (name, description) VALUES
    ('ROLE_ADMIN', 'Administrator with full system access'),
    ('ROLE_INSTRUCTOR', 'Driving instructor'),
    ('ROLE_STUDENT', 'Driving school student');

-- Insert sample lessons
INSERT INTO lessons (lesson_type, name, description, duration, price, requires_vehicle) VALUES
    ('THEORY', 'Highway Code Theory', 'Learn traffic rules and road signs', 60, 25.00, FALSE),
    ('THEORY', 'Advanced Theory', 'Advanced driving theory and safety', 90, 35.00, FALSE),
    ('PRACTICAL_DRIVING', 'Basic Driving Skills', 'Introduction to vehicle control and basic maneuvers', 60, 45.00, TRUE),
    ('PRACTICAL_DRIVING', 'City Driving', 'Driving in urban environments', 90, 55.00, TRUE),
    ('PRACTICAL_DRIVING', 'Highway Driving', 'Highway and motorway driving skills', 120, 65.00, TRUE),
    ('SIMULATION', 'Driving Simulator', 'Practice driving in simulated environments', 60, 30.00, FALSE),
    ('EXAM_PREPARATION', 'Theory Exam Prep', 'Preparation for theory examination', 90, 40.00, FALSE),
    ('EXAM_PREPARATION', 'Practical Exam Prep', 'Preparation for practical driving test', 120, 70.00, TRUE);
```

## Notes

- All timestamps use the server's current time
- Foreign keys are set up with appropriate CASCADE and SET NULL actions
- Indexes are created on frequently queried columns
- Default roles and sample lessons are pre-populated
- The schema supports PostgreSQL-specific features like BIGSERIAL

## Initial Setup

To set up the database:

1. Install PostgreSQL
2. Run this SQL script
3. Update the `application.yml` file with your database credentials
4. Spring Boot will handle any additional schema updates via Hibernate
