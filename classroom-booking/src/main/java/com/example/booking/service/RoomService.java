package com.example.booking.service;

import com.example.booking.model.Room;
import com.example.booking.repository.RoomRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @PostConstruct
    public void initRooms() {
        if (roomRepository.count() == 0) {
            List<Room> rooms = new ArrayList<>();
            for (int i = 1; i <= 10; i++) {
                Room room = new Room();
                room.setRoomNumber("10" + (i - 1)); // 100 - 109
                if (i == 10)
                    room.setRoomNumber("110");
                else
                    room.setRoomNumber("10" + i);

                room.setCapacity(30 + (i * 2));
                room.setEquipment(List.of("Projector", "Whiteboard", "Computer"));
                room.setAvailable(true);
                rooms.add(room);
            }
            roomRepository.saveAll(rooms);
        }
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Optional<Room> getRoomById(String id) {
        return roomRepository.findById(id);
    }

    public Room saveRoom(Room room) {
        return roomRepository.save(room);
    }

    public void deleteRoom(String id) {
        roomRepository.deleteById(id);
    }
}
