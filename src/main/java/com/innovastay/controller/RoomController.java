package com.innovastay.controller;

import com.innovastay.entity.Room;
import com.innovastay.service.RoomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {
    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }

    @GetMapping
    public List<Room> getAll() { return service.getRooms(); }

    @PostMapping
    public boolean addRoom(@RequestBody Room room) {
        return service.addRoom(room);
    }

    @GetMapping("/{id}")
    public Room findRoom(@PathVariable Integer id) {
        return service.findRoomById(id);
    }
}
