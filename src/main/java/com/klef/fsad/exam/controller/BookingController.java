package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.BookingClass;
import com.klef.fsad.exam.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // POST - Create booking
    @PostMapping("/add")
    public ResponseEntity<?> createBooking(@RequestBody BookingClass booking) {
        try {
            BookingClass created = bookingService.createBooking(booking);
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // GET - All bookings
    @GetMapping("/all")
    public ResponseEntity<List<BookingClass>> getAllBookings() {
        return new ResponseEntity<>(bookingService.getAllBookings(), HttpStatus.OK);
    }

    // GET - Booking by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getBookingById(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(bookingService.getBookingById(id), HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // GET - Booking by Student ID
    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getBookingByStudentId(@PathVariable String studentId) {
        try {
            return new ResponseEntity<>(bookingService.getBookingByStudentId(studentId), HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // GET - Bookings by status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<BookingClass>> getBookingsByStatus(@PathVariable String status) {
        return new ResponseEntity<>(bookingService.getBookingsByStatus(status), HttpStatus.OK);
    }

    // PUT - Update booking
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateBooking(@PathVariable Long id, @RequestBody BookingClass booking) {
        try {
            return new ResponseEntity<>(bookingService.updateBooking(id, booking), HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // PUT - Cancel booking
    @PutMapping("/cancel/{id}")
    public ResponseEntity<?> cancelBooking(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(bookingService.cancelBooking(id), HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // DELETE - Delete booking
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteBooking(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(bookingService.deleteBooking(id), HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}
