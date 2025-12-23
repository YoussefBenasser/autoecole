export interface User {
    id: number;
    username: string;
    email: string;
    firstName: string;
    lastName: string;
    phone?: string;
    roles: string[];
}

export interface LoginRequest {
    username: string;
    password: string;
}

export interface LoginResponse {
    token: string;
    type: string;
    id: number;
    username: string;
    email: string;
    roles: string[];
}

export interface RegisterRequest {
    username: string;
    email: string;
    password: string;
    firstName: string;
    lastName: string;
    phone?: string;
    role: string;
}

export interface Student {
    id: number;
    userId: number;
    username: string;
    firstName: string;
    lastName: string;
    email: string;
    phone?: string;
    licenseType: string;
    registrationDate: string;
    status: string;
    dateOfBirth?: string;
    address?: string;
    emergencyContact?: string;
    emergencyPhone?: string;
    theoryHoursCompleted: number;
    drivingHoursCompleted: number;
    theoryExamPassed: boolean;
    drivingExamPassed: boolean;
    createdAt: string;
}

export interface Instructor {
    id: number;
    userId: number;
    username: string;
    firstName: string;
    lastName: string;
    email: string;
    phone?: string;
    specialization?: string;
    hireDate?: string;
    status: string;
    licenseNumber?: string;
    yearsOfExperience?: number;
    qualifications?: string;
    hourlyRate?: number;
    maxStudentsPerDay: number;
    createdAt: string;
}

export interface Vehicle {
    id: number;
    registrationNumber: string;
    brand: string;
    model: string;
    yearOfManufacture?: number;
    type: string;
    status: string;
    color?: string;
    transmissionType?: string;
    fuelType?: string;
    currentMileage?: number;
    lastMaintenanceDate?: string;
    nextMaintenanceDate?: string;
    insuranceExpiry?: string;
    notes?: string;
    createdAt: string;
}

export interface Booking {
    id: number;
    studentId: number;
    studentName: string;
    instructorId: number;
    instructorName: string;
    vehicleId?: number;
    vehicleInfo?: string;
    lessonId: number;
    lessonName: string;
    lessonType: string;
    scheduledStartTime: string;
    scheduledEndTime: string;
    actualStartTime?: string;
    actualEndTime?: string;
    status: string;
    notes?: string;
    cancellationReason?: string;
    createdAt: string;
}

export interface Lesson {
    id: number;
    lessonType: string;
    name: string;
    description?: string;
    duration: number;
    price: number;
    requiresVehicle: boolean;
}
