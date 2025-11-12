package org.example.demobooking.service.impl;

import org.example.demobooking.model.Bookings;
import org.example.demobooking.model.Rooms;
import org.example.demobooking.model.Users;
import org.example.demobooking.repository.BookingRepository;
import org.example.demobooking.repository.RoomsRepository;
import org.example.demobooking.repository.UserRepository;
import org.example.demobooking.service.IBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookingServiceImpl implements IBookingService {
    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private RoomsRepository roomsRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public Iterable<Bookings> findAll() {
        return bookingRepository.findAll();
    }

    @Override
    public Optional<Bookings> findById(Long id) {
        return bookingRepository.findById(Math.toIntExact(id));
    }

    @Override
    public Bookings save(Bookings booking) {
        Rooms room = roomsRepository.findById(Math.toIntExact(booking.getRooms().getId()))
                .orElseThrow(() -> new RuntimeException("Room not found"));
        Users user = userRepository.findById(booking.getUser().getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        booking.setRooms(room);
        booking.setUser(user);

        return bookingRepository.save(booking);
    }


    @Override
    public void delete(Long id) {
        bookingRepository.deleteById(Math.toIntExact(id));
    }
}
