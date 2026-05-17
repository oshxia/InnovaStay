package com.innovastay.service;

import com.innovastay.entity.Room;
import com.innovastay.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {
    private final RoomRepository repo;

    public RoomService(RoomRepository repo) {
        this.repo = repo;
    }

    public boolean addRoom(Room room) {
        if (repo.findById(room.getRoomId()).isPresent()) {
            return false; // duplicate room ID
        }
        repo.save(room);
        return true;
    }

    public Room findRoomById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public List<Room> getRooms() {
        return repo.findAll();
    }
}
