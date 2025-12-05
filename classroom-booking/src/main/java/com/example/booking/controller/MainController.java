package com.example.booking.controller;

import com.example.booking.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @Autowired
    private RoomService roomService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("rooms", roomService.getAllRooms());
        return "index";
    }
}
