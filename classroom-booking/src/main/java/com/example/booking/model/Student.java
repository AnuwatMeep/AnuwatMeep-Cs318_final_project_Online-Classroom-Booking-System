package com.example.booking.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.TypeAlias;

@Data
@EqualsAndHashCode(callSuper = true)
@TypeAlias("student")
public class Student extends User {
    private String studentId;
    
    public Student() {
        this.setRole(Role.STUDENT);
    }
}
