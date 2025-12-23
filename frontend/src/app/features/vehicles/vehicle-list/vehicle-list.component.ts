import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { VehicleService } from '../../../core/services/vehicle.service';
import { Vehicle } from '../../../core/models/models';

@Component({
    selector: 'app-vehicle-list',
    standalone: true,
    imports: [CommonModule],
    template: `
    <div class="page-container">
      <div class="container">
        <div class="page-header">
          <h1>Vehicles Management</h1>
          <button (click)="goBack()" class="btn btn-secondary">← Back to Dashboard</button>
        </div>

        <div class="card">
          <div class="card-header">
            <h3>All Vehicles</h3>
          </div>

          <div *ngIf="loading" class="loading">
            <div class="spinner"></div>
            <p>Loading vehicles...</p>
          </div>

          <table *ngIf="!loading && vehicles.length > 0" class="table">
            <thead>
              <tr>
                <th>Registration</th>
                <th>Brand & Model</th>
                <th>Type</th>
                <th>Status</th>
                <th>Transmission</th>
                <th>Fuel Type</th>
                <th>Mileage</th>
              </tr>
            </thead>
            <tbody>
              <tr *ngFor="let vehicle of vehicles">
                <td><strong>{{ vehicle.registrationNumber }}</strong></td>
                <td>{{ vehicle.brand }} {{ vehicle.model }}</td>
                <td>{{ vehicle.type }}</td>
                <td>
                  <span class="badge" [ngClass]="{
                    'badge-success': vehicle.status === 'AVAILABLE',
                    'badge-warning': vehicle.status === 'IN_USE',
                    'badge-error': vehicle.status === 'MAINTENANCE'
                  }">
                    {{ vehicle.status }}
                  </span>
                </td>
                <td>{{ vehicle.transmissionType }}</td>
                <td>{{ vehicle.fuelType }}</td>
                <td>{{ vehicle.currentMileage }} km</td>
              </tr>
            </tbody>
          </table>

          <div *ngIf="!loading && vehicles.length === 0" class="empty-state">
            <p>No vehicles found</p>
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
export class VehicleListComponent implements OnInit {
    vehicles: Vehicle[] = [];
    loading = true;

    constructor(
        private vehicleService: VehicleService,
        private router: Router
    ) { }

    ngOnInit(): void {
        this.loadVehicles();
    }

    loadVehicles(): void {
        this.vehicleService.getAllVehicles().subscribe({
            next: (data) => {
                this.vehicles = data;
                this.loading = false;
            },
            error: (error) => {
                console.error('Error loading vehicles:', error);
                this.loading = false;
            }
        });
    }

    goBack(): void {
        this.router.navigate(['/dashboard']);
    }
}
