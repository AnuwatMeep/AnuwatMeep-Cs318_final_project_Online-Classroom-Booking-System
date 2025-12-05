package com.example.booking.controller;

import com.example.booking.model.Room;
import com.example.booking.service.BookingService;
import com.example.booking.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private RoomService roomService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("pendingBookings", bookingService.getPendingBookings());
        model.addAttribute("allBookings", bookingService.getAllBookings());
        return "admin-dashboard";
    }

    @PostMapping("/approve")
    public String handleApproval(@RequestParam String bookingId, @RequestParam String action) {
        if ("APPROVE".equalsIgnoreCase(action)) {
            bookingService.approveBooking(bookingId);
        } else if ("REJECT".equalsIgnoreCase(action)) {
            bookingService.rejectBooking(bookingId);
        }
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/delete")
    public String deleteBooking(@RequestParam String bookingId) {
        bookingService.deleteBooking(bookingId);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/rooms")
    public String manageRooms(Model model) {
        model.addAttribute("rooms", roomService.getAllRooms());
        return "room-management";
    }

    @PostMapping("/rooms/update")
    public String updateRoom(@ModelAttribute Room room, @RequestParam String equipmentString) {
        List<String> equipment = Arrays.stream(equipmentString.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
        room.setEquipment(equipment);
        roomService.saveRoom(room);
        return "redirect:/admin/rooms";
    }

    @PostMapping("/rooms/add")
    public String addRoom(@ModelAttribute Room room, @RequestParam String equipmentString) {
        List<String> equipment = Arrays.stream(equipmentString.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
        room.setEquipment(equipment);
        roomService.saveRoom(room);
        return "redirect:/admin/rooms";
    }

    @PostMapping("/rooms/delete")
    public String deleteRoom(@RequestParam String id) {
        roomService.deleteRoom(id);
        return "redirect:/admin/rooms";
    }
}
