package com.shree.service;

import com.shree.enitiy.Room;
import com.shree.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomServiceImpl implements RoomService{

    @Autowired
    private RoomRepository roomRepository;

    public Room addRoom(Room room) {
        return roomRepository.save(room);
    }


    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }


    public Room getRoomById(Long id) {
        return roomRepository.findById(id).orElse(null);
    }


    public Room updateRoom(Long id, Room room) {
        Room existing = roomRepository.findById(id).orElse(null);
        if (existing !=null){
            existing.setRoomNumber(room.getRoomNumber());
            existing.setType(room.getType());
            existing.setPrice(room.getPrice());
            return roomRepository.save(existing);
        }
        return null;
    }


    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);

    }
}
