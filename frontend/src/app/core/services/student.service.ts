import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Student } from '../models/models';

@Injectable({
    providedIn: 'root'
})
export class StudentService {
    private apiUrl = '/api/students';

    constructor(private http: HttpClient) { }

    getAllStudents(): Observable<Student[]> {
        return this.http.get<Student[]>(this.apiUrl);
    }

    getStudentById(id: number): Observable<Student> {
        return this.http.get<Student>(`${this.apiUrl}/${id}`);
    }

    getStudentByUserId(userId: number): Observable<Student> {
        return this.http.get<Student>(`${this.apiUrl}/user/${userId}`);
    }

    searchStudents(term: string): Observable<Student[]> {
        return this.http.get<Student[]>(`${this.apiUrl}/search?term=${term}`);
    }

    getStudentsByStatus(status: string): Observable<Student[]> {
        return this.http.get<Student[]>(`${this.apiUrl}/status/${status}`);
    }

    createStudent(student: any): Observable<Student> {
        return this.http.post<Student>(this.apiUrl, student);
    }

    updateStudent(id: number, student: any): Observable<Student> {
        return this.http.put<Student>(`${this.apiUrl}/${id}`, student);
    }

    deleteStudent(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }
}
