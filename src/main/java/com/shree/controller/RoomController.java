package com.shree.controller;

import com.shree.enitiy.Room;
import com.shree.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")

public class RoomController {

    @Autowired
    private RoomService service;

    @PostMapping
    public Room addRoom(@RequestBody Room room){
        return service.addRoom(room);
    }

    @GetMapping
    public List<Room> getAllRooms(){
        return service.getAllRooms();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Room> updateRoom(@PathVariable Long id,@RequestBody Room room){
        Room updated = service.updateRoom(id,room);
        if (updated != null){
            return ResponseEntity.ok(updated);

        }else {
            return ResponseEntity.notFound().build();
        }


    }

}
