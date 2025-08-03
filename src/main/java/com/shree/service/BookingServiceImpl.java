package com.shree.service;

import com.shree.enitiy.Booking;
import com.shree.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService{

    @Autowired
    private BookingRepository bookingRepository;

@Override
    public Booking addBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

@Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}
