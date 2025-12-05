package com.example.booking.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "users")
public abstract class User {
    @Id
    private String id;
    private String username;
    private String password;
    private Role role;
    
    // Common methods or logic can go here
}
