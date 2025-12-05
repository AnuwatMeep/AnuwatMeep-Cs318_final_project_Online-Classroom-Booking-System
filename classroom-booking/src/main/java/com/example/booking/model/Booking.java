package com.example.booking.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "bookings")
public class Booking {
    @Id
    private String id;

    @DBRef
    private User user; // Composition: Booking has a User

    @DBRef
    private Room room; // Composition: Booking has a Room

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    
    private BookingStatus status;
}
