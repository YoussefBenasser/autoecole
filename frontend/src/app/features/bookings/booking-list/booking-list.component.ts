import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { BookingService } from '../../../core/services/booking.service';
import { Booking } from '../../../core/models/models';

@Component({
    selector: 'app-booking-list',
    standalone: true,
    imports: [CommonModule],
    template: `
    <div class="page-container">
      <div class="container">
        <div class="page-header">
          <h1>Bookings Management</h1>
          <button (click)="goBack()" class="btn btn-secondary">← Back to Dashboard</button>
        </div>

        <div class="card">
          <div class="card-header">
            <h3>All Bookings</h3>
          </div>

          <div *ngIf="loading" class="loading">
            <div class="spinner"></div>
            <p>Loading bookings...</p>
          </div>

          <table *ngIf="!loading && bookings.length > 0" class="table">
            <thead>
              <tr>
                <th>Student</th>
                <th>Instructor</th>
                <th>Lesson</th>
                <th>Vehicle</th>
                <th>Scheduled Time</th>
                <th>Status</th>
              </tr>
            </thead>
            <tbody>
              <tr *ngFor="let booking of bookings">
                <td>{{ booking.studentName }}</td>
                <td>{{ booking.instructorName }}</td>
                <td>
                  <div>{{ booking.lessonName }}</div>
                  <small class="text-secondary">{{ booking.lessonType }}</small>
                </td>
                <td>{{ booking.vehicleInfo || 'N/A' }}</td>
                <td>
                  <div>{{ booking.scheduledStartTime | date:'short' }}</div>
                  <small class="text-secondary">to {{ booking.scheduledEndTime | date:'shortTime' }}</small>
                </td>
                <td>
                  <span class="badge" [ngClass]="{
                    'badge-info': booking.status === 'SCHEDULED',
                    'badge-success': booking.status === 'COMPLETED',
                    'badge-warning': booking.status === 'IN_PROGRESS',
                    'badge-error': booking.status === 'CANCELLED'
                  }">
                    {{ booking.status }}
                  </span>
                </td>
              </tr>
            </tbody>
          </table>

          <div *ngIf="!loading && bookings.length === 0" class="empty-state">
            <p>No bookings found</p>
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

    .text-secondary {
      color: var(--text-secondary);
      font-size: 0.875rem;
    }
  `]
})
export class BookingListComponent implements OnInit {
    bookings: Booking[] = [];
    loading = true;

    constructor(
        private bookingService: BookingService,
        private router: Router
    ) { }

    ngOnInit(): void {
        this.loadBookings();
    }

    loadBookings(): void {
        this.bookingService.getAllBookings().subscribe({
            next: (data) => {
                this.bookings = data;
                this.loading = false;
            },
            error: (error) => {
                console.error('Error loading bookings:', error);
                this.loading = false;
            }
        });
    }

    goBack(): void {
        this.router.navigate(['/dashboard']);
    }
}
