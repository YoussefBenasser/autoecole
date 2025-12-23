import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Booking } from '../models/models';

@Injectable({
    providedIn: 'root'
})
export class BookingService {
    private apiUrl = '/api/bookings';

    constructor(private http: HttpClient) { }

    getAllBookings(): Observable<Booking[]> {
        return this.http.get<Booking[]>(this.apiUrl);
    }

    getBookingById(id: number): Observable<Booking> {
        return this.http.get<Booking>(`${this.apiUrl}/${id}`);
    }

    getBookingsByStudentId(studentId: number): Observable<Booking[]> {
        return this.http.get<Booking[]>(`${this.apiUrl}/student/${studentId}`);
    }

    getBookingsByInstructorId(instructorId: number): Observable<Booking[]> {
        return this.http.get<Booking[]>(`${this.apiUrl}/instructor/${instructorId}`);
    }

    getUpcomingBookings(): Observable<Booking[]> {
        return this.http.get<Booking[]>(`${this.apiUrl}/upcoming`);
    }

    createBooking(booking: any): Observable<Booking> {
        return this.http.post<Booking>(this.apiUrl, booking);
    }

    updateBooking(id: number, booking: any): Observable<Booking> {
        return this.http.put<Booking>(`${this.apiUrl}/${id}`, booking);
    }

    cancelBooking(id: number, reason?: string): Observable<void> {
        let params = new HttpParams();
        if (reason) {
            params = params.set('reason', reason);
        }
        return this.http.put<void>(`${this.apiUrl}/${id}/cancel`, null, { params });
    }

    deleteBooking(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }
}
