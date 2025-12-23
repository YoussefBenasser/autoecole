import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
    selector: 'app-unauthorized',
    standalone: true,
    imports: [CommonModule],
    template: `
    <div class="unauthorized-container">
      <div class="unauthorized-card">
        <div class="icon">🚫</div>
        <h1>Access Denied</h1>
        <p>You don't have permission to access this resource.</p>
        <button (click)="goBack()" class="btn btn-primary">
          Go Back to Dashboard
        </button>
      </div>
    </div>
  `,
    styles: [`
    .unauthorized-container {
      display: flex;
      justify-content: center;
      align-items: center;
      min-height: 100vh;
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    }

    .unauthorized-card {
      background: white;
      border-radius: var(--radius-lg);
      padding: var(--spacing-2xl);
      text-align: center;
      box-shadow: var(--shadow-xl);
      max-width: 500px;
    }

    .icon {
      font-size: 5rem;
      margin-bottom: var(--spacing-lg);
    }

    h1 {
      color: var(--error);
      margin-bottom: var(--spacing-md);
    }

    p {
      color: var(--text-secondary);
      margin-bottom: var(--spacing-xl);
    }
  `]
})
export class UnauthorizedComponent {
    constructor(private router: Router) { }

    goBack(): void {
        this.router.navigate(['/dashboard']);
    }
}
