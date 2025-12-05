package com.example.booking.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "rooms")
public class Room {
    @Id
    private String id;
    private String roomNumber;
    private int capacity;
    private List<String> equipment;
    private boolean available; // true = available, false = maintenance/unavailable

    // Encapsulation is handled by Lombok @Data (Getters/Setters)
    // But we can add custom logic if needed
}
