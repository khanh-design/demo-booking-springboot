package org.example.demobooking.service.impl;

import org.example.demobooking.model.Rooms;
import org.example.demobooking.repository.RoomsRepository;
import org.example.demobooking.service.IRoomsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RoomsServiceImpl implements IRoomsService {
    @Autowired
    private RoomsRepository roomsRepository;

    @Override
    public Iterable<Rooms> findAll() {
        return roomsRepository.findAll();
    }

    @Override
    public Optional<Rooms> findById(Long id) {
        return roomsRepository.findById(Math.toIntExact(id));
    }

    @Override
    public Rooms save(Rooms rooms) {
        return roomsRepository.save(rooms);
    }

    @Override
    public void delete(Long id) {
        roomsRepository.deleteById(Math.toIntExact(id));
    }
}
