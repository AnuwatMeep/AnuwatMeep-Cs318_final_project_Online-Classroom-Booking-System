package com.example.booking.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.TypeAlias;

@Data
@EqualsAndHashCode(callSuper = true)
@TypeAlias("admin")
public class Admin extends User {
    
    public Admin() {
        this.setRole(Role.ADMIN);
    }
}
