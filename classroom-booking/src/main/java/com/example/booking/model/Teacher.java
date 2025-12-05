package com.example.booking.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.TypeAlias;

@Data
@EqualsAndHashCode(callSuper = true)
@TypeAlias("teacher")
public class Teacher extends User {
    private String department;

    public Teacher() {
        this.setRole(Role.TEACHER);
    }
}
