package org.example.demobooking.controller;

import org.example.demobooking.model.Rooms;
import org.example.demobooking.service.impl.RoomsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/rooms")
public class RoomsController {
    @Autowired
    private RoomsServiceImpl roomsService;

    @GetMapping
    public ResponseEntity<Iterable<Rooms>> getAllRooms(){
        List<Rooms> roomsList = (List<Rooms>) roomsService.findAll();
        if(roomsList.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(roomsList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rooms> getRoomById(@PathVariable Long id){
        Optional<Rooms> rooms = roomsService.findById(id);
        if(!rooms.isPresent()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(rooms.get(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Rooms> createRooms(@RequestBody Rooms rooms) {
        Rooms updatedRoom = roomsService.save(rooms);
        return new ResponseEntity<>(updatedRoom, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Rooms> updateRooms(@PathVariable Long id, @RequestBody Rooms rooms) {
        Optional<Rooms> roomsOptional = roomsService.findById(id);

        if (!roomsOptional.isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        rooms.setId(roomsOptional.get().getId());
        Rooms updatedRoom = roomsService.save(rooms);
        return new ResponseEntity<>(updatedRoom, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Rooms> deleteRooms(@PathVariable Long id) {
        Optional<Rooms> roomsOptional = roomsService.findById(id);
        if (!roomsOptional.isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        roomsService.delete(id);
        return new ResponseEntity<>(roomsOptional.get(), HttpStatus.OK);
    }

}
