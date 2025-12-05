package com.example.booking.repository;

import com.example.booking.model.Booking;
import com.example.booking.model.BookingStatus;
import com.example.booking.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends MongoRepository<Booking, String> {
    List<Booking> findByUser(User user);

    List<Booking> findByStatus(BookingStatus status);

    // For conflict checking: find bookings for a room that overlap with the given
    // time range
    // (start < newEnd) AND (end > newStart)
    List<Booking> findByRoomIdAndStartTimeLessThanAndEndTimeGreaterThan(String roomId, LocalDateTime endTime,
            LocalDateTime startTime);
}
