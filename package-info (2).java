package com.klu.controller;

import com.klu.model.Booking;
import com.klu.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class BookingController {

    @Autowired
    private BookingService service;

    @PostMapping
    public Booking addBooking(@RequestBody Booking b) {
        return service.saveBooking(b);
    }

    @GetMapping
    public List<Booking> getAllBookings() {
        return service.getAllBookings();
    }

    @GetMapping("/{id}")
    public Booking getBooking(@PathVariable int id) {
        return service.getBookingById(id);
    }

    @GetMapping("/student/{email}")
    public List<Booking> getByStudentEmail(@PathVariable String email) {
        return service.getByStudentEmail(email);
    }

    @GetMapping("/counsellor/{name}")
    public List<Booking> getByCounsellorName(@PathVariable String name) {
        return service.getByCounsellorName(name);
    }

    @PutMapping("/{id}")
    public Booking updateBooking(@PathVariable int id, @RequestBody Booking b) {
        return service.updateBooking(id, b);
    }

    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable int id) {
        service.deleteBooking(id);
        return "Booking deleted successfully";
    }
}