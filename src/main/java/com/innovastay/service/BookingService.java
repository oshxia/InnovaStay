package com.innovastay.service;

import com.innovastay.entity.Booking;
import com.innovastay.entity.Room;
import com.innovastay.repository.BookingRepository;
import com.innovastay.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookingRepo;
    private final RoomRepository roomRepo;

    public BookingService(BookingRepository bookingRepo, RoomRepository roomRepo) {
        this.bookingRepo = bookingRepo;
        this.roomRepo = roomRepo;
    }

    public List<Booking> getBookings() {
        return bookingRepo.findAll();
    }

    public boolean createBooking(Booking booking) {
        Room room = booking.getRoom();
        if (room == null || !room.isAvailable()) {
            return false; // prevent overbooking
        }
        if (booking.getStartDate().isAfter(booking.getEndDate())) {
            throw new IllegalArgumentException("Start date must be before end date");
        }

        booking.confirm();
        room.updateAvailability(false);
        roomRepo.save(room);
        bookingRepo.save(booking);
        return true;
    }

    // ✅ Fix: add cancelBooking(Integer) method
    public void cancelBooking(Integer bookingId) {
        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));

        booking.cancel();
        Room room = booking.getRoom();
        room.setAvailable(true);
        roomRepo.save(room);

        bookingRepo.save(booking);
    }
}
