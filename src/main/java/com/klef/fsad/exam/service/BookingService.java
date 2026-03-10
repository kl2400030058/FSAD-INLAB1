package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.BookingClass;
import com.klef.fsad.exam.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    // Create a new booking
    public BookingClass createBooking(BookingClass booking) {
        if (bookingRepository.existsByStudentId(booking.getStudentId())) {
            throw new RuntimeException("Booking already exists for Student ID: " + booking.getStudentId());
        }
        booking.setStatus("CONFIRMED");
        return bookingRepository.save(booking);
    }

    // Get all bookings
    public List<BookingClass> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Get booking by ID
    public BookingClass getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with ID: " + id));
    }

    // Get booking by Student ID
    public BookingClass getBookingByStudentId(String studentId) {
        return bookingRepository.findByStudentId(studentId)
                .orElseThrow(() -> new RuntimeException("Booking not found for Student ID: " + studentId));
    }

    // Get bookings by status
    public List<BookingClass> getBookingsByStatus(String status) {
        return bookingRepository.findByStatus(status);
    }

    // Update booking
    public BookingClass updateBooking(Long id, BookingClass updatedBooking) {
        BookingClass existing = getBookingById(id);
        existing.setStudentName(updatedBooking.getStudentName());
        existing.setExamName(updatedBooking.getExamName());
        existing.setExamCenter(updatedBooking.getExamCenter());
        existing.setExamDate(updatedBooking.getExamDate());
        existing.setExamTime(updatedBooking.getExamTime());
        existing.setSeatNumber(updatedBooking.getSeatNumber());
        existing.setStatus(updatedBooking.getStatus());
        return bookingRepository.save(existing);
    }

    // Cancel booking
    public BookingClass cancelBooking(Long id) {
        BookingClass booking = getBookingById(id);
        booking.setStatus("CANCELLED");
        return bookingRepository.save(booking);
    }

    // Delete booking
    public String deleteBooking(Long id) {
        BookingClass booking = getBookingById(id);
        bookingRepository.delete(booking);
        return "Booking deleted successfully for ID: " + id;
    }
}
