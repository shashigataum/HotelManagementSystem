package com.shree.service;

import com.shree.enitiy.Booking;

import java.util.List;

public interface BookingService {
     Booking addBooking(Booking booking);


    List<Booking> getAllBookings();
    }

