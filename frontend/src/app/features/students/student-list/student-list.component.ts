import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { StudentService } from '../../../core/services/student.service';
import { Student } from '../../../core/models/models';

@Component({
    selector: 'app-student-list',
    standalone: true,
    imports: [CommonModule],
    template: `
    <div class="page-container">
      <div class="container">
        <div class="page-header">
          <h1>Students Management</h1>
          <button (click)="goBack()" class="btn btn-secondary">← Back to Dashboard</button>
        </div>

        <div class="card">
          <div class="card-header">
            <h3>All Students</h3>
          </div>

          <div *ngIf="loading" class="loading">
            <div class="spinner"></div>
            <p>Loading students...</p>
          </div>

          <table *ngIf="!loading && students.length > 0" class="table">
            <thead>
              <tr>
                <th>Name</th>
                <th>Email</th>
                <th>License Type</th>
                <th>Status</th>
                <th>Theory Hours</th>
                <th>Driving Hours</th>
                <th>Registration Date</th>
              </tr>
            </thead>
            <tbody>
              <tr *ngFor="let student of students">
                <td>{{ student.firstName }} {{ student.lastName }}</td>
                <td>{{ student.email }}</td>
                <td>{{ student.licenseType }}</td>
                <td>
                  <span class="badge" [ngClass]="{
                    'badge-success': student.status === 'ACTIVE',
                    'badge-warning': student.status === 'SUSPENDED',
                    'badge-info': student.status === 'GRADUATED'
                  }">
                    {{ student.status }}
                  </span>
                </td>
                <td>{{ student.theoryHoursCompleted }}</td>
                <td>{{ student.drivingHoursCompleted }}</td>
                <td>{{ student.registrationDate | date }}</td>
              </tr>
            </tbody>
          </table>

          <div *ngIf="!loading && students.length === 0" class="empty-state">
            <p>No students found</p>
          </div>
        </div>
      </div>
    </div>
  `,
    styles: [`
    .page-container {
      min-height: 100vh;
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      padding: var(--spacing-xl) 0;
    }

    .page-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: var(--spacing-xl);
      color: white;
    }

    .card-header {
      padding-bottom: var(--spacing-lg);
      border-bottom: 1px solid var(--border-color);
      margin-bottom: var(--spacing-lg);
    }

    .loading {
      text-align: center;
      padding: var(--spacing-2xl);
    }

    .loading .spinner {
      margin: 0 auto var(--spacing-md);
    }

    .empty-state {
      text-align: center;
      padding: var(--spacing-2xl);
      color: var(--text-secondary);
    }
  `]
})
export class StudentListComponent implements OnInit {
    students: Student[] = [];
    loading = true;

    constructor(
        private studentService: StudentService,
        private router: Router
    ) { }

    ngOnInit(): void {
        this.loadStudents();
    }

    loadStudents(): void {
        this.studentService.getAllStudents().subscribe({
            next: (data) => {
                this.students = data;
                this.loading = false;
            },
            error: (error) => {
                console.error('Error loading students:', error);
                this.loading = false;
            }
        });
    }

    goBack(): void {
        this.router.navigate(['/dashboard']);
    }
}
