package com.example.booking.service;

import com.example.booking.model.Booking;
import com.example.booking.model.BookingStatus;
import com.example.booking.model.User;
import com.example.booking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private org.springframework.messaging.simp.SimpMessagingTemplate messagingTemplate;

    public Booking createBooking(Booking booking) {
        // Check if start time is in the past
        if (booking.getStartTime().isBefore(java.time.LocalDateTime.now())) {
            throw new RuntimeException("Cannot book for a past date/time.");
        }

        // Check for conflicts
        List<Booking> conflicts = bookingRepository.findByRoomIdAndStartTimeLessThanAndEndTimeGreaterThan(
                booking.getRoom().getId(),
                booking.getEndTime(),
                booking.getStartTime());

        // Filter out REJECTED bookings from conflict check
        boolean hasConflict = conflicts.stream()
                .anyMatch(b -> b.getStatus() != BookingStatus.REJECTED);

        if (hasConflict) {
            throw new RuntimeException("Room is already booked for this time slot.");
        }

        booking.setStatus(BookingStatus.PENDING);
        Booking savedBooking = bookingRepository.save(booking);
        messagingTemplate.convertAndSend("/topic/admin/bookings", "New Booking Created");
        return savedBooking;
    }

    public List<Booking> getUserHistory(User user) {
        return bookingRepository.findByUser(user);
    }

    public List<Booking> getPendingBookings() {
        return bookingRepository.findByStatus(BookingStatus.PENDING);
    }

    public void approveBooking(String bookingId) {
        Optional<Booking> booking = bookingRepository.findById(bookingId);
        booking.ifPresent(b -> {
            b.setStatus(BookingStatus.APPROVED);
            bookingRepository.save(b);
            messagingTemplate.convertAndSend("/topic/user/bookings", "Booking Approved");
            messagingTemplate.convertAndSend("/topic/admin/bookings", "Booking Approved");
        });
    }

    public void rejectBooking(String bookingId) {
        Optional<Booking> booking = bookingRepository.findById(bookingId);
        booking.ifPresent(b -> {
            b.setStatus(BookingStatus.REJECTED);
            bookingRepository.save(b);
            messagingTemplate.convertAndSend("/topic/user/bookings", "Booking Rejected");
            messagingTemplate.convertAndSend("/topic/admin/bookings", "Booking Rejected");
        });
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll(org.springframework.data.domain.Sort
                .by(org.springframework.data.domain.Sort.Direction.DESC, "startTime"));
    }

    public void deleteBooking(String bookingId) {
        bookingRepository.deleteById(bookingId);
        messagingTemplate.convertAndSend("/topic/admin/bookings", "Booking Deleted");
    }
}
