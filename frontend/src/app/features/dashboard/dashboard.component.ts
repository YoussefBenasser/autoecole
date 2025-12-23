import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';
import { StudentService } from '../../core/services/student.service';
import { VehicleService } from '../../core/services/vehicle.service';
import { BookingService } from '../../core/services/booking.service';
import { Booking, Student, Vehicle } from '../../core/models/models';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="dashboard-container">
      <nav class="navbar">
        <div class="navbar-brand">
          <h2>🚗 Auto-École Platform</h2>
        </div>
        <div class="navbar-menu">
          <button (click)="navigateTo('/students')" class="nav-link" *ngIf="isAdminOrInstructor()">
            Students
          </button>
          <button (click)="navigateTo('/vehicles')" class="nav-link">
            Vehicles
          </button>
          <button (click)="navigateTo('/bookings')" class="nav-link">
            Bookings
          </button>
          <button (click)="logout()" class="btn btn-secondary">
            Logout
          </button>
        </div>
      </nav>

      <div class="container">
        <div class="welcome-section">
          <h1>Welcome, {{ currentUser?.username }}!</h1>
          <p class="role-badge badge badge-info">{{ getUserRole() }}</p>
        </div>

        <div class="stats-grid">
          <div class="stat-card">
            <div class="stat-icon">👥</div>
            <div class="stat-content">
              <h3>{{ stats.totalStudents }}</h3>
              <p>Total Students</p>
            </div>
          </div>

          <div class="stat-card">
            <div class="stat-icon">🚗</div>
            <div class="stat-content">
              <h3>{{ stats.totalVehicles }}</h3>
              <p>Total Vehicles</p>
            </div>
          </div>

          <div class="stat-card">
            <div class="stat-icon">📅</div>
            <div class="stat-content">
              <h3>{{ stats.upcomingBookings }}</h3>
              <p>Upcoming Sessions</p>
            </div>
          </div>

          <div class="stat-card">
            <div class="stat-icon">✅</div>
            <div class="stat-content">
              <h3>{{ stats.activeStudents }}</h3>
              <p>Active Students</p>
            </div>
          </div>
        </div>

        <div class="quick-actions">
          <h2>Quick Actions</h2>
          <div class="action-grid">
            <button (click)="navigateTo('/students')" class="action-card" *ngIf="isAdminOrInstructor()">
              <span class="action-icon">👥</span>
              <span>Manage Students</span>
            </button>
            <button (click)="navigateTo('/vehicles')" class="action-card">
              <span class="action-icon">🚗</span>
              <span>Manage Vehicles</span>
            </button>
            <button (click)="navigateTo('/bookings')" class="action-card">
              <span class="action-icon">📅</span>
              <span>View Bookings</span>
            </button>
          </div>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .dashboard-container {
      min-height: 100vh;
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    }

    .navbar {
      background: rgba(255, 255, 255, 0.95);
      backdrop-filter: blur(10px);
      padding: var(--spacing-lg) var(--spacing-xl);
      display: flex;
      justify-content: space-between;
      align-items: center;
      box-shadow: var(--shadow-md);
    }

    .navbar-brand h2 {
      color: var(--primary-color);
      margin: 0;
    }

    .navbar-menu {
      display: flex;
      gap: var(--spacing-md);
      align-items: center;
    }

    .nav-link {
      background: none;
      border: none;
      color: var(--text-primary);
      font-size: 1rem;
      font-weight: 500;
      cursor: pointer;
      padding: var(--spacing-sm) var(--spacing-md);
      border-radius: var(--radius-md);
      transition: all 0.3s ease;
    }

    .nav-link:hover {
      background-color: var(--bg-primary);
      color: var(--primary-color);
    }

    .welcome-section {
      text-align: center;
      padding: var(--spacing-2xl) 0;
      color: white;
    }

    .welcome-section h1 {
      font-size: 2.5rem;
      margin-bottom: var(--spacing-md);
    }

    .role-badge {
      font-size: 1rem;
      padding: var(--spacing-sm) var(--spacing-lg);
    }

    .stats-grid {
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
      gap: var(--spacing-lg);
      margin-bottom: var(--spacing-2xl);
    }

    .stat-card {
      background: white;
      border-radius: var(--radius-lg);
      padding: var(--spacing-xl);
      display: flex;
      align-items: center;
      gap: var(--spacing-lg);
      box-shadow: var(--shadow-lg);
      transition: transform 0.3s ease;
    }

    .stat-card:hover {
      transform: translateY(-5px);
    }

    .stat-icon {
      font-size: 3rem;
    }

    .stat-content h3 {
      font-size: 2rem;
      color: var(--primary-color);
      margin-bottom: var(--spacing-xs);
    }

    .stat-content p {
      color: var(--text-secondary);
      margin: 0;
    }

    .quick-actions {
      background: white;
      border-radius: var(--radius-lg);
      padding: var(--spacing-xl);
      box-shadow: var(--shadow-lg);
    }

    .quick-actions h2 {
      color: var(--primary-color);
      margin-bottom: var(--spacing-lg);
    }

    .action-grid {
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
      gap: var(--spacing-lg);
    }

    .action-card {
      background: linear-gradient(135deg, var(--primary-color), var(--secondary-color));
      color: white;
      border: none;
      border-radius: var(--radius-lg);
      padding: var(--spacing-xl);
      display: flex;
      flex-direction: column;
      align-items: center;
      gap: var(--spacing-md);
      cursor: pointer;
      transition: all 0.3s ease;
      box-shadow: var(--shadow-md);
    }

    .action-card:hover {
      transform: translateY(-5px);
      box-shadow: var(--shadow-xl);
    }

    .action-icon {
      font-size: 2.5rem;
    }

    .action-card span:last-child {
      font-size: 1.1rem;
      font-weight: 500;
    }
  `]
})
export class DashboardComponent implements OnInit {
  currentUser: any;
  stats = {
    totalStudents: 0,
    totalVehicles: 0,
    upcomingBookings: 0,
    activeStudents: 0
  };

  constructor(
    private authService: AuthService,
    private studentService: StudentService,
    private vehicleService: VehicleService,
    private bookingService: BookingService,
    private router: Router
  ) {
    this.currentUser = this.authService.currentUserValue;
  }

  ngOnInit(): void {
    this.loadStats();
  }

  loadStats(): void {
    this.studentService.getAllStudents().subscribe({
      next: (students: Student[]) => {
        this.stats.totalStudents = students.length;
        this.stats.activeStudents = students.filter(s => s.status === 'ACTIVE').length;
      }
    });

    this.vehicleService.getAllVehicles().subscribe({
      next: (vehicles: Vehicle[]) => {
        this.stats.totalVehicles = vehicles.length;
      }
    });

    this.bookingService.getUpcomingBookings().subscribe({
      next: (bookings: Booking[]) => {
        this.stats.upcomingBookings = bookings.length;
      }
    });
  }

  getUserRole(): string {
    if (this.authService.isAdmin()) return 'Administrator';
    if (this.authService.isInstructor()) return 'Instructor';
    if (this.authService.isStudent()) return 'Student';
    return 'User';
  }

  isAdminOrInstructor(): boolean {
    return this.authService.isAdmin() || this.authService.isInstructor();
  }

  navigateTo(path: string): void {
    this.router.navigate([path]);
  }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}
