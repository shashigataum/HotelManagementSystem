package com.shree.service;


import com.shree.enitiy.Room;

import java.util.List;

public interface RoomService {

     Room addRoom(Room room) ;
     List<Room> getAllRooms();

     Room getRoomById(Long id);
     Room updateRoom(Long id,Room room);
     void deleteRoom(Long id);

    }


