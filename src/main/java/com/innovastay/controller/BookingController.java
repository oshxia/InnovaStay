package com.innovastay.controller;

import com.innovastay.entity.Booking;
import com.innovastay.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {
    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @GetMapping
    public List<Booking> getAll() { return service.getBookings(); }

    @PostMapping
    public boolean create(@RequestBody Booking booking) {
        return service.createBooking(booking);
    }

    @PutMapping("/{id}/cancel")
    public void cancel(@PathVariable Integer id) {
        service.cancelBooking(id); // ✅ now matches service
    }
}
