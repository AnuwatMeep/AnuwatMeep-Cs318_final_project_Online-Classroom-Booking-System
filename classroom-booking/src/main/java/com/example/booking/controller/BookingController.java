package com.example.booking.controller;

import com.example.booking.model.Booking;
import com.example.booking.model.Room;
import com.example.booking.model.User;
import com.example.booking.service.BookingService;
import com.example.booking.service.RoomService;
import com.example.booking.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private RoomService roomService;

    @Autowired
    private UserService userService;

    @GetMapping("/book/{roomId}")
    public String showBookingForm(@PathVariable String roomId, Model model) {
        Room room = roomService.getRoomById(roomId).orElseThrow(() -> new RuntimeException("Room not found"));
        model.addAttribute("room", room);
        return "booking-form";
    }

    @PostMapping("/create")
    public String createBooking(@RequestParam String roomId,
                                @RequestParam String startTime,
                                @RequestParam String endTime,
                                @AuthenticationPrincipal UserDetails userDetails) {
        
        User user = userService.findByUsername(userDetails.getUsername()).orElseThrow();
        Room room = roomService.getRoomById(roomId).orElseThrow();

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setRoom(room);
        booking.setStartTime(LocalDateTime.parse(startTime));
        booking.setEndTime(LocalDateTime.parse(endTime));

        try {
            bookingService.createBooking(booking);
            return "redirect:/booking/history?success";
        } catch (Exception e) {
            return "redirect:/booking/book/" + roomId + "?error=" + e.getMessage();
        }
    }

    @GetMapping("/history")
    public String myHistory(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername()).orElseThrow();
        model.addAttribute("bookings", bookingService.getUserHistory(user));
        return "my-history";
    }
}
